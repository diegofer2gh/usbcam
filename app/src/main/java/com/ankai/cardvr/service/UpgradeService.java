package com.ankai.cardvr.service;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.ankai.cardvr.p024ui.BaseActivity;
import com.ankai.cardvr.p024ui.MainActivity;
import com.ankai.libs.C0221BS;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000a.p001a.p002a.p003a.C0000a;
import p000a.p004b.p006b.p007c.C0010d;
import p000a.p004b.p006b.p008d.C0014c;
import p000a.p004b.p006b.p008d.C0018g;
import p000a.p004b.p006b.p011f.p013o.InterfaceC0096a;
import p000a.p004b.p019e.p020a.C0147a;

/* JADX INFO: loaded from: classes.dex */
public class UpgradeService extends Service {

    /* JADX INFO: renamed from: f */
    public static C0184g f348f = null;

    /* JADX INFO: renamed from: g */
    public static boolean f349g = false;

    /* JADX INFO: renamed from: a */
    public Context f350a = this;

    /* JADX INFO: renamed from: b */
    @SuppressLint({"HandlerLeak"})
    public Handler f351b = new HandlerC0178a();

    /* JADX INFO: renamed from: c */
    public boolean f352c = true;

    /* JADX INFO: renamed from: d */
    public boolean f353d = false;

    /* JADX INFO: renamed from: e */
    public EnumC0183f f354e = EnumC0183f.INIT;

    /* JADX INFO: renamed from: com.ankai.cardvr.service.UpgradeService$a */
    public class HandlerC0178a extends Handler {
        public HandlerC0178a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 0:
                    UpgradeService.m438a(UpgradeService.this, (String) message.obj);
                    break;
                case 1:
                    UpgradeService.m444b(UpgradeService.this);
                    break;
                case 2:
                    UpgradeService.m437a(UpgradeService.this, message.arg1, message.arg2);
                    break;
                case 3:
                    UpgradeService.m446c(UpgradeService.this);
                    break;
                case 4:
                    UpgradeService.m448d(UpgradeService.this);
                    break;
                case 5:
                    UpgradeService.m445b(UpgradeService.this, message.arg1, message.arg2);
                    break;
                case 6:
                    UpgradeService.m449e(UpgradeService.this);
                    break;
                case 7:
                    UpgradeService.m450f(UpgradeService.this);
                    break;
                case 8:
                    UpgradeService.m451g(UpgradeService.this);
                    break;
                case 9:
                    UpgradeService.m452h(UpgradeService.this);
                    break;
                case 10:
                    UpgradeService.this.stopSelf();
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.ankai.cardvr.service.UpgradeService$b */
    public class AsyncTaskC0179b extends AsyncTask<Void, Void, Void> {
        public /* synthetic */ AsyncTaskC0179b(HandlerC0178a handlerC0178a) {
        }

        @Override // android.os.AsyncTask
        public Void doInBackground(Void[] voidArr) {
            UpgradeService.this.m459b();
            return null;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Void r3) {
            super.onPostExecute(r3);
            boolean unused = UpgradeService.f349g = false;
            UpgradeService upgradeService = UpgradeService.this;
            if (upgradeService.f354e == EnumC0183f.INIT) {
                upgradeService.m457a(0L);
            }
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            super.onPreExecute();
            UpgradeService.f349g = true;
        }
    }

    /* JADX INFO: renamed from: com.ankai.cardvr.service.UpgradeService$c */
    public class RunnableC0180c implements Runnable {

        /* JADX INFO: renamed from: a */
        public C0184g f357a;

        /* JADX INFO: renamed from: b */
        public String f358b;

