package com.die2ff.usbcam.update;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInstaller;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;

import com.die2ff.usbcam.BuildConfig;
import com.die2ff.usbcam.R;
import com.die2ff.usbcam.log.AppLog;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.security.MessageDigest;

/**
 * Checks this fork's GitHub repository for a newer release, downloads the APK over the head
 * unit's own connection and hands it to Android's {@code PackageInstaller}. Android always asks
 * the user to confirm the install; nothing is installed silently.
 *
 * <p>Deliberately dependency-free (no coroutines, no AndroidX): the rest of this app is plain
 * framework Java, and keeping it that way keeps the fork buildable with the stock toolchain.
 */
public final class UpdateManager {

    private static final String TAG = "UpdateManager";
    private static final String PREFS = "update_prefs";
    private static final String KEY_AUTO_CHECK = "auto_check";
    private static final String KEY_LAST_CHECK = "last_check_ms";
    private static final String KEY_SKIPPED = "skipped_version";
    private static final long AUTO_CHECK_INTERVAL_MS = 6 * 60 * 60 * 1000L;
    private static final String UPDATE_DIR = "updates";
    private static final String MANIFEST_ASSET = "update.json";

    /** What the UI needs to render. */
    public interface Listener {
        void onUpdateStateChanged(UpdateState state);
    }

    private static final Handler MAIN = new Handler(Looper.getMainLooper());
    private static UpdateManager instance;

    private final Context context;
    private final SharedPreferences prefs;
    private Listener listener;

    private volatile UpdateState state = UpdateState.idle();
    private volatile boolean busy;

