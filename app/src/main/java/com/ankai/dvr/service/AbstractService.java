package com.ankai.dvr.service;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractService extends Service {

    /* JADX INFO: renamed from: a */
    public Context f616a = this;

    /* JADX INFO: renamed from: a */
    public abstract IBinder mo665a(String str, String str2, String str3, String str4);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return mo665a(intent.getAction(), intent.getPackage(), intent.getStringExtra("service_package_name"), intent.getStringExtra("proxy_package_name"));
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        return true;
    }
}
