package p000a.p004b.p006b.p008d;

import android.content.Context;
import android.content.SharedPreferences;
import p000a.p004b.p023f.C0160b;

/* JADX INFO: renamed from: a.b.b.d.e */
/* JADX INFO: compiled from: SharedManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0016e {

    /* JADX INFO: renamed from: a */
    public static final C0160b f90a = new C0160b("dvr_app_shared", 0);

    /* JADX INFO: renamed from: a */
    public static boolean m133a(Context context, String str, boolean z) {
        C0160b c0160b = f90a;
        return context.getSharedPreferences(c0160b.f300a, c0160b.f301b).getBoolean(str, z);
    }

    /* JADX INFO: renamed from: b */
    public static void m134b(Context context, String str, boolean z) {
        C0160b c0160b = f90a;
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(c0160b.f300a, c0160b.f301b).edit();
        editorEdit.putBoolean(str, z);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: a */
    public static void m132a(Context context, String str, long j) {
        C0160b c0160b = f90a;
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(c0160b.f300a, c0160b.f301b).edit();
        editorEdit.putLong(str, j);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: a */
    public static void m131a(Context context, String str) {
        C0160b c0160b = f90a;
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(c0160b.f300a, c0160b.f301b).edit();
        editorEdit.remove(str);
        editorEdit.apply();
    }
}
