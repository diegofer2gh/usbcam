package com.die2ff.usbcam.update;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInstaller;

import com.die2ff.usbcam.log.AppLog;

/** Receives the result of the PackageInstaller session started by {@link UpdateManager}. */
public class InstallResultReceiver extends BroadcastReceiver {

    public static final String ACTION_INSTALL_STATUS =
            "com.die2ff.usbcam.action.INSTALL_STATUS";

    @Override
    public void onReceive(Context context, Intent intent) {
        if (!ACTION_INSTALL_STATUS.equals(intent.getAction())) {
            return;
        }
        int status = intent.getIntExtra(PackageInstaller.EXTRA_STATUS,
                PackageInstaller.STATUS_FAILURE);
        String message = intent.getStringExtra(PackageInstaller.EXTRA_STATUS_MESSAGE);
        AppLog.i("InstallResult", "status=" + status + " message=" + message);
        UpdateManager.get(context).onInstallResult(context, status, message);
    }
}
