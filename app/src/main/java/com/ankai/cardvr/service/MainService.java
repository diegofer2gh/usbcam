package com.ankai.cardvr.service;

import com.die2ff.usbcam.R;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.media.SoundPool;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import android.util.AndroidRuntimeException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.ankai.cardvr.p024ui.BaseActivity;
import com.ankai.cardvr.p024ui.GuideActivity;
import com.ankai.cardvr.p024ui.view.FloatWindow;
import com.ankai.cardvr.receiver.MainBroadcastReceiver;
import com.ankai.cardvr.service.MainService;
import com.ankai.coreadas.draw.BaseDraw;
import com.ankai.coredvr.DvrSettings;
import com.ankai.coredvr.DvrStatus;
import com.ankai.coredvr.MediaItem;
import com.ankai.coredvr.ReviewItem;
import com.ankai.dvr.service.ProxyService;
import java.util.HashMap;
import java.util.List;
import p000a.p004b.p005a.HandlerC0003c;
import p000a.p004b.p006b.p008d.C0016e;
import p000a.p004b.p006b.p008d.C0018g;
import p000a.p004b.p006b.p009e.C0048o0;
import p000a.p004b.p006b.p009e.C0056s0;
import p000a.p004b.p006b.p009e.p010w0.C0064a;
import p000a.p004b.p017d.EnumC0104c;
import p000a.p004b.p017d.InterfaceC0105d;
import p000a.p004b.p017d.p018g.C0131l0;
import p000a.p004b.p017d.p018g.InterfaceC0108a;
import p000a.p004b.p019e.p022c.C0157h;
import p000a.p004b.p023f.C0161c;

/* JADX INFO: loaded from: classes.dex */
public class MainService extends ProxyService {

    /* JADX INFO: renamed from: v */
    public static long f327v;

    /* JADX INFO: renamed from: w */
    public static HashMap<String, ViewGroup> f328w = new HashMap<>();

    /* JADX INFO: renamed from: x */
    public static boolean f329x = false;

    /**
     * MD5 of the certificate this build is signed with, in the {@code AA:BB:…} form produced
     * by {@code C0161c.m312a}. The vendor hard-coded its own certificate here to flag
     * re-signed builds with a "Crack" badge; the fork declares its own instead.
     */
    public static final String FORK_CERTIFICATE_MD5 =
            "4B:CE:F8:EC:EC:32:13:9D:EB:BA:16:EE:E5:4D:28:21";

    /* JADX INFO: renamed from: y */
    public static String f330y = "";

    /* JADX INFO: renamed from: m */
    public C0064a f332m;

    /* JADX INFO: renamed from: o */
    public FloatWindow f334o;

    /* JADX INFO: renamed from: p */
    public View f335p;

    /* JADX INFO: renamed from: q */
    public View f336q;

    /* JADX INFO: renamed from: r */
    public TextureView f337r;

    /* JADX INFO: renamed from: s */
    public BaseDraw f338s;

    /* JADX INFO: renamed from: u */
    public SoundPool f340u;

    /* JADX INFO: renamed from: l */
    public MainBroadcastReceiver f331l = new MainBroadcastReceiver();

    /* JADX INFO: renamed from: n */
    public C0177e f333n = new C0177e(this, null);

    /* JADX INFO: renamed from: t */
    @SuppressLint({"HandlerLeak"})
    public Handler f339t = new HandlerC0174b();

