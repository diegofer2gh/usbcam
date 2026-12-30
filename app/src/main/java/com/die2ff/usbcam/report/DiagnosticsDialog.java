package com.die2ff.usbcam.report;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.text.method.ScrollingMovementMethod;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import com.die2ff.usbcam.BuildConfig;
import com.die2ff.usbcam.R;
import com.die2ff.usbcam.log.AppLog;

import java.io.File;
import java.net.URLEncoder;

/**
 * "Diagnostics" screen: shows the in-app log and lets the user share it, copy it, or open a
 * GitHub issue pre-filled with the latest lines.
 *
 * <p>GitHub's new-issue form cannot receive a file attachment through a URL, so the last
 * lines travel in the body and the full report is offered through the share sheet and the
 * clipboard, exactly like the USB-TPMS fork this app is based on.
 *
 * <p>Nothing here needs an {@link Activity}: the screen used to receive the About dialog's
 * context and cast it to an Activity, but {@code Dialog.getContext()} returns a
 * {@code ContextThemeWrapper}, so that cast threw {@code ClassCastException} and the button
 * killed the app. Every context is accepted now, and every failure is reported in place
 * instead of escaping.
 */
public final class DiagnosticsDialog {

    /** How many trailing log lines are embedded in the issue body. */
    private static final int ISSUE_TAIL_LINES = 120;
    /** GitHub rejects very long URLs; keep the body comfortably below that. */
    private static final int ISSUE_MAX_BODY = 2000;

    private DiagnosticsDialog() {
    }

    public static void show(final Context context) {
        try {
            buildAndShow(context);
        } catch (Throwable e) {
            AppLog.e("Diagnostics", "could not build the diagnostics screen", e);
            toast(context, context.getString(R.string.diagnostics_issue_failed));
        }
    }

    private static void buildAndShow(final Context context) {
        LinearLayout root = new LinearLayout(context);
        root.setOrientation(LinearLayout.VERTICAL);
        int pad = dp(context, 16);
        root.setPadding(pad, pad, pad, pad);

        TextView title = new TextView(context);
        title.setText(R.string.diagnostics_title);
        title.setTextSize(19f);
        title.setTextColor(Color.WHITE);
        root.addView(title);

        TextView hint = new TextView(context);
        hint.setText(R.string.diagnostics_desc);
        hint.setTextSize(12f);
        hint.setTextColor(Color.parseColor("#9999AA"));
        root.addView(hint);

        final String report;
        try {
            report = AppLog.buildReport(context);
        } catch (Throwable e) {
            AppLog.e("Diagnostics", "could not build the report", e);
            toast(context, context.getString(R.string.diagnostics_issue_failed));
            return;
        }

        final TextView logView = new TextView(context);
        logView.setText(excerpt(report));
        logView.setTextSize(11f);
        logView.setTextColor(Color.parseColor("#B8C6D9"));
        logView.setTypeface(Typeface.MONOSPACE);
        logView.setMovementMethod(new ScrollingMovementMethod());
        ScrollView scroll = new ScrollView(context);
        scroll.addView(logView);
        scroll.setBackgroundColor(Color.parseColor("#161A24"));
        LinearLayout.LayoutParams scrollParams =
                new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f);
        scrollParams.topMargin = dp(context, 8);
        root.addView(scroll, scrollParams);

