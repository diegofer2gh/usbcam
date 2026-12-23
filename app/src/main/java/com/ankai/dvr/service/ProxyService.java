package com.ankai.dvr.service;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.text.TextUtils;
import java.util.ArrayList;
import p000a.p004b.p005a.HandlerC0004d;
import p000a.p004b.p006b.p007c.C0010d;
import p000a.p004b.p015c.InterfaceC0100a;
import p000a.p004b.p017d.C0102a;
import p000a.p004b.p017d.C0103b;
import p000a.p004b.p017d.InterfaceC0105d;
import p000a.p004b.p017d.p018g.InterfaceC0108a;
import p000a.p004b.p019e.p021b.C0148a;
import p000a.p004b.p019e.p021b.C0149b;

/* JADX INFO: loaded from: classes.dex */
public abstract class ProxyService extends Service {

    /* JADX INFO: renamed from: g */
    public static boolean f665g = false;

    /* JADX INFO: renamed from: i */
    public static InterfaceC0105d f667i;

    /* JADX INFO: renamed from: k */
    public static InterfaceC0100a f669k;

    /* JADX INFO: renamed from: c */
    public InterfaceC0108a f672c;

    /* JADX INFO: renamed from: e */
    public C0103b f674e;

    /* JADX INFO: renamed from: h */
    public static InterfaceC0105d f666h = new C0149b();

    /* JADX INFO: renamed from: j */
    public static InterfaceC0100a f668j = new C0148a();

    /* JADX INFO: renamed from: a */
    public Context f670a = this;

    /* JADX INFO: renamed from: b */
    public BroadcastReceiver f671b = new C0218a();

    /* JADX INFO: renamed from: d */
    @SuppressLint({"HandlerLeak"})
    public Handler f673d = new HandlerC0219b();

    /* JADX INFO: renamed from: f */
    public C0103b.b f675f = new C0220c(this);

    /* JADX INFO: renamed from: com.ankai.dvr.service.ProxyService$a */
    public class C0218a extends BroadcastReceiver {
        public C0218a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(intent.getAction())) {
                String stringExtra = intent.getStringExtra("reason");
                if (TextUtils.equals(stringExtra, "homekey") || TextUtils.equals(stringExtra, "recentapps")) {
                    ProxyService.this.mo411a(stringExtra);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ankai.dvr.service.ProxyService$b */
    public class HandlerC0219b extends Handler {
        public HandlerC0219b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            InterfaceC0105d interfaceC0105d;
            if (message.what != 0 || (interfaceC0105d = ProxyService.f667i) == null || interfaceC0105d.mo249c()) {
                return;
            }
            ArrayList<String> arrayListM241a = C0102a.m241a(ProxyService.this.f670a);
            String str = !arrayListM241a.isEmpty() ? arrayListM241a.get(0) : null;
            if (str != null ? ProxyService.f667i.mo248a(str) : false) {
                return;
            }
            ProxyService.this.m696a(5000L);
        }
    }

    /* JADX INFO: renamed from: com.ankai.dvr.service.ProxyService$c */
    public class C0220c implements C0103b.b {
        public C0220c(ProxyService proxyService) {
        }

        @Override // p000a.p004b.p017d.C0103b.b
        /* JADX INFO: renamed from: a */
        public void mo245a(String str) {
        }

        @Override // p000a.p004b.p017d.C0103b.b
        /* JADX INFO: renamed from: b */
        public void mo246b(String str) {
            InterfaceC0105d interfaceC0105d = ProxyService.f667i;
            if (interfaceC0105d == null || interfaceC0105d.mo249c()) {
                return;
            }
            ProxyService.f667i.mo248a(str);
        }

        @Override // p000a.p004b.p017d.C0103b.b
        /* JADX INFO: renamed from: c */
        public void mo247c(String str) {
            InterfaceC0105d interfaceC0105d = ProxyService.f667i;
            if (interfaceC0105d == null || interfaceC0105d.mo249c()) {
                return;
            }
            ProxyService.f667i.mo248a(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC0100a m694b() {
        InterfaceC0100a interfaceC0100a = f669k;
        return interfaceC0100a != null ? interfaceC0100a : f668j;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC0105d m695c() {
        InterfaceC0105d interfaceC0105d = f667i;
        return interfaceC0105d != null ? interfaceC0105d : f666h;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo405a();

    /* JADX INFO: renamed from: a */
    public void m696a(long j) {
        if (j > 0) {
            this.f673d.sendEmptyMessageDelayed(0, j);
        } else {
            this.f673d.removeMessages(0);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo411a(String str);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        f665g = true;
        String strM101a = C0010d.m101a(this, "dvr.json", "UTF-8");
        if (!TextUtils.isEmpty(strM101a)) {
            C0102a.m242b(strM101a);
        }
        registerReceiver(this.f671b, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
        mo405a();
        if (f667i == null) {
            f667i = HandlerC0004d.m23a(this, getPackageName(), this.f672c);
        }
        if (this.f674e == null) {
            this.f674e = new C0103b(this, this.f675f);
            this.f674e.m243a();
        }
        m696a(5000L);
    }

    @Override // android.app.Service
    public void onDestroy() {
        m696a(0L);
        unregisterReceiver(this.f671b);
        InterfaceC0100a interfaceC0100a = f669k;
        if (interfaceC0100a != null) {
            interfaceC0100a.mo18d();
            f669k = null;
        }
        C0103b c0103b = this.f674e;
        if (c0103b != null) {
            c0103b.m244b();
            this.f674e = null;
        }
        InterfaceC0105d interfaceC0105d = f667i;
        if (interfaceC0105d != null) {
            interfaceC0105d.mo250d();
            f667i = null;
            this.f672c = null;
        }
        f665g = false;
        super.onDestroy();
    }
}
