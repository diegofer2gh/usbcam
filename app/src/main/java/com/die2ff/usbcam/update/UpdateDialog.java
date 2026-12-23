package com.die2ff.usbcam.update;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.text.method.ScrollingMovementMethod;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.die2ff.usbcam.R;

/**
 * Programmatic update prompt. The rest of the app builds its dialogs in code (the original
 * layouts come from a 2020 toolchain), so this one is built in code as well and needs no
 * new resource ids.
 */
public final class UpdateDialog implements UpdateManager.Listener {

    private final Context context;
    private AlertDialog dialog;
    private UpdateState state;

    public UpdateDialog(Context context) {
        this.context = context;
    }

    /** Attaches to the updater and shows the prompt if there is something to say. */
    public void attach() {
        UpdateManager.get(context).setListener(this);
    }

    public void detach() {
        UpdateManager manager = UpdateManager.get(context);
        manager.setListener(null);
        dismiss();
    }

    @Override
    public void onUpdateStateChanged(UpdateState newState) {
        state = newState;
        if (newState.dialogVisible && newState.info != null) {
            show();
        } else {
            dismiss();
        }
    }

    private void dismiss() {
        if (dialog != null) {
            dialog.dismiss();
            dialog = null;
        }
    }

    private void show() {
        if (state == null || state.info == null) {
            return;
        }
        if (dialog != null && dialog.isShowing()) {
            dialog.dismiss();
        }
        ReleaseParser.UpdateInfo info = state.info;

        LinearLayout root = new LinearLayout(context);
        root.setOrientation(LinearLayout.VERTICAL);
        int pad = dp(20);
        root.setPadding(pad, pad, pad, pad);

        TextView heading = new TextView(context);
        heading.setText(R.string.update_available);
        heading.setTextSize(19f);
        heading.setTextColor(Color.WHITE);
        root.addView(heading);

        TextView versions = new TextView(context);
        String size = info.apkSize > 0
                ? context.getString(R.string.update_size, info.apkSize / 1_048_576f) : "";
        versions.setText(context.getString(R.string.update_versions,
                UpdateManager.get(context).installedVersionName(), info.versionName, size));
        versions.setTextColor(Color.parseColor("#4A90FF"));
        versions.setTextSize(14f);
        root.addView(versions);

        String notes = ReleaseParser.plainNotes(info.notes);
        if (!notes.isEmpty()) {
            TextView notesView = new TextView(context);
            notesView.setText(notes);
            notesView.setTextSize(13f);
            notesView.setTextColor(Color.parseColor("#CCCCDD"));
            notesView.setMovementMethod(new ScrollingMovementMethod());
            int height = dp(140);
            notesView.setHeight(height);
            root.addView(notesView);
        }

        if (state.kind == UpdateState.Kind.DOWNLOADING) {
            ProgressBar bar = new ProgressBar(context, null, android.R.attr.progressBarStyleHorizontal);
            if (state.progress >= 0f) {
                bar.setIndeterminate(false);
                bar.setMax(100);
                bar.setProgress((int) (state.progress * 100));
            } else {
                bar.setIndeterminate(true);
            }
            root.addView(bar);
            TextView status = new TextView(context);
            status.setTextSize(13f);
            status.setTextColor(Color.parseColor("#9999AA"));
            status.setText(state.progress >= 0f
                    ? context.getString(R.string.downloading_progress,
                    String.valueOf((int) (state.progress * 100)))
                    : context.getString(R.string.downloading));
            root.addView(status);
        } else if (state.kind == UpdateState.Kind.INSTALLING) {
            ProgressBar bar = new ProgressBar(context, null, android.R.attr.progressBarStyleHorizontal);
            bar.setIndeterminate(true);
            root.addView(bar);
            TextView status = new TextView(context);
            status.setText(R.string.install_confirm);
            status.setTextSize(13f);
            status.setTextColor(Color.parseColor("#9999AA"));
            root.addView(status);
        } else if (state.kind == UpdateState.Kind.NEEDS_INSTALL_PERMISSION) {
            TextView status = new TextView(context);
            status.setText(R.string.needs_install_permission);
            status.setTextSize(13f);
            status.setTextColor(Color.parseColor("#FFD600"));
            root.addView(status);
        } else if (state.kind == UpdateState.Kind.FAILED) {
            TextView status = new TextView(context);
            status.setText(state.message);
            status.setTextSize(13f);
            status.setTextColor(Color.parseColor("#FF5555"));
            root.addView(status);
        } else {
            TextView status = new TextView(context);
            status.setText(R.string.update_pauses);
            status.setTextSize(13f);
            status.setTextColor(Color.parseColor("#9999AA"));
            root.addView(status);
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(context)
                .setView(root)
                .setCancelable(!state.isBusy());
        switch (state.kind) {
            case DOWNLOADING:
                builder.setNegativeButton(R.string.btn_cancel, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface d, int which) {
                        d.dismiss();
                    }
                });
                break;
            case INSTALLING:
                builder.setNegativeButton(R.string.btn_hide, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface d, int which) {
                        UpdateManager.get(context).dismissDialog();
                    }
                });
                break;
            case NEEDS_INSTALL_PERMISSION:
                builder.setNegativeButton(R.string.btn_later, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface d, int which) {
                        UpdateManager.get(context).dismissDialog();
                    }
                });
                builder.setPositiveButton(R.string.btn_allow, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface d, int which) {
                        UpdateManager.get(context).openInstallPermissionSettings(context);
                    }
                });
                break;
            case FAILED:
                builder.setNegativeButton(R.string.btn_later, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface d, int which) {
                        UpdateManager.get(context).dismissDialog();
                    }
                });
                builder.setNeutralButton(R.string.btn_release_page, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface d, int which) {
                        UpdateManager.get(context).openReleasePage(context);
                    }
                });
                builder.setPositiveButton(R.string.btn_retry, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface d, int which) {
                        UpdateManager.get(context).startUpdate(context);
                    }
                });
                break;
            default:
                builder.setNegativeButton(R.string.btn_later, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface d, int which) {
                        UpdateManager.get(context).dismissDialog();
                    }
                });
                builder.setNeutralButton(R.string.btn_skip_version, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface d, int which) {
                        UpdateManager.get(context).skipVersion();
                    }
                });
                builder.setPositiveButton(R.string.btn_update_now, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface d, int which) {
                        UpdateManager.get(context).startUpdate(context);
                    }
                });
                break;
        }

        dialog = builder.create();
        dialog.show();
        // The buttons must keep their own height on short head-unit screens.
        Button positive = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
        if (positive != null) {
            positive.setAllCaps(false);
        }
    }

    private int dp(int value) {
        return (int) (value * context.getResources().getDisplayMetrics().density);
    }

    /** Convenience for screens that only want the one-shot check. */
    public static void checkNow(Activity activity) {
        UpdateManager.get(activity).checkNow(activity, true);
    }
}
