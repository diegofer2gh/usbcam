package com.ankai.cardvr;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Looper;
import android.os.Process;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.widget.Toast;
import com.ankai.binddvr.IAdasService;
import com.ankai.binddvr.IDvrService;
import com.ankai.cardvr.service.MainService;
import com.ankai.cardvr.service.UpgradeService;
import java.io.File;
import java.io.FileFilter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import p000a.p004b.p006b.p007c.C0010d;
import p000a.p004b.p006b.p008d.C0016e;
import p000a.p004b.p019e.p020a.C0147a;
import p000a.p004b.p023f.C0161c;

/* JADX INFO: loaded from: classes.dex */
public class MainApplication extends Application {

    /* JADX INFO: renamed from: a */
    public Context f317a = this;

    /* JADX INFO: renamed from: b */
    public String f318b;

    /* JADX INFO: renamed from: c */
    public String f319c;

    /* JADX INFO: renamed from: d */
    public Thread.UncaughtExceptionHandler f320d;

    /* JADX INFO: renamed from: com.ankai.cardvr.MainApplication$a */
    public class C0171a extends Thread {
        public C0171a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Looper.prepare();
            if ("main".equals(MainApplication.this.f319c)) {
                Toast.makeText(MainApplication.this.f317a, "Crash !!!", 1).show();
            }
            Looper.loop();
        }
    }

    /* JADX INFO: renamed from: com.ankai.cardvr.MainApplication$b */
    public class AsyncTaskC0172b extends AsyncTask<Void, Void, Void> {
        public /* synthetic */ AsyncTaskC0172b(C0171a c0171a) {
        }

        @Override // android.os.AsyncTask
        public Void doInBackground(Void[] voidArr) {
            MainApplication.this.m374a();
            return null;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Void r1) {
            super.onPostExecute(r1);
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            super.onPreExecute();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m377b() {
        this.f320d = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: a.b.b.b
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                MainApplication.this.m375a(thread, th);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final void m379c() {
        this.f318b = C0161c.m311a(Process.myPid());
        if (this.f318b == null || getPackageName().equals(this.f318b)) {
            this.f319c = "main";
            return;
        }
        if (this.f318b.endsWith(":dvr")) {
            this.f319c = "dvr";
            return;
        }
        if (this.f318b.endsWith(":adas")) {
            this.f319c = "adas";
        } else if (this.f318b.endsWith(":edog")) {
            this.f319c = "edog";
        } else {
            if (this.f318b.contains(":")) {
                return;
            }
            this.f319c = "main";
        }
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        com.die2ff.usbcam.log.AppLog.init(this);
        m379c();
        m377b();
        C0147a.m296a().m298a(this);
        if ("main".equals(this.f319c)) {
            MainService.m388b(this);
            UpgradeService.m443b(this);
            if (C0016e.m133a(this.f317a, "is_crash_collect", false)) {
                C0016e.m131a(this.f317a, "is_crash_collect");
                new AsyncTaskC0172b(null).execute(new Void[0]);
                return;
            }
            return;
        }
        if ("dvr".equals(this.f319c)) {
            startService(new Intent(IDvrService.class.getName()));
        } else if ("adas".equals(this.f319c)) {
            startService(new Intent(IAdasService.class.getName()));
        }
    }

    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m375a(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        // Fork: the vendor only wrote the stack trace to /sdcard/MyDvr/crash, which needs a
        // file manager to read. Record it in the in-app log as well, so the next report from
        // "Report a problem" carries the reason the app died.
        try {
            com.die2ff.usbcam.log.AppLog.e("Crash", "uncaught exception in " + thread.getName(),
                    th);
        } catch (Throwable ignored) {
            // Logging must never replace the original failure.
        }
        if (!m376a(th) && (uncaughtExceptionHandler = this.f320d) != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
            return;
        }
        try {
            Thread.sleep(3000L);
        } catch (InterruptedException e) {
            Log.w("app", e.getMessage());
        }
        Process.killProcess(Process.myPid());
        System.exit(0);
    }

    /* JADX INFO: renamed from: b */
    public final void m378b(Throwable th) {
        String str;
        Integer num;
        String string;
        String string2;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            str = (String) C0010d.m108b(this.f317a, "USER");
            try {
                num = (Integer) C0010d.m108b(this.f317a, "SOURCE");
                try {
                    String str2 = (String) C0010d.m108b(this.f317a, "HASH");
                    String str3 = (String) C0010d.m108b(this.f317a, "DATE");
                    stringBuffer.append("USER");
                    stringBuffer.append(": ");
                    stringBuffer.append(str);
                    stringBuffer.append("\n");
                    stringBuffer.append("SOURCE");
                    stringBuffer.append(": ");
                    stringBuffer.append(num);
                    stringBuffer.append("\n");
                    stringBuffer.append("HASH");
                    stringBuffer.append(": ");
                    stringBuffer.append(str2);
                    stringBuffer.append("\n");
                    stringBuffer.append("DATE");
                    stringBuffer.append(": ");
                    stringBuffer.append(str3);
                    stringBuffer.append("\n");
                    stringBuffer.append("\n");
                    stringBuffer.append("ProcessName");
                    stringBuffer.append(": ");
                    stringBuffer.append(this.f318b);
                    stringBuffer.append("\n");
                    stringBuffer.append("PackageName");
                    stringBuffer.append(": ");
                    stringBuffer.append(this.f317a.getPackageName());
                    stringBuffer.append("\n");
                    stringBuffer.append("VersionCode");
                    stringBuffer.append(": ");
                    stringBuffer.append(C0010d.m96a(this.f317a));
                    stringBuffer.append("\n");
                    stringBuffer.append("VersionName");
                    stringBuffer.append(": ");
                    stringBuffer.append(C0010d.m109b(this.f317a));
                    stringBuffer.append("\n");
                    stringBuffer.append("\n");
                    try {
                        TelephonyManager telephonyManager = (TelephonyManager) this.f317a.getSystemService("phone");
                        if (telephonyManager != null) {
                            stringBuffer.append("SimSerialNumber");
                            stringBuffer.append(": ");
                            stringBuffer.append(telephonyManager.getSimSerialNumber());
                            stringBuffer.append("\n");
                            stringBuffer.append("DeviceId");
                            stringBuffer.append(": ");
                            stringBuffer.append(telephonyManager.getDeviceId());
                            stringBuffer.append("\n");
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    stringBuffer.append("\n");
                    Field[] declaredFields = Build.VERSION.class.getDeclaredFields();
                    if (declaredFields != null) {
                        for (Field field : declaredFields) {
                            try {
                                field.setAccessible(true);
                                String name = field.getName();
                                Object obj = field.get(null);
                                if (obj == null) {
                                    string2 = null;
                                } else if (obj.getClass().isArray()) {
                                    string2 = Arrays.toString((Object[]) obj);
                                } else {
                                    string2 = obj.toString();
                                }
                                stringBuffer.append(name);
                                stringBuffer.append(": ");
                                stringBuffer.append(string2);
                                stringBuffer.append("\n");
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                    stringBuffer.append("\n");
                    Field[] declaredFields2 = Build.class.getDeclaredFields();
                    if (declaredFields2 != null) {
                        for (Field field2 : declaredFields2) {
                            try {
                                field2.setAccessible(true);
                                String name2 = field2.getName();
                                Object obj2 = field2.get(null);
                                if (obj2 == null) {
                                    string = null;
                                } else if (obj2.getClass().isArray()) {
                                    string = Arrays.toString((Object[]) obj2);
                                } else {
                                    string = obj2.toString();
                                }
                                stringBuffer.append(name2);
                                stringBuffer.append(": ");
                                stringBuffer.append(string);
                                stringBuffer.append("\n");
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                        }
                    }
                    stringBuffer.append("\n");
                } catch (Exception e4) {
                    Log.w("app", e4.getMessage());
                }
            } catch (Exception e5) {
                e5.printStackTrace();
                num = null;
            }
        } catch (Exception e6) {
            e6.printStackTrace();
            str = null;
            num = null;
        }
        try {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th.printStackTrace(printWriter);
            for (Throwable cause = th.getCause(); cause != null; cause = cause.getCause()) {
                cause.printStackTrace(printWriter);
            }
            printWriter.close();
            stringBuffer.append(stringWriter.toString());
            th.printStackTrace();
        } catch (Exception e7) {
            Log.w("app", e7.getMessage());
        }
        try {
            SimpleDateFormat simpleDateFormat = (SimpleDateFormat) SimpleDateFormat.getDateTimeInstance();
            simpleDateFormat.applyPattern("yyyyMMdd_HHmmss_SSS");
            C0010d.m106a(new File(C0010d.m107b(), str + num + "_" + this.f319c + "-" + simpleDateFormat.format(new Date()) + ".txt"), stringBuffer.toString().getBytes());
            if (C0016e.m133a(this.f317a, "is_crash_collect", false)) {
                m374a();
            } else {
                C0016e.m134b(this.f317a, "is_crash_collect", true);
            }
        } catch (Exception e8) {
            Log.w("app", e8.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m376a(Throwable th) {
        if (th == null) {
            return false;
        }
        new C0171a().start();
        m378b(th);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final void m374a() {
        JSONObject jSONObject;
        File fileM107b = C0010d.m107b();
        File[] fileArrListFiles = fileM107b.listFiles(new FileFilter() { // from class: a.b.b.a
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return file.getName().endsWith(".txt");
            }
        });
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            return;
        }
        Arrays.sort(fileArrListFiles);
        File file = new File(fileM107b, "crash.json");
        if (file.length() > 524288) {
            File file2 = new File(fileM107b, "old.json");
            try {
                try {
                    if (file2.exists() && file2.length() > 0) {
                        byte[] bArrM111b = C0010d.m111b(file2);
                        if (bArrM111b.length > 0) {
                            JSONObject jSONObject2 = new JSONObject(new String(bArrM111b, "UTF-8"));
                            Iterator<String> itKeys = jSONObject2.keys();
                            while (itKeys.hasNext()) {
                                JSONArray jSONArray = jSONObject2.getJSONArray(itKeys.next());
                                int length = jSONArray != null ? jSONArray.length() : 0;
                                if (length > 0) {
                                    File file3 = new File(fileM107b, jSONArray.getString(length - 1));
                                    if (file3.exists()) {
                                        file3.delete();
                                    }
                                }
                            }
                        }
                        file2.delete();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                try {
                    file.renameTo(file2);
                } catch (Exception unused) {
                }
            } catch (Throwable th) {
                try {
                    file.renameTo(file2);
                } catch (Exception unused2) {
                }
                throw th;
            }
        }
        HashMap map = new HashMap();
        try {
            if (file.exists() && file.length() > 0) {
                byte[] bArrM111b2 = C0010d.m111b(file);
                if (bArrM111b2.length > 0) {
                    jSONObject = new JSONObject(new String(bArrM111b2, "UTF-8"));
                } else {
                    jSONObject = new JSONObject();
                }
            } else {
                jSONObject = new JSONObject();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            jSONObject = new JSONObject();
        }
        try {
            for (File file4 : fileArrListFiles) {
                String strM102a = C0010d.m102a(file4);
                String name = file4.getName();
                if (jSONObject.has(strM102a)) {
                    JSONArray jSONArray2 = jSONObject.getJSONArray(strM102a);
                    int length2 = jSONArray2.length();
                    int i = 0;
                    for (int i2 = 0; i2 < length2 && !jSONArray2.getString(i2).equals(name); i2++) {
                        i++;
                    }
                    if (length2 == i) {
                        jSONArray2.put(name);
                    }
                } else {
                    JSONArray jSONArray3 = new JSONArray();
                    jSONArray3.put(name);
                    jSONObject.put(strM102a, jSONArray3);
                }
                File file5 = (File) map.get(strM102a);
                if (file5 != null && file5.exists()) {
                    file5.delete();
                }
                map.put(strM102a, file4);
            }
            C0010d.m106a(file, jSONObject.toString().getBytes());
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        map.clear();
    }
}
