package com.die2ff.usbcam.report;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.text.method.ScrollingMovementMethod;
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
 * "Diagnostics" screen: shows the in-app log and lets the user share it or open a GitHub
 * issue pre-filled with the latest lines.
 *
 * <p>GitHub's new-issue form cannot receive a file attachment through a URL, so the last
 * lines travel in the body and the full report is offered through the share sheet, exactly
 * like the USB-TPMS fork this app is based on.
 */
public final class DiagnosticsDialog {

    /** How many trailing log lines are embedded in the issue body. */
    private static final int ISSUE_TAIL_LINES = 120;
    /** GitHub rejects very long URLs; keep the body comfortably below that. */
    private static final int ISSUE_MAX_BODY = 3500;

    private DiagnosticsDialog() {
    }

    public static void show(final Activity activity) {
        final Context context = activity;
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

        final TextView logView = new TextView(context);
        logView.setText(buildExcerpt(context));
        logView.setTextSize(11f);
        logView.setTextColor(Color.parseColor("#B8C6D9"));
        logView.setTypeface(android.graphics.Typeface.MONOSPACE);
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

        Button share = new Button(context);
        share.setText(R.string.diagnostics_share);
        share.setAllCaps(false);
        share.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareLog(context);
            }
        });
        buttons.addView(share);

        Button issue = new Button(context);
        issue.setText(R.string.diagnostics_issue);
        issue.setAllCaps(false);
        issue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openIssue(context);
            }
        });
        buttons.addView(issue);

        new AlertDialog.Builder(context)
                .setView(root)
                .setNegativeButton(R.string.btn_cancel, null)
                .create()
                .show();
    }

    private static String buildExcerpt(Context context) {
        String report = AppLog.buildReport(context);
        String[] lines = report.split("\n");
        int from = Math.max(0, lines.length - ISSUE_TAIL_LINES);
        StringBuilder out = new StringBuilder();
        for (int i = from; i < lines.length; i++) {
            out.append(lines[i]).append('\n');
        }
        return out.toString();
    }

    public static void shareLog(Context context) {
        try {
            File file = AppLog.exportForSharing(context);
            Intent intent = AppLog.shareIntent(context, file);
            context.startActivity(Intent.createChooser(intent,
                    context.getString(R.string.diagnostics_share_chooser)));
        } catch (Exception e) {
            AppLog.e("Diagnostics", "could not share the log", e);
            Toast.makeText(context, e.getMessage() != null ? e.getMessage()
                    : context.getString(R.string.diagnostics_share_failed), Toast.LENGTH_LONG).show();
        }
    }

    /**
     * The only host issues may be filed against. Guarded at runtime so a misconfigured
     * {@code ISSUE_URL} can never send a report to the vendor (whose servers are gone) or
     * anywhere else.
     */
    private static final String ISSUE_HOST = "github.com/diegofer2gh/usbcam";

    public static void openIssue(Context context) {
        try {
            String excerpt = buildExcerpt(context);
            if (excerpt.length() > ISSUE_MAX_BODY) {
                excerpt = excerpt.substring(excerpt.length() - ISSUE_MAX_BODY);
            }
            String title = context.getString(R.string.diagnostics_issue_title,
                    BuildConfig.VERSION_NAME);
            String body = context.getString(R.string.diagnostics_issue_body, excerpt);
            if (!BuildConfig.ISSUE_URL.contains(ISSUE_HOST)) {
                AppLog.e("Diagnostics", "refusing to file an issue against "
                        + BuildConfig.ISSUE_URL + ": not this fork's repository");
                Toast.makeText(context, context.getString(R.string.diagnostics_issue_failed),
                        Toast.LENGTH_LONG).show();
                return;
            }
            String url = BuildConfig.ISSUE_URL
                    + "?title=" + URLEncoder.encode(title, "UTF-8")
                    + "&labels=" + URLEncoder.encode("bug", "UTF-8")
                    + "&body=" + URLEncoder.encode(body, "UTF-8");
            context.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        } catch (Exception e) {
            AppLog.e("Diagnostics", "could not open the browser", e);
            Toast.makeText(context, e.getMessage() != null ? e.getMessage()
                    : context.getString(R.string.diagnostics_issue_failed), Toast.LENGTH_LONG).show();
        }
    }

    /** Header shown above the log excerpt, so the report is useful on its own. */
    public static String environmentHeader(Context context) {
        return "USBCAM v" + BuildConfig.VERSION_NAME
                + " (" + BuildConfig.VERSION_CODE + ")\n"
                + "Android " + Build.VERSION.RELEASE + " (API " + Build.VERSION.SDK_INT + ")\n"
                + Build.MANUFACTURER + " " + Build.MODEL + " (" + Build.DEVICE + ")";
    }

    private static int dp(Context context, int value) {
        return (int) (value * context.getResources().getDisplayMetrics().density);
    }
}
