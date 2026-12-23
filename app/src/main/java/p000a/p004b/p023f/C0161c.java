package p000a.p004b.p023f;

import android.annotation.SuppressLint;
import android.app.Application;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: a.b.f.c */
/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0161c {

    /* JADX INFO: renamed from: a */
    @SuppressLint({"StaticFieldLeak"})
    public static Application f302a;

    /* JADX INFO: renamed from: b */
    public static final char[] f303b;

    static {
        C0159a.m309a();
        f303b = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    /* JADX INFO: renamed from: a */
    public static Application m310a() {
        if (f302a == null) {
            synchronized (C0161c.class) {
                if (f302a == null) {
                    f302a = m313b();
                }
            }
        }
        return f302a;
    }

    /* JADX INFO: renamed from: b */
    public static Application m313b() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object objInvoke = cls.getMethod("getApplication", new Class[0]).invoke(cls.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]), new Object[0]);
            if (objInvoke == null) {
                return null;
            }
            return (Application) objInvoke;
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            return null;
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
            return null;
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
            return null;
        } catch (Exception e5) {
            e5.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m311a(int i) {
        BufferedReader bufferedReader = null;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/" + i + "/cmdline"));
            String line = bufferedReader.readLine();
            if (!TextUtils.isEmpty(line)) {
                line = line.trim();
            }
            return line;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        } finally {
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m312a(byte[] bArr) {
        byte[] bArrDigest;
        String str;
        int length;
        if (bArr == null || bArr.length <= 0) {
            bArrDigest = null;
        } else {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(bArr);
                bArrDigest = messageDigest.digest();
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
                bArrDigest = null;
            }
        }
        if (bArrDigest != null && (length = bArrDigest.length) > 0) {
            char[] cArr = new char[length << 1];
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = i + 1;
                char[] cArr2 = f303b;
                cArr[i] = cArr2[(bArrDigest[i2] >> 4) & 15];
                i = i3 + 1;
                cArr[i3] = cArr2[bArrDigest[i2] & 15];
            }
            str = new String(cArr);
        } else {
            str = "";
        }
        if (str.length() <= 0) {
            return null;
        }
        return str.replaceAll("(?<=[0-9A-F]{2})[0-9A-F]{2}", ":$0");
    }
}