    /* JADX INFO: renamed from: com.ankai.cardvr.service.MainService$b */
    public class HandlerC0174b extends Handler {
        public HandlerC0174b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case -1:
                    MainService.this.m430r();
                    break;
                case 0:
                    MainService.this.m423k();
                    break;
                case 1:
                    MainService.this.m421i();
                    break;
                case 2:
                    MainService.this.m422j();
                    break;
                case 3:
                    MainService.this.m419g();
                    break;
                case 4:
                    MainService.this.m417e();
                    break;
                case 5:
                    MainService.this.m427o();
                    break;
                case 6:
                    MainService.this.m410a((Boolean) message.obj);
                    break;
                case 7:
                    MainService.this.m415d();
                    break;
                case 8:
                    MainService.this.m425m();
                    break;
                case 9:
                    MainService.this.m409a((DvrStatus) message.obj);
                    MainService.this.m432t();
                    MainService.this.m431s();
                    break;
                case 10:
                    MainService.this.m418f();
                    break;
                case 11:
                    MainService.this.m420h();
                    break;
                case 12:
                    MainService.this.m429q();
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.ankai.cardvr.service.MainService$c */
    public class C0175c extends BroadcastReceiver {
        public C0175c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Uri data;
            if (intent == null || !"android.intent.action.PACKAGE_ADDED".equals(intent.getAction()) || (data = intent.getData()) == null || !"com.autoai.ar".equals(data.getSchemeSpecificPart())) {
                return;
            }
            UpgradeService.m443b(MainService.this.f670a);
        }
    }

    /* JADX INFO: renamed from: com.ankai.cardvr.service.MainService$d */
    public class AsyncTaskC0176d extends AsyncTask<Void, Void, Void> {
        public /* synthetic */ AsyncTaskC0176d(C0173a c0173a) {
        }

        @Override // android.os.AsyncTask
        public Void doInBackground(Void[] voidArr) {
            Signature[] signatureArr = null;
            try {
                PackageInfo packageInfo = MainService.this.f670a.getPackageManager().getPackageInfo(MainService.this.f670a.getPackageName(), 64);
                signatureArr = packageInfo == null ? null : packageInfo.signatures;
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
            }
            Signature signature = (signatureArr == null || signatureArr.length <= 0) ? null : signatureArr[0];
            if (signature != null) {
                MainService.f330y = C0161c.m312a(signature.toByteArray());
                // The vendor compared against its own certificate and painted a red "Crack"
                // badge over the preview for anything else. This fork is signed with its own
                // key (the vendor's private key is not available), so the expected value is
                // this build's certificate: the badge means "not signed by this fork", not
                // "not signed by the vendor".
                MainService.f329x = !MainService.FORK_CERTIFICATE_MD5.equals(MainService.f330y);
            }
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

    /* JADX INFO: renamed from: com.ankai.cardvr.service.MainService$e */
    public class C0177e {

        /* JADX INFO: renamed from: a */
        public int f345a;

        /* JADX INFO: renamed from: b */
        public int f346b;

        /* JADX INFO: renamed from: c */
        public int f347c;

        public /* synthetic */ C0177e(MainService mainService, C0173a c0173a) {
        }
    }

    public MainService() {
        new C0175c();
    }

    /* JADX INFO: renamed from: d */
    public final void m415d() {
        // Vendor stub: the "notification" setting toggles this handler, but the body was
        // always empty in the shipped APK, so the option is kept hidden in Settings.
        C0016e.m131a(this, "is_notification");
    }

    /* JADX INFO: renamed from: g */
    public final void m419g() {
        if (C0018g.m147c().m151a() || C0018g.m147c().m155b()) {
            return;
        }
        C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.q0
            @Override // p000a.p004b.p006b.p008d.C0018g.a
            /* JADX INFO: renamed from: a */
            public final void mo156a(Object obj) {
                MainService.m391b((BaseActivity) obj);
            }
        });
    }

    /* JADX INFO: renamed from: m */
    public final void m425m() {
        // Vendor stub: the "snapshot sound" setting toggles this handler, but the body was
        // always empty in the shipped APK, so the option is kept hidden in Settings.
        C0016e.m131a(this, "is_snapshot_sound");
    }

    /* JADX INFO: renamed from: o */
    public final void m427o() {
        C0016e.m131a(this, "is_window_preview");
        C0016e.m131a(this, "is_window");
        if (this.f334o != null) {
            m426n();
            this.f334o.m540a();
            this.f334o = null;
            this.f336q = null;
            this.f335p = null;
        }
    }

