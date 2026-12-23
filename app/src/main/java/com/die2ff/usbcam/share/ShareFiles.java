package com.die2ff.usbcam.share;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.webkit.MimeTypeMap;

import com.ankai.util.XFileProvider;
import com.die2ff.usbcam.log.AppLog;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * Hands recorded clips and snapshots to the system share sheet.
 *
 * <p>The camera keeps its recordings — including the protected ones the app "locks" so the
 * loop recorder never overwrites them — on storage that is only reachable through the
 * proprietary DVR service. There is no mount point a file manager can browse, so the only way
 * to rescue a locked clip was to use the vendor's download action, which writes to
 * {@code /sdcard/MyDvr/download} and is hidden in the UI.
 *
 * <p>This helper takes the files the app has already pulled into its own cache and exposes
 * them through the existing {@code XFileProvider}, so they can be sent to Drive, a chat app,
 * a USB stick via a file manager, etc.
 */
public final class ShareFiles {

    private ShareFiles() {
    }

    /** Directory where clips are staged before sharing (exposed by the FileProvider). */
    public static File shareDir(Context context) {
        File dir = new File(context.getCacheDir(), "shared");
        if (!dir.exists() && !dir.mkdirs()) {
            AppLog.w("ShareFiles", "could not create " + dir);
        }
        return dir;
    }

    /** Removes previously staged files so the cache does not grow forever. */
    public static void clearStaged(Context context) {
        File[] files = shareDir(context).listFiles();
        if (files == null) {
            return;
        }
        for (File file : files) {
            //noinspection ResultOfMethodCallIgnored
            file.delete();
        }
    }

    /** Builds the share intent for one or more staged files. */
    public static Intent buildIntent(Context context, List<File> files) {
        String authority = context.getPackageName() + ".fileprovider";
        XFileProvider.C0223b provider =
                (XFileProvider.C0223b) XFileProvider.m697a(context, authority);
        ArrayList<Uri> uris = new ArrayList<>();
        String mimeType = null;
        for (File file : files) {
            uris.add(provider.m699a(file));
            String type = mimeTypeOf(file);
            if (mimeType == null) {
                mimeType = type;
            } else if (!mimeType.equals(type)) {
                // Mixed selections fall back to the generic type.
                mimeType = "*/*";
            }
        }
        Intent intent;
        if (uris.size() == 1) {
            intent = new Intent(Intent.ACTION_SEND);
            intent.putExtra(Intent.EXTRA_STREAM, uris.get(0));
        } else {
            intent = new Intent(Intent.ACTION_SEND_MULTIPLE);
            intent.putExtra(Intent.EXTRA_STREAM, uris);
        }
        intent.setType(mimeType == null ? "*/*" : mimeType);
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        return intent;
    }

    /** Opens the system chooser for the given staged files. */
    public static void share(Context context, List<File> files, String chooserTitle) {
        if (files == null || files.isEmpty()) {
            return;
        }
        Intent intent = buildIntent(context, files);
        Intent chooser = Intent.createChooser(intent, chooserTitle);
        // The chooser needs its own flag when started from an Activity context.
        chooser.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        context.startActivity(chooser);
    }

    private static String mimeTypeOf(File file) {
        String name = file.getName();
        int dot = name.lastIndexOf('.');
        if (dot >= 0) {
            String extension = name.substring(dot + 1).toLowerCase(java.util.Locale.US);
            String fromMap = MimeTypeMap.getSingleton().getMimeTypeFromExtension(extension);
            if (fromMap != null) {
                return fromMap;
            }
            if ("avi".equals(extension)) {
                return "video/x-msvideo";
            }
        }
        return "*/*";
    }
}
