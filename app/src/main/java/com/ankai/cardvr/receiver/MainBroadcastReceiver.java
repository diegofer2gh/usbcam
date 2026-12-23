package com.ankai.cardvr.receiver;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.Log;
import com.ankai.dvr.service.ProxyService;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.regex.Pattern;
import p000a.p004b.p006b.p007c.C0010d;
import p000a.p004b.p006b.p008d.C0018g;

/* JADX INFO: loaded from: classes.dex */
public class MainBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    @SuppressLint({"SimpleDateFormat"})
    public static SimpleDateFormat f325a = new SimpleDateFormat("yyyyMMdd_HHmmss_SSS");

    /* JADX INFO: renamed from: b */
    @SuppressLint({"SimpleDateFormat"})
    public static SimpleDateFormat f326b = new SimpleDateFormat("yyyyMMdd_HHmmss");

    /* JADX INFO: renamed from: a */
    public IntentFilter m380a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.ankai.cardvr.action.APP_TEST");
        intentFilter.addAction("com.ankai.cardvr.action.APP_HOME");
        intentFilter.addAction("com.ankai.cardvr.action.APP_ENTER");
        intentFilter.addAction("com.ankai.cardvr.action.APP_EXIT");
        intentFilter.addAction("com.ankai.cardvr.action.APP_ADD_WINDOW");
        intentFilter.addAction("com.ankai.cardvr.action.APP_REMOVE_WINDOW");
        intentFilter.addAction("com.ankai.cardvr.action.APP_ADD_NOTIFICATION");
        intentFilter.addAction("com.ankai.cardvr.action.APP_REMOVE_NOTIFICATION");
        intentFilter.addAction("com.ankai.cardvr.action.START_RECORD");
        intentFilter.addAction("com.ankai.cardvr.action.STOP_RECORD");
        intentFilter.addAction("com.ankai.cardvr.action.SOS_RECORD");
        intentFilter.addAction("com.ankai.cardvr.action.SNAPSHOT");
        intentFilter.addAction("com.ankai.cardvr.action.FORMAT_TF");
        intentFilter.addAction("com.ankai.cardvr.action.AUDIO_ON");
        intentFilter.addAction("com.ankai.cardvr.action.AUDIO_OFF");
        intentFilter.addAction("com.ankai.cardvr.action.GPS_ON");
        intentFilter.addAction("com.ankai.cardvr.action.GPS_OFF");
        intentFilter.addAction("com.ankai.cardvr.action.REVIEW_HISTORY");
        intentFilter.addAction("com.ankai.cardvr.action.CAPTURE_MJPEG");
        intentFilter.addAction("com.ankai.cardvr.action.CAPTURE_VIDEO");
        return intentFilter;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        long time;
        String action = intent.getAction();
        if (action != null) {
            Log.d("app", action);
            int i = 0;
            switch (action) {
                case "com.ankai.cardvr.action.APP_TEST":
                    C0018g.m147c().m148a(-1, 0L);
                    break;
                case "com.ankai.cardvr.action.APP_HOME":
                    C0018g.m147c().m148a(0, 0L);
                    break;
                case "com.ankai.cardvr.action.APP_ENTER":
                    C0018g.m147c().m148a(1, 0L);
                    break;
                case "com.ankai.cardvr.action.APP_EXIT":
                    C0018g.m147c().m148a(2, 0L);
                    break;
                case "com.ankai.cardvr.action.APP_ADD_WINDOW":
                    C0018g.m147c().m148a(4, 0L);
                    break;
                case "com.ankai.cardvr.action.APP_REMOVE_WINDOW":
                    C0018g.m147c().m148a(5, 0L);
                    break;
                case "com.ankai.cardvr.action.APP_ADD_NOTIFICATION":
                    C0018g.m147c().m148a(7, 0L);
                    break;
                case "com.ankai.cardvr.action.APP_REMOVE_NOTIFICATION":
                    C0018g.m147c().m148a(8, 0L);
                    break;
                case "com.ankai.cardvr.action.START_RECORD":
                    ProxyService.m695c().mo59e();
                    break;
                case "com.ankai.cardvr.action.STOP_RECORD":
                    ProxyService.m695c().mo74m();
                    break;
                case "com.ankai.cardvr.action.SOS_RECORD":
                    ProxyService.m695c().mo82v();
                    break;
                case "com.ankai.cardvr.action.SNAPSHOT":
                    ProxyService.m695c().mo63g();
                    break;
                case "com.ankai.cardvr.action.FORMAT_TF":
                    ProxyService.m695c().mo31B();
                    break;
                case "com.ankai.cardvr.action.AUDIO_ON":
                    ProxyService.m695c().mo71k();
                    break;
                case "com.ankai.cardvr.action.AUDIO_OFF":
                    ProxyService.m695c().mo69j();
                    break;
                case "com.ankai.cardvr.action.GPS_ON":
                    ProxyService.m695c().mo65h();
                    break;
                case "com.ankai.cardvr.action.GPS_OFF":
                    ProxyService.m695c().mo77p();
                    break;
                case "com.ankai.cardvr.action.REVIEW_HISTORY":
                    String stringExtra = intent.getStringExtra("datetime");
                    if (stringExtra != null) {
                        try {
                            if (Pattern.matches("^[0-9]{8}_[0-9]{6}_[0-9]{3}$", stringExtra)) {
                                time = f325a.parse(stringExtra).getTime();
                            } else if (Pattern.matches("^[0-9]{8}_[0-9]{6}$", stringExtra)) {
                                time = f326b.parse(stringExtra).getTime();
                            } else {
                                time = 0;
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        break;
                    } else {
                        time = System.currentTimeMillis() - (((long) (intent.getIntExtra("min", 5) * 60)) * 1000);
                    }
                    if (time != 0) {
                        int intExtra = intent.getIntExtra("position", 0);
                        String stringExtra2 = intent.getStringExtra("path");
                        if (TextUtils.isEmpty(stringExtra2)) {
                            stringExtra2 = C0010d.m99a(C0010d.m112c(), "review").getAbsolutePath();
                        }
                        int intExtra2 = intent.getIntExtra("cnt", 10);
                        int intExtra3 = intent.getIntExtra("ms", 1000);
                        int intExtra4 = intent.getIntExtra("t", 0);
                        long[] jArr = new long[intExtra2];
                        String[] strArr = new String[intExtra2];
                        while (i < intExtra2) {
                            long j = ((long) (i * intExtra3)) + time;
                            double dRandom = Math.random();
                            long j2 = time;
                            double d = intExtra4;
                            Double.isNaN(d);
                            jArr[i] = j + ((long) (dRandom * d));
                            strArr[i] = f325a.format(new Date(jArr[i]));
                            i++;
                            time = j2;
                        }
                        Log.d("app", Arrays.toString(strArr));
                        ProxyService.m695c().mo38a(intExtra, jArr, stringExtra2);
                        break;
                    }
                    break;
                case "com.ankai.cardvr.action.CAPTURE_MJPEG":
                    String stringExtra3 = intent.getStringExtra("path");
                    if (TextUtils.isEmpty(stringExtra3)) {
                        stringExtra3 = C0010d.m99a(C0010d.m112c(), "jpg").getAbsolutePath();
                    }
                    String str = stringExtra3 + "/" + f326b.format(new Date()) + ".jpg";
                    Log.d("app", str);
                    ProxyService.m695c().mo52b(str);
                    break;
                case "com.ankai.cardvr.action.CAPTURE_VIDEO":
                    int intExtra5 = intent.getIntExtra("sec", 10);
                    if (intExtra5 != -1) {
                        String stringExtra4 = intent.getStringExtra("path");
                        if (TextUtils.isEmpty(stringExtra4)) {
                            stringExtra4 = C0010d.m99a(C0010d.m112c(), "mp4").getAbsolutePath();
                        }
                        String str2 = stringExtra4 + "/" + f326b.format(new Date()) + ".mp4";
                        Log.d("app", str2 + "(" + intExtra5 + ")");
                        ProxyService.m695c().mo45a(str2, intExtra5);
                        break;
                    } else {
                        Log.d("app", "(" + intExtra5 + ")");
                        ProxyService.m695c().mo45a((String) null, intExtra5);
                    }
                    break;
            }
        }
    }
}
