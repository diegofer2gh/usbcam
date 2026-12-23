package com.ankai.dvr.service;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.Surface;
import com.ankai.binddvr.IDvrService;
import com.ankai.binddvr.IDvrServiceCallback;
import com.ankai.binddvr.IShareSrcCallback;
import com.ankai.binddvr.IShareYUVCallback;
import com.ankai.coredvr.DvrConfig;
import com.ankai.coredvr.DvrSettings;
import com.ankai.coredvr.DvrStatus;
import com.ankai.coredvr.MediaItem;
import com.ankai.coredvr.ReviewItem;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p000a.p004b.p006b.p007c.C0010d;
import p000a.p004b.p006b.p008d.C0014c;
import p000a.p004b.p017d.C0102a;
import p000a.p004b.p017d.C0103b;
import p000a.p004b.p017d.EnumC0104c;
import p000a.p004b.p017d.HandlerC0106e;
import p000a.p004b.p017d.InterfaceC0105d;
import p000a.p004b.p017d.p018g.InterfaceC0108a;

/* JADX INFO: loaded from: classes.dex */
public class DvrService extends AbstractService {

    /* JADX INFO: renamed from: n */
    public static final Object f617n = new Object();

    /* JADX INFO: renamed from: o */
    public static final SparseArray<C0216f> f618o = new SparseArray<>();

    /* JADX INFO: renamed from: b */
    public C0103b f619b;

    /* JADX INFO: renamed from: d */
    public C0217g f621d;

    /* JADX INFO: renamed from: g */
    public boolean f624g;

    /* JADX INFO: renamed from: h */
    public boolean f625h;

    /* JADX INFO: renamed from: i */
    public long f626i;

    /* JADX INFO: renamed from: j */
    public long f627j;

    /* JADX INFO: renamed from: k */
    public InterfaceC0105d f628k;

    /* JADX INFO: renamed from: c */
    public C0103b.b f620c = new C0211a();

    /* JADX INFO: renamed from: e */
    public C0217g.c f622e = new C0212b();

    /* JADX INFO: renamed from: f */
    @SuppressLint({"HandlerLeak"})
    public Handler f623f = new HandlerC0213c();

    /* JADX INFO: renamed from: l */
    public final IDvrService.Stub f629l = new BinderC0214d();

    /* JADX INFO: renamed from: m */
    public final InterfaceC0108a f630m = new C0215e();

    /* JADX INFO: renamed from: com.ankai.dvr.service.DvrService$a */
    public class C0211a implements C0103b.b {
        public C0211a() {
        }

        @Override // p000a.p004b.p017d.C0103b.b
        /* JADX INFO: renamed from: a */
        public void mo245a(String str) {
        }

        @Override // p000a.p004b.p017d.C0103b.b
        /* JADX INFO: renamed from: b */
        public void mo246b(String str) {
            if (DvrService.this.m679a()) {
                DvrService.this.m675a(str);
            }
        }

        @Override // p000a.p004b.p017d.C0103b.b
        /* JADX INFO: renamed from: c */
        public void mo247c(String str) {
            if (DvrService.this.m679a()) {
                DvrService.this.m675a(str);
            }
        }
    }

    /* JADX INFO: renamed from: com.ankai.dvr.service.DvrService$b */
    public class C0212b implements C0217g.c {
        public C0212b() {
        }

        /** Forwards the time change to the service (the caller only sees the interface). */
        void m678a(int i, int i2, int i3, int i4, int i5, int i6) {
            DvrService.this.m678a(i, i2, i3, i4, i5, i6);
        }

        /** Forwards a GPS fix to the service (the caller only sees the interface). */
        void m677a(double d, double d2, float f) {
            DvrService.this.m677a(d, d2, f);
        }
    }

