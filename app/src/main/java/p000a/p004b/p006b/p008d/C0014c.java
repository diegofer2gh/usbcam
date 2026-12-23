package p000a.p004b.p006b.p008d;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import com.ankai.util.XFileProvider;
import java.io.File;
import java.io.IOException;
import p000a.p004b.p017d.p018g.C0131l0;
import p000a.p004b.p019e.p022c.C0155f;
import p000a.p004b.p023f.C0161c;

/* JADX INFO: renamed from: a.b.b.d.c */
/* JADX INFO: compiled from: MyUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class C0014c {
    /* JADX INFO: renamed from: a */
    public static Bundle m117a(Context context, String str, int i) {
        if ("kill_process".equals(str)) {
            if (context.getPackageName().equals(C0161c.m311a(i))) {
                boolean zM281a = C0131l0.m281a(new Runnable() { // from class: a.b.b.d.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        Process.killProcess(Process.myPid());
                    }
                }, 500L);
                Bundle bundle = new Bundle();
                bundle.putBoolean("kill_process", zM281a);
                return bundle;
            }
        } else {
            if ("get_pid".equals(str)) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("get_pid", Process.myPid());
                return bundle2;
            }
            if ("get_pname".equals(str)) {
                Bundle bundle3 = new Bundle();
                bundle3.putString("get_pname", C0161c.m311a(Process.myPid()));
                return bundle3;
            }
            if ("request_audio_focus".equals(str)) {
                Bundle bundle4 = new Bundle();
                bundle4.putBoolean("request_audio_focus", C0155f.m301b(context));
                return bundle4;
            }
            if ("abandon_audio_focus".equals(str)) {
                Bundle bundle5 = new Bundle();
                bundle5.putBoolean("abandon_audio_focus", C0155f.m300a(context));
                return bundle5;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m121b(Context context) {
        NetworkInfo networkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkInfo networkInfo2 = connectivityManager.getNetworkInfo(1);
            return (networkInfo2 != null && networkInfo2.getState() == NetworkInfo.State.CONNECTED) || ((networkInfo = connectivityManager.getNetworkInfo(0)) != null && networkInfo.getState() == NetworkInfo.State.CONNECTED);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m120a(Context context) {
        try {
            context.getResources().getAssets().open("edog.ini").close();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m119a(Context context, String str) {
        Uri uriFromFile;
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setFlags(268435456);
        if (Build.VERSION.SDK_INT > 23) {
            intent.addFlags(1);
            uriFromFile = ((XFileProvider.C0223b) XFileProvider.m697a(context, context.getPackageName() + ".fileprovider")).m699a(new File(str));
        } else {
            uriFromFile = Uri.fromFile(new File(str));
        }
        intent.setDataAndType(uriFromFile, "application/vnd.android.package-archive");
        context.startActivity(intent);
    }
}