    @Override // com.ankai.dvr.service.ProxyService, android.app.Service
    public IBinder onBind(Intent intent) {
        C0064a c0064a = this.f332m;
        if (c0064a != null) {
            c0064a.m158a();
        }
        return null;
    }

    @Override // com.ankai.dvr.service.ProxyService, android.app.Service
    public void onCreate() {
        super.onCreate();
        C0018g.m147c().f99a = this;
        MainBroadcastReceiver mainBroadcastReceiver = this.f331l;
        registerReceiver(mainBroadcastReceiver, mainBroadcastReceiver.m380a());
        Handler handler = this.f339t;
        C0173a c0173a = null;
        handler.sendMessage(handler.obtainMessage(9, null));
        if (this.f332m == null) {
            this.f332m = new C0064a(this);
            this.f332m.m173b();
        }
        new AsyncTaskC0176d(c0173a).execute(new Void[0]);
    }

    @Override // com.ankai.dvr.service.ProxyService, android.app.Service
    public void onDestroy() {
        C0064a c0064a = this.f332m;
        if (c0064a != null) {
            c0064a.m179c();
            this.f332m = null;
        }
        SoundPool soundPool = this.f340u;
        try {
            if (soundPool != null) {
                try {
                    soundPool.release();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                this.f340u = null;
            }
            unregisterReceiver(this.f331l);
            C0018g.m147c().f99a = null;
            super.onDestroy();
        } catch (Throwable th) {
            this.f340u = null;
            throw th;
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        String stringExtra;
        if (intent != null && (stringExtra = intent.getStringExtra("app")) != null) {
            byte b = -1;
            int iHashCode = stringExtra.hashCode();
            if (iHashCode != 1237199610) {
                if (iHashCode != 1979581596) {
                    if (iHashCode == 1979662429 && stringExtra.equals("APP_HOME")) {
                        b = 0;
                    }
                } else if (stringExtra.equals("APP_EXIT")) {
                    b = 2;
                }
            } else if (stringExtra.equals("APP_ENTER")) {
                b = 1;
            }
            if (b == 0) {
                m423k();
            } else if (b == 1) {
                m421i();
            } else if (b == 2 && !C0018g.m147c().m151a()) {
                C0018g.m147c().m149a(C0048o0.f150a);
            }
        }
        return super.onStartCommand(intent, i, i2);
    }

    /* JADX INFO: renamed from: p */
    public final void m428p() {
        if (this.f334o == null) {
            this.f334o = new FloatWindow(this);
            this.f334o.setOnWindowClickListener(new C0056s0(this));
        }
        if (this.f336q == null) {
            this.f336q = LayoutInflater.from(this).inflate(R.layout.window_status, (ViewGroup) null);
            this.f336q.setId(R.id.window_status);
            this.f336q.findViewById(R.id.close_iv).setOnClickListener(new View.OnClickListener() { // from class: a.b.b.e.u0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MainService.this.m416d(view);
                }
            });
        }
        this.f334o.m538a(this.f336q).m544b(0.25f).m537a(100, 100).m536a(0.5f).m539a(false).m548d();
        m426n();
        m432t();
    }

    /* JADX INFO: renamed from: q */
    public final void m429q() {
    }

    /* JADX INFO: renamed from: r */
    public final void m430r() {
        Log.d("app", "test");
        C0064a c0064a = this.f332m;
        if (c0064a != null) {
            c0064a.m184d();
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m431s() {
    }

    /* JADX INFO: renamed from: t */
    public final void m432t() {
        View view;
        if (this.f334o == null || (view = this.f336q) == null) {
            return;
        }
        ImageView imageView = (ImageView) view.findViewById(R.id.tag_iv);
        C0177e c0177e = this.f333n;
        if (c0177e.f346b == 0 || c0177e.f345a == 0) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
            imageView.setImageResource(this.f333n.f345a);
        }
        this.f334o.m542a(5);
    }

    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m414c(View view) {
        Handler handler = this.f339t;
        handler.sendMessage(handler.obtainMessage(6, false));
    }

    /* JADX INFO: renamed from: d */
    public /* synthetic */ void m416d(View view) {
        this.f339t.sendEmptyMessage(5);
    }

    /* JADX INFO: renamed from: e */
    public final void m417e() {
        C0016e.m134b(this, "is_window", true);
        C0016e.m134b(this, "is_window_preview", true);
        if (C0018g.m147c().m151a()) {
            return;
        }
        C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.m0
            @Override // p000a.p004b.p006b.p008d.C0018g.a
            /* JADX INFO: renamed from: a */
            public final void mo156a(Object obj) {
                ((BaseActivity) obj).finish();
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public final void m418f() {
        if (!C0018g.m147c().m155b() || this.f334o == null) {
            return;
        }
        m426n();
        this.f334o.m545b();
    }

    /* JADX INFO: renamed from: h */
    public final void m420h() {
        if (C0018g.m147c().m155b() || !C0016e.m133a((Context) this, "is_window", false)) {
            return;
        }
        if (!C0016e.m133a((Context) this, "is_window_preview", false)) {
            m428p();
            return;
        }
        if (!ProxyService.m695c().mo249c() || ProxyService.m695c().mo85y().m629f()) {
            m428p();
            return;
        }
        int iMo83w = ProxyService.m695c().mo83w();
        int iMo86z = ProxyService.m695c().mo86z();
        if (iMo83w == 0 || iMo86z == 0) {
            return;
        }
        m424l();
        if (this.f335p == null) {
            this.f335p = LayoutInflater.from(this).inflate(R.layout.window_preview, (ViewGroup) null);
            this.f335p.setId(R.id.window_preview);
            this.f335p.findViewById(R.id.close_iv).setOnClickListener(new View.OnClickListener() { // from class: a.b.b.e.p0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MainService.this.m413b(view);
                }
            });
            this.f335p.findViewById(R.id.change_iv).setOnClickListener(new View.OnClickListener() { // from class: a.b.b.e.r0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MainService.this.m414c(view);
                }
            });
        }
        this.f334o.m538a(this.f335p).m544b(1.0f).m537a(iMo83w / 3, iMo86z / 3).m536a(0.1f).m539a(true).m548d();
        View view = this.f335p;
        if (view != null) {
            FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.preview_layout);
            if (this.f337r == null) {
                this.f337r = C0157h.m303a(this, frameLayout, new FrameLayout.LayoutParams(-1, -1));
            }
            String string = toString();
            if (!ProxyService.m694b().mo17c() || !ProxyService.m694b().mo21a() || !ProxyService.m694b().mo22b()) {
                if (this.f338s != null) {
                    f328w.remove(string);
                    this.f338s.m550a();
                    frameLayout.removeView(this.f338s);
                    this.f338s = null;
                    return;
                }
                return;
            }
            if (this.f338s == null) {
                this.f338s = null;
                if (this.f338s != null) {
                    f328w.put(string, frameLayout);
                    if (ProxyService.m694b() instanceof HandlerC0003c) {
                        this.f338s.m551a(((HandlerC0003c) ProxyService.m694b()).m19e("get_capture_car_by_proxy"));
                    }
                    this.f338s.setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 17));
                    frameLayout.addView(this.f338s);
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m421i() {
        if (C0018g.m147c().m151a() || !C0018g.m147c().m155b()) {
            m407a(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setComponent(new ComponentName(getPackageName(), GuideActivity.class.getName())).setFlags(270532608));
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m422j() {
        if (C0018g.m147c().m151a()) {
            return;
        }
        C0018g.m147c().m149a(C0048o0.f150a);
    }

    /* JADX INFO: renamed from: k */
    public final void m423k() {
        m407a(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME").setFlags(268435456));
    }

    /* JADX INFO: renamed from: l */
    public final void m424l() {
        if (this.f334o == null) {
            this.f334o = new FloatWindow(this);
            this.f334o.setOnWindowClickListener(new C0056s0(this));
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m426n() {
        if (this.f337r != null) {
            C0157h.m304a(this);
            this.f337r = null;
        }
        BaseDraw baseDraw = this.f338s;
        if (baseDraw != null) {
            baseDraw.m550a();
            ViewGroup viewGroupRemove = f328w.remove(toString());
            if (viewGroupRemove != null) {
                viewGroupRemove.removeView(this.f338s);
            }
            this.f338s = null;
        }
        f328w.clear();
    }

    /* JADX INFO: renamed from: com.ankai.cardvr.service.MainService$a */
    public class C0173a implements InterfaceC0108a {
        public C0173a() {
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: a */
        public void mo160a(final InterfaceC0105d interfaceC0105d) {
            MainService.this.m696a(3000L);
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.c
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo160a(interfaceC0105d);
                }
            });
            MainService.this.f339t.sendEmptyMessage(6);
            Handler handler = MainService.this.f339t;
            handler.sendMessage(handler.obtainMessage(9, null));
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo160a(interfaceC0105d);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: b */
        public void mo177b(InterfaceC0105d interfaceC0105d, ParcelFileDescriptor parcelFileDescriptor, int i, int i2, int i3, int i4, int i5) {
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo177b(interfaceC0105d, parcelFileDescriptor, i, i2, i3, i4, i5);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: c */
        public void mo180c(final InterfaceC0105d interfaceC0105d) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.l0
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo180c(interfaceC0105d);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo180c(interfaceC0105d);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: d */
        public void mo185d(InterfaceC0105d interfaceC0105d) {
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo185d(interfaceC0105d);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: e */
        public void mo188e(final InterfaceC0105d interfaceC0105d) {
            MainService.this.m696a(0L);
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.m
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo188e(interfaceC0105d);
                }
            });
            MainService.this.f339t.sendEmptyMessageDelayed(6, 500L);
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo188e(interfaceC0105d);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: f */
        public void mo192f(final InterfaceC0105d interfaceC0105d, final String str) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.c0
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo192f(interfaceC0105d, str);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo192f(interfaceC0105d, str);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: g */
        public void mo194g(final InterfaceC0105d interfaceC0105d, final String str) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.z
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo194g(interfaceC0105d, str);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo194g(interfaceC0105d, str);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: h */
        public void mo196h(final InterfaceC0105d interfaceC0105d, final String str) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.d
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo196h(interfaceC0105d, str);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo196h(interfaceC0105d, str);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: i */
        public void mo197i(final InterfaceC0105d interfaceC0105d) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.b
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo197i(interfaceC0105d);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo197i(interfaceC0105d);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: j */
        public void mo199j(final InterfaceC0105d interfaceC0105d) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.g0
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo199j(interfaceC0105d);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo199j(interfaceC0105d);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: k */
        public void mo201k(InterfaceC0105d interfaceC0105d) {
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo201k(interfaceC0105d);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: l */
        public void mo203l(final InterfaceC0105d interfaceC0105d) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.h
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo203l(interfaceC0105d);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo203l(interfaceC0105d);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: m */
        public void mo204m(InterfaceC0105d interfaceC0105d) {
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo204m(interfaceC0105d);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: n */
        public void mo205n(InterfaceC0105d interfaceC0105d) {
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo205n(interfaceC0105d);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: o */
        public void mo206o(final InterfaceC0105d interfaceC0105d) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.j
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo206o(interfaceC0105d);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo206o(interfaceC0105d);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: b */
        public void mo174b(final InterfaceC0105d interfaceC0105d) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.g
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo174b(interfaceC0105d);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo174b(interfaceC0105d);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: d */
        public void mo186d(final InterfaceC0105d interfaceC0105d, final int i, final int i2) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.n
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo186d(interfaceC0105d, i, i2);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo186d(interfaceC0105d, i, i2);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: k */
        public void mo202k(final InterfaceC0105d interfaceC0105d, final String str) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.k0
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo202k(interfaceC0105d, str);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo202k(interfaceC0105d, str);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: c */
        public void mo183c(final InterfaceC0105d interfaceC0105d, final String str) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.o
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo183c(interfaceC0105d, str);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo183c(interfaceC0105d, str);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: f */
        public void mo191f(final InterfaceC0105d interfaceC0105d) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.f
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo191f(interfaceC0105d);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo191f(interfaceC0105d);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: g */
        public void mo193g(final InterfaceC0105d interfaceC0105d) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.j0
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo193g(interfaceC0105d);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo193g(interfaceC0105d);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: h */
        public void mo195h(final InterfaceC0105d interfaceC0105d) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.b0
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo195h(interfaceC0105d);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo195h(interfaceC0105d);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: i */
        public void mo198i(final InterfaceC0105d interfaceC0105d, final String str) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.i0
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo198i(interfaceC0105d, str);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo198i(interfaceC0105d, str);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: j */
        public void mo200j(final InterfaceC0105d interfaceC0105d, final String str) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.y
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo200j(interfaceC0105d, str);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo200j(interfaceC0105d, str);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: b */
        public void mo178b(final InterfaceC0105d interfaceC0105d, final String str) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.i
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo178b(interfaceC0105d, str);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo178b(interfaceC0105d, str);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: d */
        public void mo187d(final InterfaceC0105d interfaceC0105d, final String str) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.t
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo187d(interfaceC0105d, str);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo187d(interfaceC0105d, str);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: c */
        public void mo181c(final InterfaceC0105d interfaceC0105d, final int i) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.e0
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo181c(interfaceC0105d, i);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo181c(interfaceC0105d, i);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: e */
        public void mo190e(final InterfaceC0105d interfaceC0105d, final String str) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.u
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo190e(interfaceC0105d, str);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo190e(interfaceC0105d, str);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: a */
        public void mo163a(final InterfaceC0105d interfaceC0105d, final int i, final int i2) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.s
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo163a(interfaceC0105d, i, i2);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo163a(interfaceC0105d, i, i2);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: b */
        public void mo176b(final InterfaceC0105d interfaceC0105d, final int i, final int i2) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.l
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo176b(interfaceC0105d, i, i2);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo176b(interfaceC0105d, i, i2);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: c */
        public void mo182c(final InterfaceC0105d interfaceC0105d, final int i, final int i2) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.w
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo182c(interfaceC0105d, i, i2);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo182c(interfaceC0105d, i, i2);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: e */
        public void mo189e(final InterfaceC0105d interfaceC0105d, final int i, final int i2) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.e
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo189e(interfaceC0105d, i, i2);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo189e(interfaceC0105d, i, i2);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: a */
        public void mo169a(InterfaceC0105d interfaceC0105d, ParcelFileDescriptor parcelFileDescriptor, int i, int i2, int i3, int i4, int i5) {
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo169a(interfaceC0105d, parcelFileDescriptor, i, i2, i3, i4, i5);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: b */
        public void mo175b(final InterfaceC0105d interfaceC0105d, final int i) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.d0
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo175b(interfaceC0105d, i);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo175b(interfaceC0105d, i);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: a */
        public void mo172a(final InterfaceC0105d interfaceC0105d, final String str) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.a
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo172a(interfaceC0105d, str);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo172a(interfaceC0105d, str);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: a */
        public void mo170a(final InterfaceC0105d interfaceC0105d, final DvrSettings dvrSettings) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.q
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo170a(interfaceC0105d, dvrSettings);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo170a(interfaceC0105d, dvrSettings);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: a */
        public void mo171a(final InterfaceC0105d interfaceC0105d, final DvrStatus dvrStatus) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.k
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo171a(interfaceC0105d, dvrStatus);
                }
            });
            Handler handler = MainService.this.f339t;
            handler.sendMessage(handler.obtainMessage(9, dvrStatus));
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo171a(interfaceC0105d, dvrStatus);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: a */
        public void mo162a(final InterfaceC0105d interfaceC0105d, final int i) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.h0
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo162a(interfaceC0105d, i);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo162a(interfaceC0105d, i);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: a */
        public void mo166a(final InterfaceC0105d interfaceC0105d, final int i, final List<MediaItem> list) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.r
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo166a(interfaceC0105d, i, list);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo166a(interfaceC0105d, i, list);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: a */
        public void mo164a(final InterfaceC0105d interfaceC0105d, final int i, final long j, final ReviewItem reviewItem) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.f0
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo164a(interfaceC0105d, i, j, reviewItem);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo164a(interfaceC0105d, i, j, reviewItem);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: a */
        public void mo165a(final InterfaceC0105d interfaceC0105d, final int i, final String str) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.p
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo165a(interfaceC0105d, i, str);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo165a(interfaceC0105d, i, str);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: a */
        public void mo161a(final InterfaceC0105d interfaceC0105d, final float f, final float f2, final float f3) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.v
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo161a(interfaceC0105d, f, f2, f3);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo161a(interfaceC0105d, f, f2, f3);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: a */
        public void mo167a(final InterfaceC0105d interfaceC0105d, final EnumC0104c enumC0104c) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.a0
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo167a(interfaceC0105d, enumC0104c);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo167a(interfaceC0105d, enumC0104c);
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: a */
        public void mo168a(final InterfaceC0105d interfaceC0105d, final EnumC0104c enumC0104c, final byte[] bArr) {
            C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.x
                @Override // p000a.p004b.p006b.p008d.C0018g.a
                /* JADX INFO: renamed from: a */
                public final void mo156a(Object obj) {
                    ((BaseActivity) obj).mo168a(interfaceC0105d, enumC0104c, bArr);
                }
            });
            C0064a c0064a = MainService.this.f332m;
            if (c0064a != null) {
                c0064a.mo168a(interfaceC0105d, enumC0104c, bArr);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m388b(final Context context) {
        if (ProxyService.f665g) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - f327v) > 5000) {
            f327v = jCurrentTimeMillis;
            if (ProxyService.f665g) {
                return;
            }
            context.startService(new Intent(context, (Class<?>) MainService.class));
            if (ProxyService.f665g) {
                return;
            }
            C0131l0.m281a(new Runnable() { // from class: a.b.b.e.t0
                @Override // java.lang.Runnable
                public final void run() {
                    MainService.m381a(context);
                }
            }, 5000L);
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m393c(BaseActivity baseActivity) {
        try {
            baseActivity.finish();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.ankai.dvr.service.ProxyService
    /* JADX INFO: renamed from: a */
    public void mo411a(final String str) {
        C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.e.n0
            @Override // p000a.p004b.p006b.p008d.C0018g.a
            /* JADX INFO: renamed from: a */
            public final void mo156a(Object obj) {
                ((BaseActivity) obj).mo469b(str);
            }
        });
    }

    @Override // com.ankai.dvr.service.ProxyService
    /* JADX INFO: renamed from: a */
    public void mo405a() {
        this.f672c = new C0173a();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m381a(Context context) {
        if (ProxyService.f665g) {
            return;
        }
        Intent intent = new Intent(MainService.class.getName());
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices != null && listQueryIntentServices.size() == 1) {
            ResolveInfo resolveInfo = listQueryIntentServices.get(0);
            ComponentName componentName = new ComponentName(resolveInfo.serviceInfo.packageName, resolveInfo.serviceInfo.name);
            Intent intent2 = new Intent(intent);
            intent2.setComponent(componentName);
            intent = intent2;
        }
        context.startService(intent);
    }

    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m413b(View view) {
        this.f339t.sendEmptyMessage(5);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m391b(BaseActivity baseActivity) {
        try {
            baseActivity.finish();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m409a(DvrStatus dvrStatus) {
        int iM615a = DvrStatus.m615a(dvrStatus);
        switch (iM615a) {
            case 0:
                C0177e c0177e = this.f333n;
                c0177e.f345a = R.drawable.status_disconnect;
                c0177e.f346b = R.string.status_disconnect;
                c0177e.f347c = iM615a;
                break;
            case 1:
                C0177e c0177e2 = this.f333n;
                c0177e2.f345a = R.drawable.status_record_off;
                c0177e2.f346b = R.string.status_record_off;
                c0177e2.f347c = iM615a;
                break;
            case 2:
                C0177e c0177e3 = this.f333n;
                c0177e3.f345a = R.drawable.status_record_on;
                c0177e3.f346b = R.string.status_record_on;
                c0177e3.f347c = iM615a;
                break;
            case 3:
                C0177e c0177e4 = this.f333n;
                c0177e4.f345a = R.drawable.status_sos;
                c0177e4.f346b = R.string.status_sos;
                c0177e4.f347c = iM615a;
                break;
            case 4:
                C0177e c0177e5 = this.f333n;
                c0177e5.f345a = R.drawable.status_tf_error;
                c0177e5.f346b = R.string.status_tf_full;
                c0177e5.f347c = iM615a;
                break;
            case 5:
                C0177e c0177e6 = this.f333n;
                c0177e6.f345a = R.drawable.status_tf_error;
                c0177e6.f346b = R.string.status_tf_error;
                c0177e6.f347c = iM615a;
                break;
            case 6:
                C0177e c0177e7 = this.f333n;
                c0177e7.f345a = R.drawable.status_tf_gone;
                c0177e7.f346b = R.string.status_tf_gone;
                c0177e7.f347c = iM615a;
                break;
            case 7:
                C0177e c0177e8 = this.f333n;
                c0177e8.f345a = R.drawable.status_playback;
                c0177e8.f346b = R.string.status_playback;
                c0177e8.f347c = iM615a;
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m408a(View view) {
        switch (view.getId()) {
            case R.id.window_preview /* 2131034275 */:
                this.f339t.sendEmptyMessage(1);
                break;
            case R.id.window_status /* 2131034276 */:
                Handler handler = this.f339t;
                handler.sendMessage(handler.obtainMessage(6, true));
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m407a(Intent intent) {
        try {
            PendingIntent.getActivity(this, 0, intent, 0).send();
        } catch (PendingIntent.CanceledException e) {
            e.printStackTrace();
            try {
                startActivity(intent);
            } catch (AndroidRuntimeException e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m410a(Boolean bool) {
        if (bool != null && !C0018g.m147c().m155b() && C0016e.m133a((Context) this, "is_window", false)) {
            C0016e.m134b(this, "is_window_preview", bool.booleanValue());
        }
        m420h();
    }

    /* JADX INFO: renamed from: a */
    public void m406a(int i, long j) {
        if (j > 0) {
            this.f339t.sendEmptyMessageDelayed(i, j);
        } else {
            this.f339t.sendEmptyMessage(i);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m412a(boolean z) {
        if (z) {
            this.f339t.removeMessages(3);
            this.f339t.removeMessages(11);
            this.f339t.sendEmptyMessageDelayed(10, 250L);
        } else {
            this.f339t.sendEmptyMessageDelayed(3, 60000L);
            this.f339t.removeMessages(10);
            this.f339t.sendEmptyMessageDelayed(11, 250L);
        }
        this.f339t.removeMessages(6);
    }
}