    /* JADX INFO: renamed from: com.ankai.dvr.service.DvrService$c */
    public class HandlerC0213c extends Handler {
        public HandlerC0213c() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                DvrService.this.m683c(message.arg1);
                DvrService dvrService = DvrService.this;
                if (dvrService.f621d != null) {
                    dvrService.m684d();
                    return;
                }
                return;
            }
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                DvrService.this.m682c();
            } else {
                DvrService dvrService2 = DvrService.this;
                if (dvrService2.f621d != null) {
                    dvrService2.m684d();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ankai.dvr.service.DvrService$g */
    public static final class C0217g {

        /* JADX INFO: renamed from: c */
        public Context f657c;

        /* JADX INFO: renamed from: d */
        public c f658d;

        /* JADX INFO: renamed from: a */
        public final BroadcastReceiver f655a = new a();

        /* JADX INFO: renamed from: b */
        public final LocationListener f656b = new b();

        /* JADX INFO: renamed from: e */
        public boolean f659e = false;

        /* JADX INFO: renamed from: f */
        public int f660f = 0;

        /* JADX INFO: renamed from: g */
        public boolean f661g = false;

        /* JADX INFO: renamed from: h */
        public boolean f662h = false;

        /* JADX INFO: renamed from: com.ankai.dvr.service.DvrService$g$a */
        public class a extends BroadcastReceiver {
            public a() {
            }

            /* JADX INFO: renamed from: a */
            public final void m693a() {
                Calendar calendar = Calendar.getInstance();
                int i = calendar.get(1);
                int i2 = calendar.get(2) + 1;
                int i3 = calendar.get(5);
                int i4 = calendar.get(11);
                int i5 = calendar.get(12);
                int i6 = calendar.get(13);
                calendar.get(14);
                ((C0212b) C0217g.this.f658d).m678a(i, i2, i3, i4, i5, i6);
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                String action = intent.getAction();
                if (action != null) {
                    byte b = -1;
                    int iHashCode = action.hashCode();
                    if (iHashCode != -1513032534) {
                        if (iHashCode != 502473491) {
                            if (iHashCode == 505380757 && action.equals("android.intent.action.TIME_SET")) {
                                b = 1;
                            }
                        } else if (action.equals("android.intent.action.TIMEZONE_CHANGED")) {
                            b = 2;
                        }
                    } else if (action.equals("android.intent.action.TIME_TICK")) {
                        b = 0;
                    }
                    if (b != 0) {
                        if (b == 1 || b == 2) {
                            C0217g c0217g = C0217g.this;
                            if (c0217g.f658d != null) {
                                c0217g.f660f = 0;
                                m693a();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    C0217g c0217g2 = C0217g.this;
                    if (c0217g2.f658d != null) {
                        int i = c0217g2.f660f;
                        c0217g2.f660f = i + 1;
                        if (i % 5 == 0) {
                            m693a();
                        }
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.ankai.dvr.service.DvrService$g$b */
        public class b implements LocationListener {
            public b() {
            }

            @Override // android.location.LocationListener
            public void onLocationChanged(Location location) {
                if (location == null || C0217g.this.f658d == null) {
                    return;
                }
                ((C0212b) C0217g.this.f658d).m677a(location.getLongitude(), location.getLatitude(), location.getSpeed() * 3.6f);
            }

            @Override // android.location.LocationListener
            public void onProviderDisabled(String str) {
            }

            @Override // android.location.LocationListener
            public void onProviderEnabled(String str) {
            }

            @Override // android.location.LocationListener
            public void onStatusChanged(String str, int i, Bundle bundle) {
            }
        }

        /* JADX INFO: renamed from: com.ankai.dvr.service.DvrService$g$c */
        public interface c {
        }

        public /* synthetic */ C0217g(Context context, c cVar, C0211a c0211a) {
            this.f657c = context;
            this.f658d = cVar;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m692a(C0217g c0217g) {
            if (c0217g.f661g || c0217g.f662h) {
                c0217g.f661g = false;
                c0217g.f662h = false;
                ((LocationManager) c0217g.f657c.getSystemService("location")).removeUpdates(c0217g.f656b);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ InterfaceC0105d m672c(DvrService dvrService, int i) {
        C0216f c0216fM680b = dvrService.m680b(i);
        if (c0216fM680b != null) {
            return c0216fM680b.f636a;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ RemoteCallbackList m673d(DvrService dvrService, int i) {
        C0216f c0216fM680b = dvrService.m680b(i);
        if (c0216fM680b != null) {
            return c0216fM680b.f637b;
        }
        return null;
    }

    @Override // com.ankai.dvr.service.AbstractService, android.app.Service
    public void onCreate() {
        super.onCreate();
        String strM101a = C0010d.m101a(this, "dvr.json", "UTF-8");
        if (!TextUtils.isEmpty(strM101a)) {
            C0102a.m242b(strM101a);
        }
        if (this.f619b == null) {
            this.f619b = new C0103b(this, this.f620c);
            this.f619b.m243a();
        }
        this.f624g = false;
        this.f625h = false;
        if (this.f621d == null) {
            this.f621d = new C0217g(this, this.f622e, null);
        }
    }

    @Override // com.ankai.dvr.service.AbstractService, android.app.Service
    public void onDestroy() {
        C0217g c0217g = this.f621d;
        if (c0217g != null) {
            C0217g.m692a(c0217g);
            C0217g c0217g2 = this.f621d;
            if (c0217g2.f659e) {
                c0217g2.f659e = false;
                c0217g2.f660f = 0;
                c0217g2.f657c.unregisterReceiver(c0217g2.f655a);
            }
            this.f621d = null;
        }
        C0103b c0103b = this.f619b;
        if (c0103b != null) {
            c0103b.m244b();
            this.f619b = null;
        }
        m681b();
        super.onDestroy();
    }

    /* JADX INFO: renamed from: b */
    public final C0216f m680b(int i) {
        C0216f c0216f;
        synchronized (f617n) {
            c0216f = f618o.get(i);
        }
        return c0216f;
    }

    /* JADX INFO: renamed from: c */
    public final void m683c(int i) {
        synchronized (f617n) {
            C0216f c0216f = f618o.get(i);
            if (c0216f != null) {
                C0216f.m685a(c0216f);
                f618o.remove(i);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m684d() {
        boolean z;
        boolean z2;
        synchronized (f617n) {
            int size = f618o.size();
            if (size > 0) {
                int i = 0;
                while (true) {
                    if (i < size) {
                        DvrStatus dvrStatusMo85y = f618o.valueAt(i).f636a.mo85y();
                        if (dvrStatusMo85y.m635i() && dvrStatusMo85y.m625d()) {
                            z = true;
                            z2 = true;
                            break;
                        }
                        i++;
                    } else {
                        z = true;
                    }
                }
            } else {
                z = false;
            }
            z2 = false;
        }
        if (this.f621d != null) {
            if (!this.f624g && z) {
                this.f623f.sendEmptyMessage(2);
            } else {
                this.f623f.removeMessages(2);
            }
            if (!this.f625h && z2) {
                C0217g c0217g = this.f621d;
                if (c0217g.f661g) {
                    return;
                }
                LocationManager locationManager = (LocationManager) c0217g.f657c.getSystemService("location");
                if (locationManager.isProviderEnabled("gps")) {
                    locationManager.requestLocationUpdates("gps", 2000L, 0.0f, c0217g.f656b);
                    c0217g.f661g = true;
                    c0217g.f662h = false;
                    return;
                } else {
                    if (c0217g.f662h || !locationManager.isProviderEnabled("network")) {
                        return;
                    }
                    locationManager.requestLocationUpdates("network", 2000L, 0.0f, c0217g.f656b);
                    c0217g.f661g = false;
                    c0217g.f662h = true;
                    return;
                }
            }
            C0217g.m692a(this.f621d);
        }
    }

    @Override // com.ankai.dvr.service.AbstractService
    /* JADX INFO: renamed from: a */
    public IBinder mo665a(String str, String str2, String str3, String str4) {
        if (IDvrService.class.getName().equals(str) && getPackageName().equals(str2) && getPackageName().equals(str3)) {
            return this.f629l;
        }
        return null;
    }

    /* JADX INFO: renamed from: com.ankai.dvr.service.DvrService$e */
    public class C0215e implements InterfaceC0108a {
        public C0215e() {
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: a */
        public void mo160a(InterfaceC0105d interfaceC0105d) {
            int iMo251r = interfaceC0105d.mo251r();
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, iMo251r);
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i)).mo93c(iMo251r);
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
            Handler handler = DvrService.this.f623f;
            handler.sendMessage(handler.obtainMessage(0, iMo251r, 0));
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: b */
        public void mo177b(InterfaceC0105d interfaceC0105d, ParcelFileDescriptor parcelFileDescriptor, int i, int i2, int i3, int i4, int i5) {
            int i6;
            int i7;
            ParcelFileDescriptor parcelFileDescriptorM555D;
            C0216f c0216fM680b = DvrService.this.m680b(interfaceC0105d.mo251r());
            if (c0216fM680b != null) {
                c0216fM680b.f648m = true;
                c0216fM680b.f649n = i;
                c0216fM680b.f650o = i2;
                c0216fM680b.f651p = i3;
                c0216fM680b.f652q = i4;
                c0216fM680b.f653r = i5;
                RemoteCallbackList<IShareYUVCallback> remoteCallbackList = c0216fM680b.f646k;
                if (remoteCallbackList != null) {
                    int iBeginBroadcast = remoteCallbackList.beginBroadcast();
                    int i8 = 0;
                    while (i8 < iBeginBroadcast) {
                        try {
                            InterfaceC0105d interfaceC0105d2 = c0216fM680b.f636a;
                            i6 = i8;
                            i7 = iBeginBroadcast;
                            try {
                                ((IShareYUVCallback) remoteCallbackList.getBroadcastItem(i8)).onShareYUVOpened((!(interfaceC0105d2 instanceof HandlerC0106e) || (parcelFileDescriptorM555D = ((HandlerC0106e) interfaceC0105d2).m555D()) == null) ? parcelFileDescriptor : parcelFileDescriptorM555D, i, i2, i3, i4, i5);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        } catch (RuntimeException e2) {
                            i6 = i8;
                            i7 = iBeginBroadcast;
                        }
                        i8 = i6 + 1;
                        iBeginBroadcast = i7;
                    }
                    remoteCallbackList.finishBroadcast();
                }
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: c */
        public void mo180c(InterfaceC0105d interfaceC0105d) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i)).onException();
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: d */
        public void mo185d(InterfaceC0105d interfaceC0105d) {
            RemoteCallbackList<IShareYUVCallback> remoteCallbackList;
            C0216f c0216fM680b = DvrService.this.m680b(interfaceC0105d.mo251r());
            if (c0216fM680b == null || (remoteCallbackList = c0216fM680b.f646k) == null) {
                return;
            }
            int iBeginBroadcast = remoteCallbackList.beginBroadcast();
            if (iBeginBroadcast > 0) {
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IShareYUVCallback) remoteCallbackList.getBroadcastItem(i)).onShareYUVUpdated();
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
            } else {
                c0216fM680b.f636a.mo75n();
            }
            remoteCallbackList.finishBroadcast();
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: e2 */
        public void mo188e(InterfaceC0105d interfaceC0105d) {
            int iMo251r = interfaceC0105d.mo251r();
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, iMo251r);
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i)).mo87a(iMo251r);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: f */
        public void mo192f(InterfaceC0105d interfaceC0105d, String str) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i)).onCaptureVideoCompletion(str);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: g */
        public void mo194g(InterfaceC0105d interfaceC0105d, String str) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i)).onCaptureMjpegCompletion(str);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: h */
        public void mo196h(InterfaceC0105d interfaceC0105d, String str) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i)).onDownloadFilePrepared(str);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: i */
        public void mo197i(InterfaceC0105d interfaceC0105d) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i)).onPlaybackStarted();
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: j */
        public void mo199j(InterfaceC0105d interfaceC0105d) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i)).onFormatTFPrepared();
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: k */
        public void mo201k(InterfaceC0105d interfaceC0105d) {
            C0216f c0216fM680b = DvrService.this.m680b(interfaceC0105d.mo251r());
            if (c0216fM680b != null) {
                c0216fM680b.m689b();
                RemoteCallbackList<IShareYUVCallback> remoteCallbackList = c0216fM680b.f646k;
                if (remoteCallbackList != null) {
                    int iBeginBroadcast = remoteCallbackList.beginBroadcast();
                    for (int i = 0; i < iBeginBroadcast; i++) {
                        try {
                            ((IShareYUVCallback) remoteCallbackList.getBroadcastItem(i)).onShareYUVClosed();
                        } catch (RemoteException e2) {
                            e2.printStackTrace();
                        }
                    }
                    remoteCallbackList.finishBroadcast();
                }
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: l */
        public void mo203l(InterfaceC0105d interfaceC0105d) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i)).onUpgradeExecute();
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: m */
        public void mo204m(InterfaceC0105d interfaceC0105d) {
            C0216f c0216fM680b = DvrService.this.m680b(interfaceC0105d.mo251r());
            if (c0216fM680b != null) {
                c0216fM680b.m686a();
                RemoteCallbackList<IShareSrcCallback> remoteCallbackList = c0216fM680b.f638c;
                if (remoteCallbackList != null) {
                    int iBeginBroadcast = remoteCallbackList.beginBroadcast();
                    for (int i = 0; i < iBeginBroadcast; i++) {
                        try {
                            ((IShareSrcCallback) remoteCallbackList.getBroadcastItem(i)).onShareSrcClosed();
                        } catch (RemoteException e2) {
                            e2.printStackTrace();
                        }
                    }
                    remoteCallbackList.finishBroadcast();
                }
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: n */
        public void mo205n(InterfaceC0105d interfaceC0105d) {
            RemoteCallbackList<IShareSrcCallback> remoteCallbackList;
            C0216f c0216fM680b = DvrService.this.m680b(interfaceC0105d.mo251r());
            if (c0216fM680b == null || (remoteCallbackList = c0216fM680b.f638c) == null) {
                return;
            }
            int iBeginBroadcast = remoteCallbackList.beginBroadcast();
            if (iBeginBroadcast > 0) {
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IShareSrcCallback) remoteCallbackList.getBroadcastItem(i)).onShareSrcUpdated();
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
            } else {
                c0216fM680b.f636a.mo67i();
            }
            remoteCallbackList.finishBroadcast();
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: o */
        public void mo206o(InterfaceC0105d interfaceC0105d) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i)).onPlaybackPaused();
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: c */
        public void mo183c(InterfaceC0105d interfaceC0105d, String str) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i)).onFirmwareEdition(str);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: e2 */
        public void mo190e(InterfaceC0105d interfaceC0105d, String str) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i)).onDownloadFileError(str);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: f */
        public void mo191f(InterfaceC0105d interfaceC0105d) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i)).onPlaybackStopped();
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: g */
        public void mo193g(InterfaceC0105d interfaceC0105d) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i)).onFormatTFCompletion();
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: h */
        public void mo195h(InterfaceC0105d interfaceC0105d) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i)).onUpgradeReady();
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: i */
        public void mo198i(InterfaceC0105d interfaceC0105d, String str) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i)).onDownloadThumbnailError(str);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: j */
        public void mo200j(InterfaceC0105d interfaceC0105d, String str) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i)).onDownloadThumbnailPrepared(str);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: k */
        public void mo202k(InterfaceC0105d interfaceC0105d, String str) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i)).onDownloadFileCompletion(str);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: a */
        public void mo163a(InterfaceC0105d interfaceC0105d, int i, int i2) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i3 = 0; i3 < iBeginBroadcast; i3++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i3)).onSized(i, i2);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: d */
        public void mo186d(InterfaceC0105d interfaceC0105d, int i, int i2) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i3 = 0; i3 < iBeginBroadcast; i3++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i3)).onPlaybackPlaying(i, i2);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: c */
        public void mo181c(InterfaceC0105d interfaceC0105d, int i) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i2)).onLoadPlaybackExit(i);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: e2 */
        public void mo189e(InterfaceC0105d interfaceC0105d, int i, int i2) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i3 = 0; i3 < iBeginBroadcast; i3++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i3)).onUpgradeUpload(i, i2);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: a */
        public void mo169a(InterfaceC0105d interfaceC0105d, ParcelFileDescriptor parcelFileDescriptor, int i, int i2, int i3, int i4, int i5) {
            int i6;
            int i7;
            ParcelFileDescriptor parcelFileDescriptorM554C;
            C0216f c0216fM680b = DvrService.this.m680b(interfaceC0105d.mo251r());
            if (c0216fM680b != null) {
                c0216fM680b.f640e = true;
                c0216fM680b.f641f = i;
                c0216fM680b.f642g = i2;
                c0216fM680b.f643h = i3;
                c0216fM680b.f644i = i4;
                c0216fM680b.f645j = i5;
                RemoteCallbackList<IShareSrcCallback> remoteCallbackList = c0216fM680b.f638c;
                if (remoteCallbackList != null) {
                    int iBeginBroadcast = remoteCallbackList.beginBroadcast();
                    int i8 = 0;
                    while (i8 < iBeginBroadcast) {
                        try {
                            InterfaceC0105d interfaceC0105d2 = c0216fM680b.f636a;
                            i6 = i8;
                            i7 = iBeginBroadcast;
                            try {
                                ((IShareSrcCallback) remoteCallbackList.getBroadcastItem(i8)).onShareSrcOpened((!(interfaceC0105d2 instanceof HandlerC0106e) || (parcelFileDescriptorM554C = ((HandlerC0106e) interfaceC0105d2).m554C()) == null) ? parcelFileDescriptor : parcelFileDescriptorM554C, i, i2, i3, i4, i5);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        } catch (RuntimeException e2) {
                            i6 = i8;
                            i7 = iBeginBroadcast;
                        }
                        i8 = i6 + 1;
                        iBeginBroadcast = i7;
                    }
                    remoteCallbackList.finishBroadcast();
                }
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: d */
        public void mo187d(InterfaceC0105d interfaceC0105d, String str) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i)).onDownloadThumbnailCompletion(str);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: b */
        public void mo174b(InterfaceC0105d interfaceC0105d) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i)).onInitialized();
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: c */
        public void mo182c(InterfaceC0105d interfaceC0105d, int i, int i2) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i3 = 0; i3 < iBeginBroadcast; i3++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i3)).onDownloadFileProgress(i, i2);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: b */
        public void mo178b(InterfaceC0105d interfaceC0105d, String str) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i)).onFirmwareVersion(str);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: b */
        public void mo176b(InterfaceC0105d interfaceC0105d, int i, int i2) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i3 = 0; i3 < iBeginBroadcast; i3++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i3)).onDvrRecording(i, i2);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: a */
        public void mo172a(InterfaceC0105d interfaceC0105d, String str) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i)).onBroken(str);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: b */
        public void mo175b(InterfaceC0105d interfaceC0105d, int i) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i2)).onLoadPlaybackPrepared(i);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: a */
        public void mo170a(InterfaceC0105d interfaceC0105d, DvrSettings dvrSettings) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i)).mo90a(dvrSettings);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: a */
        public void mo171a(InterfaceC0105d interfaceC0105d, DvrStatus dvrStatus) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i)).mo91a(dvrStatus);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
            DvrService.this.f623f.removeMessages(1);
            DvrService.this.f623f.sendEmptyMessageDelayed(1, 1000L);
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: a */
        public void mo162a(InterfaceC0105d interfaceC0105d, int i) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i2)).onLoadPlaybackError(i);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: a */
        public void mo166a(InterfaceC0105d interfaceC0105d, int i, List<MediaItem> list) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i2)).mo89a(i, list);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: a */
        public void mo164a(InterfaceC0105d interfaceC0105d, int i, long j, ReviewItem reviewItem) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i2)).mo88a(i, j, reviewItem);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: a */
        public void mo165a(InterfaceC0105d interfaceC0105d, int i, String str) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i2)).onUpgradeError(i, str);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: a */
        public void mo161a(InterfaceC0105d interfaceC0105d, float f, float f2, float f3) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i)).onGSensorStatus(f, f2, f3);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: a */
        public void mo167a(InterfaceC0105d interfaceC0105d, EnumC0104c enumC0104c) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i)).onCmdAny(EnumC0104c.getCmd(enumC0104c), 0, null);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }

        @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
        /* JADX INFO: renamed from: a */
        public void mo168a(InterfaceC0105d interfaceC0105d, EnumC0104c enumC0104c, byte[] bArr) {
            RemoteCallbackList remoteCallbackListM673d = DvrService.m673d(DvrService.this, interfaceC0105d.mo251r());
            if (remoteCallbackListM673d != null) {
                int iBeginBroadcast = remoteCallbackListM673d.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IDvrServiceCallback) remoteCallbackListM673d.getBroadcastItem(i)).onCmdAny(EnumC0104c.getCmd(enumC0104c), 1, bArr);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                remoteCallbackListM673d.finishBroadcast();
            }
        }
    }

    /* JADX INFO: renamed from: com.ankai.dvr.service.DvrService$f */
    public static final class C0216f {

        /* JADX INFO: renamed from: a */
        public InterfaceC0105d f636a;

        /* JADX INFO: renamed from: e2 */
        public boolean f640e;

        /* JADX INFO: renamed from: f */
        public int f641f;

        /* JADX INFO: renamed from: g */
        public int f642g;

        /* JADX INFO: renamed from: h */
        public int f643h;

        /* JADX INFO: renamed from: i */
        public int f644i;

        /* JADX INFO: renamed from: j */
        public int f645j;

        /* JADX INFO: renamed from: m */
        public boolean f648m;

        /* JADX INFO: renamed from: n */
        public int f649n;

        /* JADX INFO: renamed from: o */
        public int f650o;

        /* JADX INFO: renamed from: p */
        public int f651p;

        /* JADX INFO: renamed from: q */
        public int f652q;

        /* JADX INFO: renamed from: r */
        public int f653r;

        /* JADX INFO: renamed from: b */
        public RemoteCallbackList<IDvrServiceCallback> f637b = new RemoteCallbackList<>();

        /* JADX INFO: renamed from: c */
        public RemoteCallbackList<IShareSrcCallback> f638c = new RemoteCallbackList<>();

        /* JADX INFO: renamed from: d */
        public HashSet<Integer> f639d = new HashSet<>();

        /* JADX INFO: renamed from: k */
        public RemoteCallbackList<IShareYUVCallback> f646k = new RemoteCallbackList<>();

        /* JADX INFO: renamed from: l */
        public HashSet<Integer> f647l = new HashSet<>();

        /* JADX INFO: renamed from: s */
        public HashSet<String> f654s = new HashSet<>();

        public /* synthetic */ C0216f(InterfaceC0105d interfaceC0105d, C0211a c0211a) {
            this.f636a = interfaceC0105d;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m685a(C0216f c0216f) {
            InterfaceC0105d interfaceC0105d = c0216f.f636a;
            if (interfaceC0105d != null) {
                interfaceC0105d.mo250d();
                c0216f.f636a = null;
            }
            c0216f.f637b.kill();
            c0216f.f638c.kill();
            c0216f.f646k.kill();
            c0216f.m686a();
            c0216f.m689b();
            c0216f.f654s.clear();
        }

        /* JADX INFO: renamed from: b */
        public final void m690b(IShareSrcCallback iShareSrcCallback) {
            int iHashCode = iShareSrcCallback.asBinder().hashCode();
            if (this.f639d.contains(Integer.valueOf(iHashCode))) {
                this.f639d.remove(Integer.valueOf(iHashCode));
                if (this.f640e) {
                    try {
                        iShareSrcCallback.onShareSrcClosed();
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
                this.f638c.unregister(iShareSrcCallback);
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m691b(IShareYUVCallback iShareYUVCallback) {
            int iHashCode = iShareYUVCallback.asBinder().hashCode();
            if (this.f647l.contains(Integer.valueOf(iHashCode))) {
                this.f647l.remove(Integer.valueOf(iHashCode));
                if (this.f648m) {
                    try {
                        iShareYUVCallback.onShareYUVClosed();
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
                this.f646k.unregister(iShareYUVCallback);
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m687a(IShareSrcCallback iShareSrcCallback) {
            ParcelFileDescriptor parcelFileDescriptorM554C;
            int iHashCode = iShareSrcCallback.asBinder().hashCode();
            if (this.f639d.contains(Integer.valueOf(iHashCode))) {
                return;
            }
            this.f639d.add(Integer.valueOf(iHashCode));
            this.f638c.register(iShareSrcCallback);
            if (this.f640e) {
                InterfaceC0105d interfaceC0105d = this.f636a;
                if (!(interfaceC0105d instanceof HandlerC0106e) || (parcelFileDescriptorM554C = ((HandlerC0106e) interfaceC0105d).m554C()) == null) {
                    return;
                }
                try {
                    iShareSrcCallback.onShareSrcOpened(parcelFileDescriptorM554C, this.f641f, this.f642g, this.f643h, this.f644i, this.f645j);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m689b() {
            this.f647l.clear();
            this.f648m = false;
            this.f649n = 0;
            this.f650o = 0;
            this.f651p = 0;
            this.f652q = 0;
            this.f653r = 0;
        }

        /* JADX INFO: renamed from: a */
        public final void m688a(IShareYUVCallback iShareYUVCallback) {
            ParcelFileDescriptor parcelFileDescriptorM555D;
            int iHashCode = iShareYUVCallback.asBinder().hashCode();
            if (this.f647l.contains(Integer.valueOf(iHashCode))) {
                return;
            }
            this.f647l.add(Integer.valueOf(iHashCode));
            this.f646k.register(iShareYUVCallback);
            if (this.f648m) {
                InterfaceC0105d interfaceC0105d = this.f636a;
                if (!(interfaceC0105d instanceof HandlerC0106e) || (parcelFileDescriptorM555D = ((HandlerC0106e) interfaceC0105d).m555D()) == null) {
                    return;
                }
                try {
                    iShareYUVCallback.onShareYUVOpened(parcelFileDescriptorM555D, this.f649n, this.f650o, this.f651p, this.f652q, this.f653r);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m686a() {
            this.f639d.clear();
            this.f640e = false;
            this.f641f = 0;
            this.f642g = 0;
            this.f643h = 0;
            this.f644i = 0;
            this.f645j = 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m681b() {
        synchronized (f617n) {
            int size = f618o.size();
            for (int i = 0; i < size; i++) {
                C0216f.m685a(f618o.valueAt(i));
            }
            f618o.clear();
            if (this.f628k != null) {
                this.f628k.mo250d();
                this.f628k = null;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m682c() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - this.f626i) <= 2000 && Math.abs(jCurrentTimeMillis - this.f627j) <= 300000) {
            this.f626i = jCurrentTimeMillis;
            this.f623f.sendEmptyMessageDelayed(2, 1000L);
            return;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(jCurrentTimeMillis));
        int i = calendar.get(1);
        int i2 = calendar.get(2) + 1;
        int i3 = calendar.get(5);
        int i4 = calendar.get(11);
        int i5 = calendar.get(12);
        int i6 = calendar.get(13);
        int i7 = calendar.get(14);
        if (i7 >= 850 && i7 <= 900) {
            synchronized (f617n) {
                int size = f618o.size();
                if (size > 0) {
                    int i8 = 0;
                    while (i8 < size) {
                        f618o.valueAt(i8).f636a.mo35a(i, i2, i3, i4, i5, i6 + 1);
                        i8++;
                        size = size;
                    }
                    Log.d("MyDvr", String.format("%04d-%02d-%02d %02d:%02d:%02d (%03d)", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7)));
                }
            }
            this.f627j = jCurrentTimeMillis;
            this.f626i = jCurrentTimeMillis;
            this.f623f.sendEmptyMessageDelayed(2, 1000L);
            return;
        }
        this.f623f.sendEmptyMessageDelayed(2, 20L);
    }

    /* JADX INFO: renamed from: a */
    public final String m676a(int i) {
        for (String str : C0102a.m241a(this)) {
            if (i == 0 || i == str.hashCode()) {
                return str;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m679a() {
        int size;
        synchronized (f617n) {
            size = f618o.size();
        }
        return size == 0;
    }

    /* JADX INFO: renamed from: com.ankai.dvr.service.DvrService$d */
    public class BinderC0214d extends IDvrService.Stub {
        public BinderC0214d() {
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: a */
        public Bundle mo334a(Bundle bundle) {
            String string;
            if (bundle == null || (string = bundle.getString("name")) == null) {
                return null;
            }
            Context context = DvrService.this.f616a;
            int callingPid = Binder.getCallingPid();
            Binder.getCallingUid();
            Bundle bundleM117a = C0014c.m117a(context, string, callingPid);
            if (bundleM117a != null) {
                return bundleM117a;
            }
            if ("get_sync_time_by_proxy".equals(string)) {
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("get_sync_time_by_proxy", DvrService.this.f624g);
                return bundle2;
            }
            if ("set_sync_time_by_proxy".equals(string)) {
                DvrService.this.f623f.removeMessages(1);
                DvrService.this.f624g = bundle.getBoolean("value", false);
                DvrService.this.f623f.sendEmptyMessageDelayed(1, 1000L);
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("set_sync_time_by_proxy", true);
                return bundle3;
            }
            if ("get_sync_gps_by_proxy".equals(string)) {
                Bundle bundle4 = new Bundle();
                bundle4.putBoolean("get_sync_gps_by_proxy", DvrService.this.f625h);
                return bundle4;
            }
            if (!"set_sync_gps_by_proxy".equals(string)) {
                return bundleM117a;
            }
            DvrService.this.f623f.removeMessages(1);
            DvrService.this.f625h = bundle.getBoolean("value", false);
            DvrService.this.f623f.sendEmptyMessageDelayed(1, 1000L);
            Bundle bundle5 = new Bundle();
            bundle5.putBoolean("set_sync_gps_by_proxy", true);
            return bundle5;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: a */
        public void mo336a(int i, int i2, int i3) {
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: b */
        public void mo347b(int i, int i2, int i3) {
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: b */
        public void mo348b(int i, IDvrServiceCallback iDvrServiceCallback) {
            C0216f c0216fM680b = DvrService.this.m680b(i);
            if (c0216fM680b != null) {
                String str = Binder.getCallingPid() + "_";
                for (String str2 : c0216fM680b.f654s) {
                    if (str2.startsWith(str)) {
                        c0216fM680b.f654s.remove(str2);
                        c0216fM680b.f636a.mo55c(str2.hashCode());
                    }
                }
                try {
                    iDvrServiceCallback.mo93c(i);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                c0216fM680b.f637b.unregister(iDvrServiceCallback);
            }
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: d */
        public int mo351d(int i) {
            InterfaceC0105d interfaceC0105dM672c = DvrService.m672c(DvrService.this, i);
            if (interfaceC0105dM672c != null) {
                return interfaceC0105dM672c.mo251r();
            }
            return 0;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: e2 */
        public int mo352e(int i) {
            InterfaceC0105d interfaceC0105dM672c = DvrService.m672c(DvrService.this, i);
            if (interfaceC0105dM672c != null) {
                return interfaceC0105dM672c.mo86z();
            }
            return 0;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: f */
        public int mo353f(int i) {
            InterfaceC0105d interfaceC0105dM672c = DvrService.m672c(DvrService.this, i);
            if (interfaceC0105dM672c != null) {
                return interfaceC0105dM672c.mo83w();
            }
            return 0;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: g */
        public DvrSettings mo354g(int i) {
            InterfaceC0105d interfaceC0105dM672c = DvrService.m672c(DvrService.this, i);
            if (interfaceC0105dM672c != null) {
                return interfaceC0105dM672c.mo76o();
            }
            return null;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: h */
        public boolean mo355h(int i) {
            C0216f c0216fM680b = DvrService.this.m680b(i);
            if (c0216fM680b == null) {
                return false;
            }
            String str = Binder.getCallingPid() + "_";
            for (String str2 : c0216fM680b.f654s) {
                if (str2.startsWith(str)) {
                    c0216fM680b.f654s.remove(str2);
                    c0216fM680b.f636a.mo55c(str2.hashCode());
                }
            }
            return true;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: i */
        public int mo356i(int i) {
            C0216f c0216fM680b = DvrService.this.m680b(i);
            int i2 = 0;
            if (c0216fM680b != null) {
                String str = Binder.getCallingPid() + "_";
                Iterator<String> it = c0216fM680b.f654s.iterator();
                while (it.hasNext()) {
                    if (it.next().startsWith(str)) {
                        i2++;
                    }
                }
            }
            return i2;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: j */
        public void mo357j(int i) {
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: k */
        public DvrConfig mo358k(int i) {
            InterfaceC0105d interfaceC0105dM672c = DvrService.m672c(DvrService.this, i);
            if (interfaceC0105dM672c != null) {
                return interfaceC0105dM672c.mo80t();
            }
            return null;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: l */
        public DvrStatus mo359l(int i) {
            InterfaceC0105d interfaceC0105dM672c = DvrService.m672c(DvrService.this, i);
            if (interfaceC0105dM672c != null) {
                return interfaceC0105dM672c.mo85y();
            }
            return null;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: n */
        public String mo360n(int i) {
            InterfaceC0105d interfaceC0105dM672c = DvrService.m672c(DvrService.this, i);
            if (interfaceC0105dM672c != null) {
                return interfaceC0105dM672c.mo61f();
            }
            return null;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: o */
        public String mo361o(int i) {
            InterfaceC0105d interfaceC0105dM672c = DvrService.m672c(DvrService.this, i);
            if (interfaceC0105dM672c != null) {
                return interfaceC0105dM672c.mo79s();
            }
            return null;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: p */
        public void mo362p(int i) {
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: q */
        public String mo363q(int i) {
            InterfaceC0105d interfaceC0105dM672c = DvrService.m672c(DvrService.this, i);
            if (interfaceC0105dM672c != null) {
                return interfaceC0105dM672c.mo78q();
            }
            return null;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: b */
        public boolean mo349b(int i) {
            InterfaceC0105d interfaceC0105dM672c = DvrService.m672c(DvrService.this, i);
            if (interfaceC0105dM672c != null) {
                return interfaceC0105dM672c.mo249c();
            }
            return false;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: b */
        public boolean mo350b(int i, String str) {
            InterfaceC0105d interfaceC0105dM672c = DvrService.m672c(DvrService.this, i);
            if (interfaceC0105dM672c != null) {
                return interfaceC0105dM672c.mo52b(str);
            }
            return false;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: a */
        public int mo333a(int i, IDvrServiceCallback iDvrServiceCallback) {
            C0216f c0216fM675a;
            String strM676a = DvrService.this.m676a(i);
            if (strM676a == null || (c0216fM675a = DvrService.this.m675a(strM676a)) == null) {
                return 0;
            }
            int iHashCode = strM676a.hashCode();
            if (c0216fM675a.f636a.mo249c()) {
                try {
                    iDvrServiceCallback.mo87a(iHashCode);
                    DvrSettings dvrSettingsMo76o = c0216fM675a.f636a.mo76o();
                    if (dvrSettingsMo76o.m614o()) {
                        iDvrServiceCallback.mo90a(dvrSettingsMo76o);
                    }
                    DvrStatus dvrStatusMo85y = c0216fM675a.f636a.mo85y();
                    if (dvrStatusMo85y.m635i()) {
                        iDvrServiceCallback.mo91a(dvrStatusMo85y);
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
            c0216fM675a.f637b.register(iDvrServiceCallback);
            return iHashCode;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: a */
        public String mo335a(int i, String str) {
            InterfaceC0105d interfaceC0105dM672c = DvrService.m672c(DvrService.this, i);
            if (interfaceC0105dM672c != null) {
                return interfaceC0105dM672c.mo53c(str);
            }
            return null;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: a */
        public boolean mo345a(int i, int i2, Surface surface) {
            C0216f c0216fM680b = DvrService.this.m680b(i);
            if (c0216fM680b == null) {
                return false;
            }
            String str = Binder.getCallingPid() + "_" + i2;
            c0216fM680b.f654s.add(str);
            c0216fM680b.f636a.mo42a(str.hashCode(), surface);
            return true;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: a */
        public boolean mo344a(int i, int i2) {
            C0216f c0216fM680b = DvrService.this.m680b(i);
            if (c0216fM680b == null) {
                return false;
            }
            String str = Binder.getCallingPid() + "_" + i2;
            c0216fM680b.f654s.remove(str);
            c0216fM680b.f636a.mo55c(str.hashCode());
            return true;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: a */
        public boolean mo346a(int i, String str, int i2) {
            InterfaceC0105d interfaceC0105dM672c = DvrService.m672c(DvrService.this, i);
            if (interfaceC0105dM672c != null) {
                return interfaceC0105dM672c.mo45a(str, i2);
            }
            return false;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: a */
        public void mo340a(int i, int i2, int i3, byte[] bArr) {
            InterfaceC0105d interfaceC0105dM672c = DvrService.m672c(DvrService.this, i);
            if (interfaceC0105dM672c != null) {
                interfaceC0105dM672c.mo37a(i2, i3, bArr);
            }
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: a */
        public void mo337a(int i, int i2, int i3, int i4, int i5, byte[] bArr, int i6) {
            InterfaceC0105d interfaceC0105dM672c = DvrService.m672c(DvrService.this, i);
            if (interfaceC0105dM672c != null) {
                interfaceC0105dM672c.mo36a(i2, i3, i4, i5, bArr, i6);
            }
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: a */
        public void mo341a(int i, Bundle bundle) {
            InterfaceC0105d interfaceC0105dM672c = DvrService.m672c(DvrService.this, i);
            if (interfaceC0105dM672c == null || bundle == null) {
                return;
            }
            String string = bundle.getString("name");
            if ("upgrade".equals(string)) {
                interfaceC0105dM672c.mo58d(bundle.getString("binFilename"));
                return;
            }
            if ("sync_time".equals(string)) {
                interfaceC0105dM672c.mo35a(bundle.getInt("year"), bundle.getInt("mon"), bundle.getInt("day"), bundle.getInt("hour"), bundle.getInt("min"), bundle.getInt("sec"));
            } else if ("sync_gps".equals(string)) {
                interfaceC0105dM672c.mo32a(bundle.getDouble("longitude"), bundle.getDouble("latitude"), bundle.getFloat("speed"));
            } else if ("review_history".equals(string)) {
                interfaceC0105dM672c.mo38a(bundle.getInt("position"), bundle.getLongArray("times"), bundle.getString("path"));
            }
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: a */
        public void mo338a(int i, int i2, int i3, IShareSrcCallback iShareSrcCallback) {
            C0216f c0216fM680b = DvrService.this.m680b(i);
            if (c0216fM680b != null) {
                synchronized (DvrService.f617n) {
                    if (c0216fM680b.f636a.mo249c()) {
                        c0216fM680b.m687a(iShareSrcCallback);
                        c0216fM680b.f636a.mo47b(i2, i3);
                    }
                }
            }
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: a */
        public void mo342a(int i, IShareSrcCallback iShareSrcCallback) {
            C0216f c0216fM680b = DvrService.this.m680b(i);
            if (c0216fM680b != null) {
                synchronized (DvrService.f617n) {
                    if (c0216fM680b.f636a.mo249c()) {
                        c0216fM680b.m690b(iShareSrcCallback);
                    }
                }
            }
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: a */
        public void mo339a(int i, int i2, int i3, IShareYUVCallback iShareYUVCallback) {
            C0216f c0216fM680b = DvrService.this.m680b(i);
            if (c0216fM680b != null) {
                synchronized (DvrService.f617n) {
                    if (c0216fM680b.f636a.mo249c()) {
                        c0216fM680b.m688a(iShareYUVCallback);
                        c0216fM680b.f636a.mo34a(i2, i3);
                    }
                }
            }
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: a */
        public void mo343a(int i, IShareYUVCallback iShareYUVCallback) {
            C0216f c0216fM680b = DvrService.this.m680b(i);
            if (c0216fM680b != null) {
                synchronized (DvrService.f617n) {
                    if (c0216fM680b.f636a.mo249c()) {
                        c0216fM680b.m691b(iShareYUVCallback);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final C0216f m675a(String str) {
        C0216f c0216f;
        synchronized (f617n) {
            int iHashCode = str.hashCode();
            c0216f = f618o.get(iHashCode);
            if (c0216f == null) {
                if (this.f628k == null) {
                    this.f628k = HandlerC0106e.m252a(this.f630m);
                }
                if (this.f628k.mo248a(C0102a.m240a(str))) {
                    c0216f = new C0216f(this.f628k, null);
                    f618o.append(iHashCode, c0216f);
                    this.f628k = null;
                }
            }
        }
        return c0216f;
    }

    /* JADX INFO: renamed from: a */
    public final void m678a(int i, int i2, int i3, int i4, int i5, int i6) {
        synchronized (f617n) {
            int size = f618o.size();
            for (int i7 = 0; i7 < size; i7++) {
                InterfaceC0105d interfaceC0105d = f618o.valueAt(i7).f636a;
                if (interfaceC0105d.mo85y().m635i()) {
                    interfaceC0105d.mo35a(i, i2, i3, i4, i5, i6);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m677a(double d, double d2, float f) {
        synchronized (f617n) {
            int size = f618o.size();
            for (int i = 0; i < size; i++) {
                InterfaceC0105d interfaceC0105d = f618o.valueAt(i).f636a;
                DvrStatus dvrStatusMo85y = interfaceC0105d.mo85y();
                if (dvrStatusMo85y.m635i() && dvrStatusMo85y.m625d()) {
                    interfaceC0105d.mo32a(d, d2, f);
                }
            }
        }
    }
}