    private UpdateManager(Context context) {
        this.context = context.getApplicationContext();
        this.prefs = this.context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public static synchronized UpdateManager get(Context context) {
        if (instance == null) {
            instance = new UpdateManager(context);
        }
        return instance;
    }

    public void setListener(Listener listener) {
        this.listener = listener;
        if (listener != null) {
            listener.onUpdateStateChanged(state);
        }
    }

    public UpdateState getState() {
        return state;
    }

    public String installedVersionName() {
        return BuildConfig.VERSION_NAME;
    }

    public int installedVersionCode() {
        return BuildConfig.VERSION_CODE;
    }

    public boolean isAutoCheckEnabled() {
        return prefs.getBoolean(KEY_AUTO_CHECK, true);
    }

    public void setAutoCheckEnabled(boolean enabled) {
        prefs.edit().putBoolean(KEY_AUTO_CHECK, enabled).apply();
    }

    private void publish(UpdateState newState) {
        state = newState;
        MAIN.post(new Runnable() {
            @Override
            public void run() {
                Listener target = listener;
                if (target != null) {
                    target.onUpdateStateChanged(state);
                }
            }
        });
    }

    /**
     * Throttled, silent check; safe to call often (on resume, from a timer).
     * A manual check uses {@link #checkNow(Context, boolean)}.
     */
    public void maybeAutoCheck(Context context, boolean force) {
        if (busy) {
            return;
        }
        if (!force && !isAutoCheckEnabled()) {
            return;
        }
        UpdateState current = state;
        if (current.kind != UpdateState.Kind.IDLE
                && current.kind != UpdateState.Kind.UP_TO_DATE
                && current.kind != UpdateState.Kind.FAILED) {
            return;
        }
        long elapsed = System.currentTimeMillis() - prefs.getLong(KEY_LAST_CHECK, 0L);
        if (!force && elapsed >= 0 && elapsed < AUTO_CHECK_INTERVAL_MS) {
            return;
        }
        checkNow(context, force);
    }

    public void checkNow(final Context context, final boolean userInitiated) {
        if (busy) {
            return;
        }
        final Context app = context.getApplicationContext();
        if (!isOnline(app)) {
            if (userInitiated) {
                publish(UpdateState.failed(app.getString(R.string.update_no_internet)));
            }
            return;
        }
        busy = true;
        publish(UpdateState.checking());
        AppLog.i(TAG, "checking " + BuildConfig.UPDATE_API_URL);
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    String body = Http.fetchText(BuildConfig.UPDATE_API_URL);
                    if (body == null) {
                        AppLog.w(TAG, "no release published yet (or the API is unreachable)");
                        publish(UpdateState.upToDate());
                        return;
                    }
                    ReleaseParser.UpdateInfo info = ReleaseParser.parseLatestRelease(body);
                    prefs.edit().putLong(KEY_LAST_CHECK, System.currentTimeMillis()).apply();
                    if (info == null) {
                        AppLog.i(TAG, "latest release carries no APK asset");
                        publish(UpdateState.upToDate());
                        return;
                    }
                    if (info.minSdk > Build.VERSION.SDK_INT) {
                        AppLog.i(TAG, "release " + info.versionName + " needs API " + info.minSdk);
                        publish(UpdateState.upToDate());
                        return;
                    }
                    if (!ReleaseParser.isNewer(info, BuildConfig.VERSION_CODE,
                            BuildConfig.VERSION_NAME)) {
                        AppLog.i(TAG, "installed " + BuildConfig.VERSION_NAME + " is the newest");
                        publish(UpdateState.upToDate());
                        return;
                    }
                    boolean skipped = info.versionName.equals(
                            prefs.getString(KEY_SKIPPED, null));
                    AppLog.i(TAG, "update available: " + info.versionName + " (skipped=" + skipped + ")");
                    publish(UpdateState.available(info, userInitiated || !skipped));
                } catch (Exception e) {
                    AppLog.e(TAG, "update check failed", e);
                    publish(UpdateState.failed(app.getString(R.string.update_check_failed,
                            String.valueOf(e.getMessage()))));
                } finally {
                    busy = false;
                }
            }
        }, "UpdateCheck").start();
    }

    public void skipVersion() {
        ReleaseParser.UpdateInfo info = state.info;
        if (info != null) {
            prefs.edit().putString(KEY_SKIPPED, info.versionName).apply();
        }
        publish(state.dismissed());
    }

    public void dismissDialog() {
        publish(state.dismissed());
    }

    public void showDialog() {
        if (state.info != null) {
            publish(state.withDialog(true));
        }
    }

    // -----------------------------------------------------------------------
    // Download + install
    // -----------------------------------------------------------------------

    public void startUpdate(final Context context) {
        startUpdate(context, false);
    }

    /**
     * Downloads and installs the pending update. When {@code ignorePermission} is true the
     * "Install unknown apps" pre-check is skipped and the system installer asks instead
     * (used on head units whose settings app hides that screen).
     */
    public void startUpdate(final Context context, final boolean ignorePermission) {
        final ReleaseParser.UpdateInfo info = state.info;
        if (info == null || busy) {
            return;
        }
        final Context app = context.getApplicationContext();
        if (!ignorePermission && !canInstallPackages(app)) {
            publish(UpdateState.needsInstallPermission(info));
            return;
        }
        busy = true;
        publish(UpdateState.downloading(info, info.apkSize > 0 ? 0f : -1f));
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    File apk = download(app, info);
                    publish(UpdateState.installing(info));
                    verifyArchive(app, apk);
                    install(app, apk);
                    // InstallResultReceiver takes it from here.
                } catch (Exception e) {
                    AppLog.e(TAG, "update failed", e);
                    publish(UpdateState.failed(
                            e.getMessage() != null ? e.getMessage()
                                    : app.getString(R.string.update_failed), info));
                } finally {
                    busy = false;
                }
            }
        }, "UpdateDownload").start();
    }

    public void openInstallPermissionSettings(Context context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
            startUpdate(context, true);
            return;
        }
        try {
            context.startActivity(new Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                    Uri.parse("package:" + context.getPackageName()))
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
        } catch (Exception e) {
            AppLog.w(TAG, "unknown-sources screen unavailable: " + e.getMessage());
            startUpdate(context, true);
        }
    }

    public void openReleasePage(Context context) {
        ReleaseParser.UpdateInfo info = state.info;
        if (info == null || info.pageUrl == null) {
            return;
        }
        try {
            context.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(info.pageUrl))
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
        } catch (Exception e) {
            AppLog.w(TAG, "no browser available: " + e.getMessage());
        }
    }

    /** Result of the PackageInstaller session, delivered by {@link InstallResultReceiver}. */
    public void onInstallResult(Context context, int status, String message) {
        ReleaseParser.UpdateInfo info = state.info;
        switch (status) {
            case PackageInstaller.STATUS_SUCCESS:
                AppLog.i(TAG, "update installed");
                publish(UpdateState.idle());
                break;
            case PackageInstaller.STATUS_FAILURE_ABORTED:
                publish(UpdateState.failed(context.getString(R.string.update_install_cancelled), info));
                break;
            case PackageInstaller.STATUS_FAILURE_CONFLICT:
                publish(UpdateState.failed(context.getString(R.string.update_install_conflict), info));
                break;
            case PackageInstaller.STATUS_FAILURE_STORAGE:
                publish(UpdateState.failed(context.getString(R.string.update_install_storage), info));
                break;
            default:
                publish(UpdateState.failed(context.getString(R.string.update_install_failed,
                        message != null ? message : String.valueOf(status)), info));
                break;
        }
    }

    // -----------------------------------------------------------------------
    // Internals
    // -----------------------------------------------------------------------

    private File updateDir(Context context) {
        return new File(context.getCacheDir(), UPDATE_DIR);
    }

    private File download(Context context, ReleaseParser.UpdateInfo info) throws IOException {
        File dir = updateDir(context);
        if (!dir.exists() && !dir.mkdirs()) {
            throw new IOException("could not create " + dir);
        }
        File target = new File(dir, "USBCAM-" + info.versionName + ".apk");
        if (target.exists()) {
            if (matches(target, info)) {
                return target;
            }
            //noinspection ResultOfMethodCallIgnored
            target.delete();
        }
        File part = new File(dir, target.getName() + ".part");
        long offset = part.exists() ? part.length() : 0L;
        if (info.apkSize > 0 && offset > info.apkSize) {
            //noinspection ResultOfMethodCallIgnored
            part.delete();
            offset = 0L;
        }

        if (info.apkSize <= 0 || offset < info.apkSize) {
            HttpURLConnection connection = Http.open(info.apkUrl);
            if (offset > 0) {
                connection.setRequestProperty("Range", "bytes=" + offset + "-");
            }
            try {
                boolean append;
                int code = connection.getResponseCode();
                if (code == 206) {
                    append = true;
                } else if (code == 200) {
                    offset = 0L;
                    append = false;
                } else {
                    throw new IOException(context.getString(R.string.update_download_http, code));
                }
                long contentLength = parseLong(connection.getHeaderField("Content-Length"));
                long total = contentLength > 0 ? offset + contentLength
                        : (info.apkSize > 0 ? info.apkSize : -1L);
                InputStream input = connection.getInputStream();
                FileOutputStream output = new FileOutputStream(part, append);
                try {
                    byte[] buffer = new byte[64 * 1024];
                    long done = offset;
                    int lastPercent = -1;
                    int read;
                    while ((read = input.read(buffer)) != -1) {
                        output.write(buffer, 0, read);
                        done += read;
                        if (total > 0) {
                            int percent = (int) (done * 100 / total);
                            if (percent != lastPercent) {
                                lastPercent = percent;
                                float progress = Math.min(1f, (float) done / (float) total);
                                publish(UpdateState.downloading(info, progress));
                            }
                        }
                    }
                } finally {
                    output.close();
                    input.close();
                }
            } finally {
                connection.disconnect();
            }
        }

        if (!matches(part, info)) {
            //noinspection ResultOfMethodCallIgnored
            part.delete();
            throw new IOException(context.getString(R.string.update_download_damaged));
        }
        if (!part.renameTo(target)) {
            throw new IOException(context.getString(R.string.update_save_failed));
        }
        return target;
    }

    private static long parseLong(String value) {
        if (value == null) {
            return -1L;
        }
        try {
            return Long.parseLong(value.trim());
        } catch (NumberFormatException e) {
            return -1L;
        }
    }

    private boolean matches(File file, ReleaseParser.UpdateInfo info) {
        if (info.apkSize > 0 && file.length() != info.apkSize) {
            return false;
        }
        if (info.sha256 == null) {
            return true;
        }
        try {
            return sha256(file).equalsIgnoreCase(info.sha256);
        } catch (Exception e) {
            return false;
        }
    }

    private static String sha256(File file) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        InputStream input = new java.io.FileInputStream(file);
        try {
            byte[] buffer = new byte[64 * 1024];
            int read;
            while ((read = input.read(buffer)) != -1) {
                digest.update(buffer, 0, read);
            }
        } finally {
            input.close();
        }
        StringBuilder out = new StringBuilder();
        for (byte b : digest.digest()) {
            out.append(String.format("%02x", b));
        }
        return out.toString();
    }

    /** Refuses anything that is not a newer build of this very app before bothering the installer. */
    private void verifyArchive(Context context, File apk) throws IOException {
        android.content.pm.PackageInfo pkg =
                context.getPackageManager().getPackageArchiveInfo(apk.getAbsolutePath(), 0);
        if (pkg == null) {
            throw new IOException(context.getString(R.string.update_not_apk));
        }
        if (!context.getPackageName().equals(pkg.packageName)) {
            throw new IOException(context.getString(R.string.update_wrong_app, pkg.packageName));
        }
        long code = Build.VERSION.SDK_INT >= Build.VERSION_CODES.P
                ? pkg.getLongVersionCode() : pkg.versionCode;
        if (code <= BuildConfig.VERSION_CODE) {
            throw new IOException(context.getString(R.string.update_not_newer,
                    String.valueOf(code), String.valueOf(BuildConfig.VERSION_CODE)));
        }
    }

    private void install(Context context, File apk) throws IOException {
        PackageInstaller installer = context.getPackageManager().getPackageInstaller();
        PackageInstaller.SessionParams params =
                new PackageInstaller.SessionParams(PackageInstaller.SessionParams.MODE_FULL_INSTALL);
        params.setAppPackageName(context.getPackageName());
        params.setSize(apk.length());
        int sessionId = installer.createSession(params);
        try {
            PackageInstaller.Session session = installer.openSession(sessionId);
            try {
                InputStream input = new java.io.FileInputStream(apk);
                java.io.OutputStream output = session.openWrite("base.apk", 0, apk.length());
                try {
                    byte[] buffer = new byte[64 * 1024];
                    int read;
                    while ((read = input.read(buffer)) != -1) {
                        output.write(buffer, 0, read);
                    }
                    session.fsync(output);
                } finally {
                    output.close();
                    input.close();
                }
            } finally {
                session.close();
            }
            Intent intent = new Intent(context, InstallResultReceiver.class)
                    .setAction(InstallResultReceiver.ACTION_INSTALL_STATUS);
            // The installer fills in status extras, so this PendingIntent must be mutable.
            int flags = PendingIntent.FLAG_UPDATE_CURRENT
                    | (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
                    ? PendingIntent.FLAG_MUTABLE : 0);
            PendingIntent pending = PendingIntent.getBroadcast(context, sessionId, intent, flags);
            session.commit(pending.getIntentSender());
        } catch (Exception e) {
            try {
                installer.abandonSession(sessionId);
            } catch (Exception ignored) {
                // Nothing else to do.
            }
            throw new IOException(e.getMessage(), e);
        }
    }

    private static boolean canInstallPackages(Context context) {
        return Build.VERSION.SDK_INT < Build.VERSION_CODES.O
                || context.getPackageManager().canRequestPackageInstalls();
    }

    @SuppressWarnings("deprecation")
    private static boolean isOnline(Context context) {
        ConnectivityManager manager =
                (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        if (manager == null) {
            return true;
        }
        NetworkInfo info = manager.getActiveNetworkInfo();
        return info != null && info.isConnected();
    }

    /** Removes downloads of versions that are already installed (or older). */
    public void cleanUpOldDownloads(Context context) {
        File[] files = updateDir(context).listFiles();
        if (files == null) {
            return;
        }
        for (File file : files) {
            String name = file.getName();
            if (name.startsWith("USBCAM-")) {
                String version = name.substring("USBCAM-".length())
                        .replace(".part", "").replace(".apk", "");
                if (ReleaseParser.compareVersions(version, BuildConfig.VERSION_NAME) <= 0) {
                    //noinspection ResultOfMethodCallIgnored
                    file.delete();
                }
            }
        }
    }
}
