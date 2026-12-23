package com.die2ff.usbcam.log;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.util.Log;

import com.die2ff.usbcam.BuildConfig;
import com.ankai.util.XFileProvider;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.Date;
import java.util.Deque;
import java.util.Locale;

/**
 * Persistent, user-visible diagnostic log for this fork.
 *
 * <p>The original app only dumped a stack trace to {@code /sdcard/MyDvr/crash} when it crashed.
 * Support needs more than that: which USB device was opened, which firmware answered, which
 * upgrade URL failed, which screen the user was on. Everything written through this class ends
 * up in a rotating file that can be attached to a GitHub issue straight from the About dialog.
 *
 * <ul>
 *   <li>In-memory ring buffer, so the report works even when the file cannot be written.</li>
 *   <li>{@code files/logs/usbcam.log}, rotated at {@link #MAX_FILE_BYTES} into {@code .1}.</li>
 *   <li>Mirrored to logcat for head units where {@code adb logcat} is reachable.</li>
 * </ul>
 */
public final class AppLog {

    private static final String TAG = "AppLog";
    private static final String FILE_NAME = "usbcam.log";
    private static final String DIR_NAME = "logs";
    private static final int MAX_ENTRIES = 2000;
    private static final long MAX_FILE_BYTES = 512 * 1024L;

    private static final Deque<String> ENTRIES = new ArrayDeque<>();
    private static final SimpleDateFormat TIME =
            new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);

    private static File logFile;
    private static boolean started;

    private AppLog() {
    }

    public static synchronized void init(Context context) {
        if (started) {
            return;
        }
        started = true;
        try {
            File dir = new File(context.getFilesDir(), DIR_NAME);
            if (!dir.exists() && !dir.mkdirs()) {
                Log.w(TAG, "could not create " + dir);
            }
            File file = new File(dir, FILE_NAME);
            rotateIfNeeded(file);
            logFile = file;
        } catch (Exception e) {
            Log.w(TAG, "log file unavailable: " + e.getMessage());
        }
        i("AppLog", "---- log started: v" + BuildConfig.VERSION_NAME
                + " (" + BuildConfig.VERSION_CODE + "), Android " + Build.VERSION.RELEASE
                + " (API " + Build.VERSION.SDK_INT + "), "
                + Build.MANUFACTURER + " " + Build.MODEL + " ----");
    }

    public static void d(String tag, String message) {
        write('D', tag, message);
    }

    public static void i(String tag, String message) {
        write('I', tag, message);
    }

    public static void w(String tag, String message) {
        write('W', tag, message);
    }

    public static void e(String tag, String message) {
        write('E', tag, message);
    }

    public static void e(String tag, String message, Throwable error) {
        StringWriter buffer = new StringWriter();
        PrintWriter writer = new PrintWriter(buffer);
        error.printStackTrace(writer);
        writer.flush();
        write('E', tag, message + "\n" + buffer.toString().trim());
    }

    private static synchronized void write(char level, String tag, String message) {
        String line = TIME.format(new Date()) + " " + level + "/" + tag + ": " + message;
        switch (level) {
            case 'E':
                Log.e(tag, message);
                break;
            case 'W':
                Log.w(tag, message);
                break;
            case 'D':
                Log.d(tag, message);
                break;
            default:
                Log.i(tag, message);
                break;
        }
        ENTRIES.addLast(line);
        while (ENTRIES.size() > MAX_ENTRIES) {
            ENTRIES.removeFirst();
        }
        File file = logFile;
        if (file == null) {
            return;
        }
        try {
            if (file.length() > MAX_FILE_BYTES) {
                rotateIfNeeded(file);
            }
            FileWriter writer = new FileWriter(file, true);
            try {
                writer.write(line);
                writer.write('\n');
            } finally {
                writer.close();
            }
        } catch (IOException e) {
            Log.w(TAG, "could not append to log: " + e.getMessage());
        }
    }

    private static void rotateIfNeeded(File file) {
        try {
            if (file.exists() && file.length() > MAX_FILE_BYTES) {
                File old = new File(file.getParentFile(), FILE_NAME + ".1");
                if (old.exists()) {
                    //noinspection ResultOfMethodCallIgnored
                    old.delete();
                }
                //noinspection ResultOfMethodCallIgnored
                file.renameTo(old);
            }
        } catch (Exception e) {
            Log.w(TAG, "could not rotate log: " + e.getMessage());
        }
    }

    /** Everything known about this install, followed by the log itself. */
    public static synchronized String buildReport(Context context) {
        StringBuilder out = new StringBuilder();
        out.append("=== USBCAM diagnostic report ===\n");
        out.append("Generated: ").append(TIME.format(new Date())).append('\n');
        out.append("App: v").append(BuildConfig.VERSION_NAME)
                .append(" (").append(BuildConfig.VERSION_CODE).append("), package ")
                .append(BuildConfig.APPLICATION_ID).append('\n');
        out.append("Android: ").append(Build.VERSION.RELEASE)
                .append(" (API ").append(Build.VERSION.SDK_INT).append(")\n");
        out.append("Device: ").append(Build.MANUFACTURER).append(' ').append(Build.MODEL)
                .append(" (").append(Build.DEVICE).append(")\n");
        out.append("ABI: ").append(Build.CPU_ABI).append('\n');
        out.append("Locale: ").append(Locale.getDefault()).append('\n');
        out.append("=== log ===\n");
        for (String line : ENTRIES) {
            out.append(line).append('\n');
        }
        return out.toString();
    }

    /**
     * Writes the report to the app cache and returns the file, ready to be shared or attached.
     * The provider paths in {@code res/xml/provider_paths.xml} expose {@code cache/} only.
     */
    public static File exportForSharing(Context context) throws IOException {
        File dir = new File(context.getCacheDir(), "share");
        if (!dir.exists() && !dir.mkdirs()) {
            throw new IOException("could not create " + dir);
        }
        File[] old = dir.listFiles();
        if (old != null) {
            for (File file : old) {
                //noinspection ResultOfMethodCallIgnored
                file.delete();
            }
        }
        String stamp = new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(new Date());
        File out = new File(dir, "usbcam-log-" + stamp + ".txt");
        FileWriter writer = new FileWriter(out);
        try {
            writer.write(buildReport(context));
        } finally {
            writer.close();
        }
        return out;
    }

    /** Share-sheet intent for an exported report. */
    public static Intent shareIntent(Context context, File file) {
        Uri uri = ((XFileProvider.C0223b) XFileProvider.m697a(
                context, context.getPackageName() + ".fileprovider")).m699a(file);
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_STREAM, uri);
        intent.putExtra(Intent.EXTRA_SUBJECT, "USBCAM diagnostic log");
        intent.putExtra(Intent.EXTRA_TEXT,
                "USBCAM v" + BuildConfig.VERSION_NAME + " diagnostic log attached.");
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        return intent;
    }
}