        public RunnableC0180c(C0184g c0184g, String str) {
            this.f357a = c0184g;
            this.f358b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            File fileM98a = C0010d.m98a();
            String str = this.f358b == null ? this.f357a.f367g : this.f357a.f370j.f373b;
            String str2 = this.f358b == null ? this.f357a.f368h : this.f357a.f370j.f374c;
            String str3 = this.f357a.f366f + "/" + str;
            UpgradeService.this.f351b.sendEmptyMessage(this.f358b == null ? 1 : 4);
            try {
                File fileM454a = UpgradeService.this.m454a(str3, fileM98a, str, str2);
                if (fileM454a == null) {
                    UpgradeService.this.f351b.sendEmptyMessage(this.f358b == null ? 3 : 6);
                } else if (this.f358b == null) {
                    UpgradeService.this.f351b.sendMessage(UpgradeService.this.f351b.obtainMessage(0, fileM454a.getAbsolutePath()));
                } else {
                    File file = new File(fileM98a, this.f357a.f367g);
                    UpgradeService.this.f351b.sendEmptyMessage(7);
                    if (UpgradeService.this.m458a(this.f358b, file, fileM454a, this.f357a.f368h)) {
                        UpgradeService.this.f351b.sendMessage(UpgradeService.this.f351b.obtainMessage(0, file.getAbsolutePath()));
                    } else {
                        UpgradeService.this.f351b.sendEmptyMessage(8);
                    }
                }
            } catch (C0181d e) {
                e.printStackTrace();
                UpgradeService.this.f351b.sendEmptyMessage(this.f358b != null ? 6 : 3);
            } catch (C0182e e2) {
                e2.printStackTrace();
                UpgradeService.this.f351b.sendEmptyMessage(8);
            } catch (Exception e3) {
                e3.printStackTrace();
                UpgradeService.this.f351b.sendEmptyMessage(9);
            }
            UpgradeService.this.m457a(0L);
        }
    }