        LinearLayout buttons = new LinearLayout(context);
        buttons.setOrientation(LinearLayout.HORIZONTAL);
        buttons.setGravity(Gravity.END);
        LinearLayout.LayoutParams buttonsParams =
                new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT);
        buttonsParams.topMargin = dp(context, 8);
        root.addView(buttons, buttonsParams);

        buttons.addView(button(context, R.string.diagnostics_copy, new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyLog(context, report);
            }
        }));

        buttons.addView(button(context, R.string.diagnostics_share, new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareLog(context);
            }
        }));

        buttons.addView(button(context, R.string.diagnostics_issue, new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openIssue(context, report);
            }
        }));

        new AlertDialog.Builder(context)
                .setView(root)
                .setNegativeButton(R.string.btn_cancel, null)
                .create()
                .show();
    }

    private static Button button(Context context, int text, View.OnClickListener listener) {
        Button button = new Button(context);
        button.setText(text);
        button.setAllCaps(false);
        button.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13f);
        button.setOnClickListener(listener);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        button.setLayoutParams(params);
        return button;
    }

    /** Last {@link #ISSUE_TAIL_LINES} lines of the report, for the small on-screen box. */
    private static String excerpt(String report) {
        String[] lines = report.split("\n");
        int from = Math.max(0, lines.length - ISSUE_TAIL_LINES);
        StringBuilder out = new StringBuilder();
        for (int i = from; i < lines.length; i++) {
            out.append(lines[i]).append('\n');
        }
        return out.toString();
    }

    /** Copies the whole report. Always available, even when no share target or browser exists. */
    public static void copyLog(Context context, String report) {
        try {
            ClipboardManager clipboard =
                    (ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);
            if (clipboard == null) {
                throw new IllegalStateException("no clipboard service");
            }
            clipboard.setPrimaryClip(ClipData.newPlainText("USBCAM diagnostic log", report));
            toast(context, context.getString(R.string.diagnostics_copy_done));
        } catch (Throwable e) {
            AppLog.e("Diagnostics", "could not copy the log", e);
            toast(context, context.getString(R.string.diagnostics_share_failed));
        }
    }

    public static void shareLog(Context context) {
        try {
            File file = AppLog.exportForSharing(context);
            Intent intent = AppLog.shareIntent(context, file);
            context.startActivity(Intent.createChooser(intent,
                    context.getString(R.string.diagnostics_share_chooser)));
        } catch (Throwable e) {
            AppLog.e("Diagnostics", "could not share the log", e);
            toast(context, context.getString(R.string.diagnostics_share_failed));
        }
    }

    /**
     * The only host issues may be filed against. Guarded at runtime so a misconfigured
     * {@code ISSUE_URL} can never send a report to the vendor (whose servers are gone) or
     * anywhere else.
     */
    private static final String ISSUE_HOST = "github.com/diegofer2gh/usbcam";

    public static void openIssue(Context context) {
        openIssue(context, null);
    }

    public static void openIssue(Context context, String report) {
        try {
            String full = report != null ? report : AppLog.buildReport(context);
            String body = excerpt(full);
            if (body.length() > ISSUE_MAX_BODY) {
                body = body.substring(body.length() - ISSUE_MAX_BODY);
            }
            if (!BuildConfig.ISSUE_URL.contains(ISSUE_HOST)) {
                AppLog.e("Diagnostics", "refusing to file an issue against "
                        + BuildConfig.ISSUE_URL + ": not this fork's repository");
                toast(context, context.getString(R.string.diagnostics_issue_failed));
                return;
            }
            String title = context.getString(R.string.diagnostics_issue_title,
                    BuildConfig.VERSION_NAME);
            String text = context.getString(R.string.diagnostics_issue_body, body);
            String url = BuildConfig.ISSUE_URL
                    + "?title=" + URLEncoder.encode(title, "UTF-8")
                    + "&labels=" + URLEncoder.encode("bug", "UTF-8")
                    + "&body=" + URLEncoder.encode(text, "UTF-8");

            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            // A head unit may have no browser at all; the caller decides what to do then.
            if (context instanceof Activity) {
                context.startActivity(intent);
            } else {
                Activity activity = activityOf(context);
                if (activity != null) {
                    activity.startActivity(intent);
                } else {
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent);
                }
            }
        } catch (Throwable e) {
            AppLog.e("Diagnostics", "could not open the browser", e);
            // No browser (or no activity to launch it from): the log still has to reach the
            // user, so fall back to the clipboard and say so.
            copyLog(context, report != null ? report : AppLog.buildReport(context));
            toast(context, context.getString(R.string.diagnostics_issue_no_browser));
        }
    }

    /**
     * Unwraps a {@code ContextWrapper} chain until an Activity shows up.
     *
     * <p>{@code Dialog.getContext()} returns the {@code ContextThemeWrapper} the dialog
     * created for itself, which is not an Activity, so a plain cast fails.
     */
    public static Activity activityOf(Context context) {
        Context current = context;
        while (current instanceof ContextWrapper) {
            if (current instanceof Activity) {
                return (Activity) current;
            }
            Context base = ((ContextWrapper) current).getBaseContext();
            if (base == null || base == current) {
                return null;
            }
            current = base;
        }
        return null;
    }

    /** Header shown above the log excerpt, so the report is useful on its own. */
    public static String environmentHeader(Context context) {
        return "USBCAM v" + BuildConfig.VERSION_NAME
                + " (" + BuildConfig.VERSION_CODE + ")\n"
                + "Android " + Build.VERSION.RELEASE + " (API " + Build.VERSION.SDK_INT + ")\n"
                + Build.MANUFACTURER + " " + Build.MODEL + " (" + Build.DEVICE + ")";
    }

    private static void toast(Context context, String message) {
        try {
            Toast.makeText(context, message, Toast.LENGTH_LONG).show();
        } catch (Throwable ignored) {
            // Nothing sensible left to do if even a Toast cannot be shown.
        }
    }

    private static int dp(Context context, int value) {
        return (int) (value * context.getResources().getDisplayMetrics().density);
    }
}