    /* JADX INFO: renamed from: com.ankai.cardvr.service.UpgradeService$d */
    public class C0181d extends RuntimeException {
        public C0181d(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: com.ankai.cardvr.service.UpgradeService$e */
    public class C0182e extends RuntimeException {
        public C0182e(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: com.ankai.cardvr.service.UpgradeService$f */
    public enum EnumC0183f {
        INIT,
        CHECKING_UPGRADE,
        DOWNLOADING_APK,
        DOWNLOADING_PATCH,
        CHECKING_OTHER,
        DOWNLOADING_OTHER
    }

    /* JADX INFO: renamed from: com.ankai.cardvr.service.UpgradeService$h */
    public class AsyncTaskC0185h extends AsyncTask<Void, Void, C0184g> {
        public /* synthetic */ AsyncTaskC0185h(HandlerC0178a handlerC0178a) {
        }

        @Override // android.os.AsyncTask
        public C0184g doInBackground(Void[] voidArr) {
            Integer num = (Integer) C0010d.m108b(UpgradeService.this.f350a, "SOURCE");
            C0184g c0184g = null;
            if (num != null) {
                String str = (String) C0010d.m108b(UpgradeService.this.f350a, "USER");
                String str2 = (String) C0147a.m296a().m297a(C0147a.a.HOST);
                C0184g c0184g2 = new C0184g();
                c0184g2.f361a = num;
                String language = UpgradeService.this.f350a.getResources().getConfiguration().locale.getLanguage();
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str2);
                    sb.append("/");
                    sb.append(str);
                    sb.append(UpgradeService.this.f353d ? "/source-edog.json" : "/source.json");
                    String strM455a = UpgradeService.this.m455a(sb.toString());
                    if (TextUtils.isEmpty(strM455a)) {
                        Log.w("UpgradeService", "source.json Get Exception");
                    } else if (!c0184g2.m462a(strM455a)) {
                        Log.w("UpgradeService", "source.json Load Exception");
                    } else if (C0184g.m461a(c0184g2)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(str2);
                        sb2.append("/");
                        sb2.append(str);
                        sb2.append(UpgradeService.this.f353d ? "/version-edog.json" : "/version.json");
                        String strM455a2 = UpgradeService.this.m455a(sb2.toString());
                        if (TextUtils.isEmpty(strM455a2)) {
                            Log.w("UpgradeService", "version.json Get Exception");
                        } else if (c0184g2.m463a(strM455a2, language)) {
                            c0184g = c0184g2;
                        } else {
                            Log.w("UpgradeService", "version.json Load Exception");
                        }
                    } else {
                        c0184g = c0184g2;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return c0184g;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(C0184g c0184g) {
            C0184g c0184g2 = c0184g;
            super.onPostExecute(c0184g2);
            UpgradeService.this.f354e = EnumC0183f.INIT;
            if (c0184g2 == null) {
                UpgradeService upgradeService = UpgradeService.this;
                if (upgradeService.f352c) {
                    return;
                }
                InterfaceC0096a interfaceC0096aM460c = upgradeService.m460c();
                if (interfaceC0096aM460c != null) {
                    interfaceC0096aM460c.mo233f();
                }
                UpgradeService.this.m457a(0L);
                return;
            }
            if (C0184g.m461a(c0184g2)) {
                UpgradeService.f348f = c0184g2;
                UpgradeService.m447d();
                return;
            }
            UpgradeService upgradeService2 = UpgradeService.this;
            if (upgradeService2.f352c) {
                return;
            }
            InterfaceC0096a interfaceC0096aM460c2 = upgradeService2.m460c();
            if (interfaceC0096aM460c2 != null) {
                interfaceC0096aM460c2.mo232e();
            }
            UpgradeService.this.m457a(0L);
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            InterfaceC0096a interfaceC0096aM460c;
            super.onPreExecute();
            UpgradeService upgradeService = UpgradeService.this;
            upgradeService.f354e = EnumC0183f.CHECKING_UPGRADE;
            if (upgradeService.f352c || (interfaceC0096aM460c = upgradeService.m460c()) == null) {
                return;
            }
            interfaceC0096aM460c.mo234g();
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m448d(UpgradeService upgradeService) {
        InterfaceC0096a interfaceC0096aM460c = upgradeService.m460c();
        if (interfaceC0096aM460c != null) {
            interfaceC0096aM460c.mo231d();
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m449e(UpgradeService upgradeService) {
        InterfaceC0096a interfaceC0096aM460c = upgradeService.m460c();
        if (interfaceC0096aM460c != null) {
            interfaceC0096aM460c.mo228b();
        }
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m450f(UpgradeService upgradeService) {
        InterfaceC0096a interfaceC0096aM460c = upgradeService.m460c();
        if (interfaceC0096aM460c != null) {
            interfaceC0096aM460c.mo237j();
        }
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m451g(UpgradeService upgradeService) {
        InterfaceC0096a interfaceC0096aM460c = upgradeService.m460c();
        if (interfaceC0096aM460c != null) {
            interfaceC0096aM460c.mo235h();
        }
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m452h(UpgradeService upgradeService) {
        InterfaceC0096a interfaceC0096aM460c = upgradeService.m460c();
        if (interfaceC0096aM460c != null) {
            interfaceC0096aM460c.mo224a();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m456a() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final InterfaceC0096a m460c() {
        BaseActivity baseActivityM153b = C0018g.m147c().m153b(MainActivity.class);
        if (baseActivityM153b == null || baseActivityM153b.isFinishing() || !(baseActivityM153b instanceof InterfaceC0096a)) {
            return null;
        }
        return (InterfaceC0096a) baseActivityM153b;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        f349g = false;
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f352c = true;
        this.f353d = false;
        this.f354e = EnumC0183f.INIT;
        f348f = null;
        f349g = false;
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (intent != null) {
            HandlerC0178a handlerC0178a = null;
            switch (intent.getIntExtra("KEY", -1)) {
                case -1:
                    if (!f349g) {
                        f349g = true;
                        new AsyncTaskC0179b(handlerC0178a).execute(new Void[0]);
                    }
                    break;
                case 0:
                    m457a(intent.getLongExtra("DELAY", 60000L));
                    break;
                case 1:
                    this.f352c = true;
                    this.f353d = C0014c.m120a(this);
                    if (this.f354e == EnumC0183f.INIT) {
                        this.f354e = EnumC0183f.CHECKING_UPGRADE;
                        new AsyncTaskC0185h(handlerC0178a).execute(new Void[0]);
                    }
                    break;
                case 2:
                    this.f352c = false;
                    this.f353d = C0014c.m120a(this);
                    if (this.f354e == EnumC0183f.INIT) {
                        this.f354e = EnumC0183f.CHECKING_UPGRADE;
                        new AsyncTaskC0185h(handlerC0178a).execute(new Void[0]);
                    }
                    break;
                case 3:
                    if (f348f != null && this.f354e == EnumC0183f.INIT) {
                        this.f354e = EnumC0183f.DOWNLOADING_APK;
                        new Thread(new RunnableC0180c(f348f, null)).start();
                        f348f = null;
                    }
                    break;
                case 4:
                    if (f348f != null && this.f354e == EnumC0183f.INIT) {
                        if (C0010d.m113c(this, "bs")) {
                            this.f354e = EnumC0183f.DOWNLOADING_PATCH;
                            new Thread(new RunnableC0180c(f348f, getPackageCodePath())).start();
                        } else {
                            this.f354e = EnumC0183f.DOWNLOADING_APK;
                            new Thread(new RunnableC0180c(f348f, null)).start();
                        }
                        f348f = null;
                    }
                    break;
                case 5:
                    intent.getStringExtra("PACKAGE_NAME");
                    m456a();
                    break;
                case 7:
                    this.f352c = false;
                    this.f353d = true;
                    if (this.f354e == EnumC0183f.INIT) {
                        this.f354e = EnumC0183f.CHECKING_UPGRADE;
                        new AsyncTaskC0185h(handlerC0178a).execute(new Void[0]);
                    }
                    break;
            }
        }
        return super.onStartCommand(intent, i, i2);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m444b(UpgradeService upgradeService) {
        InterfaceC0096a interfaceC0096aM460c = upgradeService.m460c();
        if (interfaceC0096aM460c != null) {
            interfaceC0096aM460c.mo230c();
        }
    }

    /* JADX INFO: renamed from: com.ankai.cardvr.service.UpgradeService$g */
    public static class C0184g {

        /* JADX INFO: renamed from: a */
        public Integer f361a;

        /* JADX INFO: renamed from: b */
        public Integer f362b;

        /* JADX INFO: renamed from: c */
        public Integer f363c;

        /* JADX INFO: renamed from: d */
        public String f364d;

        /* JADX INFO: renamed from: e */
        public String f365e;

        /* JADX INFO: renamed from: f */
        public String f366f;

        /* JADX INFO: renamed from: g */
        public String f367g;

        /* JADX INFO: renamed from: h */
        public String f368h;

        /* JADX INFO: renamed from: i */
        public int f369i;

        /* JADX INFO: renamed from: j */
        public a f370j;

        /* JADX INFO: renamed from: k */
        public List<String> f371k;

        /* JADX INFO: renamed from: com.ankai.cardvr.service.UpgradeService$g$a */
        public static class a {

            /* JADX INFO: renamed from: a */
            public int f372a;

            /* JADX INFO: renamed from: b */
            public String f373b;

            /* JADX INFO: renamed from: c */
            public String f374c;

            /* JADX INFO: renamed from: d */
            public int f375d;

            public a(int i, String str, String str2, int i2) {
                this.f372a = i;
                this.f373b = str;
                this.f374c = str2;
                this.f375d = i2;
            }

            public String toString() {
                StringBuilder sbM0a = C0000a.m0a("Patch{source=");
                sbM0a.append(this.f372a);
                sbM0a.append(", name='");
                sbM0a.append(this.f373b);
                sbM0a.append('\'');
                sbM0a.append(", md5='");
                sbM0a.append(this.f374c);
                sbM0a.append('\'');
                sbM0a.append(", size=");
                sbM0a.append(this.f375d);
                sbM0a.append('}');
                return sbM0a.toString();
            }
        }

        /* JADX INFO: renamed from: a */
        public final boolean m462a(String str) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.f362b = jSONObject.has("source") ? Integer.valueOf(jSONObject.getInt("source")) : null;
                return true;
            } catch (JSONException e) {
                e.printStackTrace();
                return false;
            }
        }

        public String toString() {
            StringBuilder sbM0a = C0000a.m0a("Version{localSource=");
            sbM0a.append(this.f361a);
            sbM0a.append(", remoteSource=");
            sbM0a.append(this.f362b);
            sbM0a.append(", versionCode=");
            sbM0a.append(this.f363c);
            sbM0a.append(", versionName='");
            sbM0a.append(this.f364d);
            sbM0a.append('\'');
            sbM0a.append(", packageName='");
            sbM0a.append(this.f365e);
            sbM0a.append('\'');
            sbM0a.append(", baseUrl='");
            sbM0a.append(this.f366f);
            sbM0a.append('\'');
            sbM0a.append(", name='");
            sbM0a.append(this.f367g);
            sbM0a.append('\'');
            sbM0a.append(", md5='");
            sbM0a.append(this.f368h);
            sbM0a.append('\'');
            sbM0a.append(", size=");
            sbM0a.append(this.f369i);
            sbM0a.append(", patch=");
            sbM0a.append(this.f370j);
            sbM0a.append(", doc=");
            sbM0a.append(this.f371k);
            sbM0a.append('}');
            return sbM0a.toString();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m463a(String str, String str2) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.f363c = Integer.valueOf(jSONObject.getInt("versionCode"));
                this.f364d = jSONObject.getString("versionName");
                this.f365e = jSONObject.getString("packageName");
                this.f366f = jSONObject.getString("baseUrl");
                this.f367g = jSONObject.getString("name");
                this.f368h = jSONObject.getString("md5");
                this.f369i = jSONObject.getInt("size");
                String str3 = null;
                if (jSONObject.has("patch")) {
                    JSONArray jSONArray = jSONObject.getJSONArray("patch");
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                        int i2 = jSONObject2.has("source") ? jSONObject2.getInt("source") : 0;
                        if (i2 == this.f361a.intValue()) {
                            String string = jSONObject2.has("name") ? jSONObject2.getString("name") : null;
                            String string2 = jSONObject2.has("md5") ? jSONObject2.getString("md5") : null;
                            int i3 = jSONObject2.has("size") ? jSONObject2.getInt("size") : 0;
                            if (string != null && string2 != null && i3 > 0) {
                                this.f370j = new a(i2, string, string2, i3);
                            }
                            break;
                        }
                    }
                }
                if (!TextUtils.isEmpty(str2)) {
                    String str4 = "doc-" + str2;
                    if (jSONObject.has(str4)) {
                        str3 = str4;
                    } else if (jSONObject.has("doc")) {
                        str3 = "doc";
                    }
                } else if (jSONObject.has("doc")) {
                    str3 = "doc";
                }
                if (str3 == null) {
                    return true;
                }
                this.f371k = new ArrayList();
                JSONArray jSONArray2 = jSONObject.getJSONArray(str3);
                for (int i4 = 0; i4 < jSONArray2.length(); i4++) {
                    this.f371k.add(jSONArray2.getString(i4));
                }
                return true;
            } catch (JSONException e) {
                e.printStackTrace();
                return false;
            }
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ boolean m461a(C0184g c0184g) {
            Integer num;
            return (c0184g.f361a == null || (num = c0184g.f362b) == null || num.intValue() <= c0184g.f361a.intValue()) ? false : true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static void m447d() {
        if (f348f != null) {
            BaseActivity baseActivityM153b = C0018g.m147c().m153b(MainActivity.class);
            InterfaceC0096a interfaceC0096a = (baseActivityM153b == null || baseActivityM153b.isFinishing() || !(baseActivityM153b instanceof InterfaceC0096a)) ? null : (InterfaceC0096a) baseActivityM153b;
            if (interfaceC0096a != null) {
                interfaceC0096a.mo226a(f348f);
                f348f = null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m438a(UpgradeService upgradeService, String str) {
        InterfaceC0096a interfaceC0096aM460c = upgradeService.m460c();
        if (interfaceC0096aM460c != null) {
            interfaceC0096aM460c.mo227a(str);
        }
        C0014c.m119a(upgradeService.getApplicationContext(), str);
        upgradeService.m457a(0L);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m445b(UpgradeService upgradeService, int i, int i2) {
        InterfaceC0096a interfaceC0096aM460c = upgradeService.m460c();
        if (interfaceC0096aM460c != null) {
            interfaceC0096aM460c.mo225a(i, i2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m446c(UpgradeService upgradeService) {
        InterfaceC0096a interfaceC0096aM460c = upgradeService.m460c();
        if (interfaceC0096aM460c != null) {
            interfaceC0096aM460c.mo236i();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m459b() {
        File[] fileArrListFiles = C0010d.m98a().listFiles(new FileFilter() { // from class: a.b.b.e.v0
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return file.getName().endsWith(".apk");
            }
        });
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            return;
        }
        int iIntValue = ((Integer) C0010d.m108b(this.f350a, "SOURCE")).intValue();
        int iM97a = C0010d.m97a(this.f350a, "com.autoai.ar");
        for (File file : fileArrListFiles) {
            PackageInfo packageArchiveInfo;
            try {
                packageArchiveInfo = this.f350a.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 1);
            } catch (Exception unused) {
                packageArchiveInfo = null;
            }
            if (packageArchiveInfo == null) {
                continue;
            }
            if (getPackageName().equals(packageArchiveInfo.packageName)) {
                String str = null;
                byte[] bArr = readZipEntry(file, "assets/build.json");
                if (bArr != null) {
                    try {
                        str = new String(bArr, "UTF-8");
                    } catch (UnsupportedEncodingException e) {
                        e.printStackTrace();
                        str = null;
                    }
                }
                int i = 0;
                if (!TextUtils.isEmpty(str)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        if (jSONObject.has("USER")) {
                            jSONObject.getString("USER");
                        }
                        int i2 = jSONObject.has("SOURCE") ? jSONObject.getInt("SOURCE") : 0;
                        try {
                            if (jSONObject.has("DATE")) {
                                jSONObject.getString("DATE");
                            }
                            if (jSONObject.has("TIME")) {
                                jSONObject.getLong("TIME");
                            }
                            i = i2;
                        } catch (JSONException e5) {
                            i = i2;
                            e5.printStackTrace();
                        }
                    } catch (JSONException e6) {
                        e6.printStackTrace();
                        i = 0;
                    }
                }
                if (iIntValue > i) {
                    file.delete();
                }
            } else if ("com.autoai.ar".equals(packageArchiveInfo.packageName) && iM97a >= packageArchiveInfo.versionCode) {
                file.delete();
            }
        }
    }

    /** Reads one entry of an APK; null when it is missing or unreadable. */
    private static byte[] readZipEntry(File apk, String entryName) {
        ZipFile zipFile = null;
        InputStream inputStream = null;
        try {
            zipFile = new ZipFile(apk.getAbsolutePath());
            ZipEntry entry = zipFile.getEntry(entryName);
            if (entry == null || entry.isDirectory() || entry.getSize() <= 0) {
                return null;
            }
            byte[] bArr = new byte[(int) entry.getSize()];
            inputStream = zipFile.getInputStream(entry);
            int offset = 0;
            while (offset < bArr.length) {
                int read = inputStream.read(bArr, offset, bArr.length - offset);
                if (read == -1) {
                    break;
                }
                offset += read;
            }
            return bArr;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        } finally {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
            }
            if (zipFile != null) {
                try {
                    zipFile.close();
                } catch (IOException unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m437a(UpgradeService upgradeService, int i, int i2) {
        InterfaceC0096a interfaceC0096aM460c = upgradeService.m460c();
        if (interfaceC0096aM460c != null) {
            interfaceC0096aM460c.mo229b(i, i2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m457a(long j) {
        this.f351b.removeMessages(10);
        if (j > 0) {
            this.f351b.sendEmptyMessageDelayed(10, j);
        } else {
            this.f351b.sendEmptyMessage(10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX INFO: renamed from: a */
    public final String m455a(String str) {
        HttpURLConnection httpURLConnection = null;
        InputStream inputStream = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setRequestProperty("User-Agent", "PacificHttpClient");
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(30000);
            if (404 != httpURLConnection.getResponseCode()) {
                inputStream = httpURLConnection.getInputStream();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "utf-8"));
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                }
                return sb.toString();
            }
            throw new RuntimeException("404" + str.substring(str.lastIndexOf("/")));
        } catch (Exception e5) {
            e5.printStackTrace();
            return null;
        } finally {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
            }
            if (httpURLConnection != null) {
                try {
                    httpURLConnection.disconnect();
                } catch (Exception unused2) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final File m454a(String str, File file, String str2, String str3) {
        File file2 = new File(file, str2 + ".tmp");
        int length;
        int contentLength = 0;
        try {
            if (file2.exists()) {
                length = (int) file2.length();
            } else {
                file2.createNewFile();
                length = 0;
            }
            if (length > 0) {
                HttpURLConnection probe = (HttpURLConnection) new URL(str).openConnection();
                try {
                    probe.setRequestProperty("User-Agent", "PacificHttpClient");
                    probe.setConnectTimeout(10000);
                    probe.setReadTimeout(30000);
                    if (200 != probe.getResponseCode()) {
                        throw new C0181d("!200" + str.substring(str.lastIndexOf("/")));
                    }
                    contentLength = probe.getContentLength();
                } finally {
                    probe.disconnect();
                }
            }
            HttpURLConnection connection = (HttpURLConnection) new URL(str).openConnection();
            try {
                connection.setRequestProperty("Range", "bytes=" + length + "-");
                connection.setConnectTimeout(10000);
                connection.setReadTimeout(30000);
                if (206 != connection.getResponseCode()) {
                    throw new C0181d("!206" + str.substring(str.lastIndexOf("/")));
                }
                int responseLength = connection.getContentLength();
                if (contentLength == 0) {
                    contentLength = responseLength;
                } else if (contentLength != responseLength + length) {
                    file2.delete();
                    throw new C0181d("!size" + str.substring(str.lastIndexOf("/")));
                }
                InputStream inputStream = connection.getInputStream();
                FileOutputStream outputStream = new FileOutputStream(file2, true);
                try {
                    byte[] buffer = new byte[1024];
                    int count;
                    while ((count = inputStream.read(buffer)) > 0) {
                        outputStream.write(buffer, 0, count);
                        length += count;
                        Message message = Message.obtain();
                        message.what = str2.endsWith(".apk") ? 2 : 5;
                        message.arg1 = length;
                        message.arg2 = contentLength;
                        this.f351b.sendMessage(message);
                    }
                    outputStream.flush();
                } finally {
                    try {
                        outputStream.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    try {
                        inputStream.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
                if (!TextUtils.equals(C0010d.m102a(file2), str3)) {
                    file2.delete();
                    throw new C0181d("!md5" + str.substring(str.lastIndexOf("/")));
                }
                File file3 = new File(file, str2);
                if (!file2.renameTo(file3)) {
                    throw new C0181d("!rename" + str.substring(str.lastIndexOf("/")));
                }
                return file3;
            } finally {
                try {
                    connection.disconnect();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m443b(Context context) {
        Intent intent = new Intent(context, (Class<?>) UpgradeService.class);
        intent.putExtra("KEY", -1);
        context.startService(intent);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m458a(String str, File file, File file2, String str2) {
        try {
            if (C0221BS.nativePatch(str, file.getAbsolutePath(), file2.getAbsolutePath())) {
                if (TextUtils.equals(C0010d.m102a(file), str2)) {
                    return true;
                }
                file.delete();
                file2.delete();
                throw new C0181d("!md5");
            }
            throw new C0182e("!patch");
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m436a(Context context, long j) {
        Intent intent = new Intent(context, (Class<?>) UpgradeService.class);
        intent.putExtra("KEY", 0);
        intent.putExtra("DELAY", j);
        context.startService(intent);
    }

    /* JADX INFO: renamed from: a */
    public static void m435a(Context context) {
        Intent intent = new Intent(context, (Class<?>) UpgradeService.class);
        intent.putExtra("KEY", 2);
        context.startService(intent);
    }
}
