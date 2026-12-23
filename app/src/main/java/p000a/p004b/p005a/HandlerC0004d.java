package p000a.p004b.p005a;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.ankai.binddvr.IDvrService;
import com.ankai.binddvr.IDvrServiceCallback;
import com.ankai.binddvr.IShareSrcCallback;
import com.ankai.binddvr.IShareYUVCallback;
import com.ankai.coredvr.DvrConfig;
import com.ankai.coredvr.DvrSettings;
import com.ankai.coredvr.DvrStatus;
import com.ankai.coredvr.MediaItem;
import com.ankai.coredvr.ReviewItem;
import java.util.List;
import java.util.regex.Pattern;
import p000a.p004b.p017d.C0107f;
import p000a.p004b.p017d.EnumC0104c;
import p000a.p004b.p017d.InterfaceC0105d;
import p000a.p004b.p017d.p018g.InterfaceC0108a;
import p000a.p004b.p017d.p018g.InterfaceC0109a0;
import p000a.p004b.p017d.p018g.InterfaceC0110b;
import p000a.p004b.p017d.p018g.InterfaceC0111b0;
import p000a.p004b.p017d.p018g.InterfaceC0112c;
import p000a.p004b.p017d.p018g.InterfaceC0113c0;
import p000a.p004b.p017d.p018g.InterfaceC0114d;
import p000a.p004b.p017d.p018g.InterfaceC0115d0;
import p000a.p004b.p017d.p018g.InterfaceC0116e;
import p000a.p004b.p017d.p018g.InterfaceC0117e0;
import p000a.p004b.p017d.p018g.InterfaceC0118f;
import p000a.p004b.p017d.p018g.InterfaceC0119f0;
import p000a.p004b.p017d.p018g.InterfaceC0120g;
import p000a.p004b.p017d.p018g.InterfaceC0121g0;
import p000a.p004b.p017d.p018g.InterfaceC0122h;
import p000a.p004b.p017d.p018g.InterfaceC0123h0;
import p000a.p004b.p017d.p018g.InterfaceC0124i;
import p000a.p004b.p017d.p018g.InterfaceC0125i0;
import p000a.p004b.p017d.p018g.InterfaceC0126j;
import p000a.p004b.p017d.p018g.InterfaceC0127j0;
import p000a.p004b.p017d.p018g.InterfaceC0128k;
import p000a.p004b.p017d.p018g.InterfaceC0129k0;
import p000a.p004b.p017d.p018g.InterfaceC0130l;
import p000a.p004b.p017d.p018g.InterfaceC0132m;
import p000a.p004b.p017d.p018g.InterfaceC0134n;
import p000a.p004b.p017d.p018g.InterfaceC0135o;
import p000a.p004b.p017d.p018g.InterfaceC0136p;
import p000a.p004b.p017d.p018g.InterfaceC0137q;
import p000a.p004b.p017d.p018g.InterfaceC0138r;
import p000a.p004b.p017d.p018g.InterfaceC0139s;
import p000a.p004b.p017d.p018g.InterfaceC0140t;
import p000a.p004b.p017d.p018g.InterfaceC0141u;
import p000a.p004b.p017d.p018g.InterfaceC0142v;
import p000a.p004b.p017d.p018g.InterfaceC0143w;
import p000a.p004b.p017d.p018g.InterfaceC0144x;
import p000a.p004b.p017d.p018g.InterfaceC0145y;
import p000a.p004b.p017d.p018g.InterfaceC0146z;

/* JADX INFO: renamed from: a.b.a.d */
/* JADX INFO: compiled from: ProxyDvr.java */
/* JADX INFO: loaded from: classes.dex */
public class HandlerC0004d extends AbstractHandlerC0001a implements InterfaceC0105d {

    /* JADX INFO: renamed from: A */
    public InterfaceC0143w f17A;

    /* JADX INFO: renamed from: B */
    public InterfaceC0139s f18B;

    /* JADX INFO: renamed from: C */
    public InterfaceC0138r f19C;

    /* JADX INFO: renamed from: D */
    public InterfaceC0135o f20D;

    /* JADX INFO: renamed from: E */
    public InterfaceC0136p f21E;

    /* JADX INFO: renamed from: F */
    public InterfaceC0134n f22F;

    /* JADX INFO: renamed from: G */
    public InterfaceC0141u f23G;

    /* JADX INFO: renamed from: H */
    public InterfaceC0140t f24H;

    /* JADX INFO: renamed from: I */
    public InterfaceC0109a0 f25I;

    /* JADX INFO: renamed from: J */
    public InterfaceC0145y f26J;

    /* JADX INFO: renamed from: K */
    public InterfaceC0144x f27K;

    /* JADX INFO: renamed from: L */
    public InterfaceC0146z f28L;

    /* JADX INFO: renamed from: M */
    public InterfaceC0113c0 f29M;

    /* JADX INFO: renamed from: N */
    public InterfaceC0115d0 f30N;

    /* JADX INFO: renamed from: O */
    public InterfaceC0111b0 f31O;

    /* JADX INFO: renamed from: P */
    public InterfaceC0117e0 f32P;

    /* JADX INFO: renamed from: Q */
    public InterfaceC0124i f33Q;

    /* JADX INFO: renamed from: R */
    public InterfaceC0122h f34R;

    /* JADX INFO: renamed from: S */
    public InterfaceC0120g f35S;

    /* JADX INFO: renamed from: T */
    public InterfaceC0126j f36T;

    /* JADX INFO: renamed from: U */
    public InterfaceC0132m f37U;

    /* JADX INFO: renamed from: V */
    public InterfaceC0130l f38V;

    /* JADX INFO: renamed from: W */
    public InterfaceC0128k f39W;

    /* JADX INFO: renamed from: X */
    public InterfaceC0119f0 f40X;

    /* JADX INFO: renamed from: Y */
    public InterfaceC0123h0 f41Y;

    /* JADX INFO: renamed from: Z */
    public InterfaceC0127j0 f42Z;

    /* JADX INFO: renamed from: a0 */
    public InterfaceC0129k0 f43a0;

    /* JADX INFO: renamed from: b0 */
    public InterfaceC0125i0 f44b0;

    /* JADX INFO: renamed from: c0 */
    public InterfaceC0142v f45c0;

    /* JADX INFO: renamed from: k */
    public IDvrServiceCallback.Stub f46k;

    /* JADX INFO: renamed from: l */
    public IShareSrcCallback.Stub f47l;

    /* JADX INFO: renamed from: m */
    public IShareYUVCallback.Stub f48m;

    /* JADX INFO: renamed from: n */
    public IDvrService f49n;

    /* JADX INFO: renamed from: o */
    public int f50o;

    /* JADX INFO: renamed from: p */
    public int f51p;

    /* JADX INFO: renamed from: q */
    public C0107f f52q;

    /* JADX INFO: renamed from: r */
    public C0107f f53r;

    /* JADX INFO: renamed from: s */
    public InterfaceC0108a f54s;

    /* JADX INFO: renamed from: t */
    public InterfaceC0116e f55t;

    /* JADX INFO: renamed from: u */
    public InterfaceC0118f f56u;

    /* JADX INFO: renamed from: v */
    public InterfaceC0121g0 f57v;

    /* JADX INFO: renamed from: w */
    public InterfaceC0112c f58w;

    /* JADX INFO: renamed from: x */
    public InterfaceC0114d f59x;

    /* JADX INFO: renamed from: y */
    public InterfaceC0110b f60y;

    /* JADX INFO: renamed from: z */
    public InterfaceC0137q f61z;

    /* JADX INFO: renamed from: a.b.a.d$a */
    /* JADX INFO: compiled from: ProxyDvr.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f62a = new int[EnumC0104c.values().length];

        static {
            try {
                f62a[EnumC0104c.G_SENSOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a.b.a.d$c */
    /* JADX INFO: compiled from: ProxyDvr.java */
    public static final class c extends IShareSrcCallback.Stub {

        /* JADX INFO: renamed from: a */
        public HandlerC0004d f68a;

        public c(HandlerC0004d handlerC0004d) {
            this.f68a = handlerC0004d;
        }

        @Override // com.ankai.binddvr.IShareSrcCallback
        public void onShareSrcClosed() {
            HandlerC0004d handlerC0004d = this.f68a;
            if (handlerC0004d != null) {
                HandlerC0004d.m24a(handlerC0004d);
            }
        }

        @Override // com.ankai.binddvr.IShareSrcCallback
        public void onShareSrcOpened(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, int i3, int i4, int i5) {
            HandlerC0004d handlerC0004d = this.f68a;
            if (handlerC0004d != null) {
                HandlerC0004d.m25a(handlerC0004d, parcelFileDescriptor, i, i2, i3, i4, i5);
            }
        }

        @Override // com.ankai.binddvr.IShareSrcCallback
        public void onShareSrcUpdated() {
            HandlerC0004d handlerC0004d = this.f68a;
            if (handlerC0004d != null) {
                HandlerC0004d.m26b(handlerC0004d);
            }
        }
    }

    /* JADX INFO: renamed from: a.b.a.d$d */
    /* JADX INFO: compiled from: ProxyDvr.java */
    public static final class d extends IShareYUVCallback.Stub {

        /* JADX INFO: renamed from: a */
        public HandlerC0004d f69a;

        public d(HandlerC0004d handlerC0004d) {
            this.f69a = handlerC0004d;
        }

        @Override // com.ankai.binddvr.IShareYUVCallback
        public void onShareYUVClosed() {
            HandlerC0004d handlerC0004d = this.f69a;
            if (handlerC0004d != null) {
                HandlerC0004d.m28c(handlerC0004d);
            }
        }

        @Override // com.ankai.binddvr.IShareYUVCallback
        public void onShareYUVOpened(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, int i3, int i4, int i5) {
            HandlerC0004d handlerC0004d = this.f69a;
            if (handlerC0004d != null) {
                HandlerC0004d.m27b(handlerC0004d, parcelFileDescriptor, i, i2, i3, i4, i5);
            }
        }

        @Override // com.ankai.binddvr.IShareYUVCallback
        public void onShareYUVUpdated() {
            HandlerC0004d handlerC0004d = this.f69a;
            if (handlerC0004d != null) {
                HandlerC0004d.m29d(handlerC0004d);
            }
        }
    }

    public HandlerC0004d(Context context, String str, String str2) {
        super(context, str, str2);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: a */
    public boolean mo248a(String str) {
        return mo15a(str);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: c */
    public boolean mo249c() {
        return this.f49n != null;
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: d */
    public void mo250d() {
        mo18d();
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: r */
    public int mo251r() {
        IDvrService iDvrService = this.f49n;
        return iDvrService != null ? this.f50o : 0;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC0105d m23a(Context context, String str, InterfaceC0108a interfaceC0108a) {
        b bVar = new b(context, str, interfaceC0108a, null);
        new Thread(bVar).start();
        return bVar.m92b();
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: A */
    public void mo30A() {
        mo37a(-2147483647, 0, (byte[]) null);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: B */
    public void mo31B() {
        mo37a(-2147483631, 0, (byte[]) null);
    }

    @Override // p000a.p004b.p005a.AbstractHandlerC0001a
    /* JADX INFO: renamed from: C */
    public void mo2C() {
        int i;
        IDvrService iDvrService = this.f49n;
        if (iDvrService == null || (i = this.f50o) == 0) {
            return;
        }
        try {
            iDvrService.mo348b(i, this.f46k);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // p000a.p004b.p005a.AbstractHandlerC0001a
    /* JADX INFO: renamed from: H */
    public void mo7H() {
        IDvrService iDvrService;
        int i = this.f51p;
        if (i == 0 || (iDvrService = this.f49n) == null) {
            return;
        }
        try {
            try {
                this.f50o = iDvrService.mo333a(i, this.f46k);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        } finally {
            this.f51p = 0;
        }
    }

    @Override // p000a.p004b.p005a.AbstractHandlerC0001a
    /* JADX INFO: renamed from: I */
    public void mo8I() {
        if (this.f50o != 0) {
            InterfaceC0108a interfaceC0108a = this.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo160a(this);
            }
            this.f51p = this.f50o;
            this.f50o = 0;
            C0107f c0107f = this.f52q;
            if (c0107f != null) {
                c0107f.m256a();
                this.f52q = null;
            }
            C0107f c0107f2 = this.f53r;
            if (c0107f2 != null) {
                c0107f2.m256a();
                this.f53r = null;
            }
        }
    }

    @Override // p000a.p004b.p005a.AbstractHandlerC0001a
    /* JADX INFO: renamed from: K */
    public void mo10K() {
        Looper.myLooper().quit();
    }

    @Override // p000a.p004b.p005a.AbstractHandlerC0001a
    /* JADX INFO: renamed from: L */
    public void mo11L() {
        this.f49n = null;
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: b */
    public boolean mo51b(SurfaceHolder surfaceHolder) {
        return mo42a(surfaceHolder.hashCode(), surfaceHolder.getSurface());
    }

    @Override // p000a.p004b.p005a.AbstractHandlerC0001a, p000a.p004b.p015c.InterfaceC0100a
    /* JADX INFO: renamed from: c */
    public boolean mo17c() {
        return (this.f49n == null || this.f50o == 0) ? false : true;
    }

    @Override // p000a.p004b.p005a.AbstractHandlerC0001a, p000a.p004b.p015c.InterfaceC0100a
    /* JADX INFO: renamed from: d */
    public void mo18d() {
        super.mo18d();
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: e */
    public void mo59e() {
        mo37a(1, 0, (byte[]) null);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: f */
    public String mo61f() {
        int i;
        IDvrService iDvrService = this.f49n;
        if (iDvrService == null || (i = this.f50o) == 0) {
            return null;
        }
        try {
            return iDvrService.mo360n(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: g */
    public void mo63g() {
        mo37a(3, 0, (byte[]) null);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: h */
    public void mo66h(int i) {
        mo37a(-2147483636, i, (byte[]) null);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: i */
    public void mo67i() {
        int i;
        IDvrService iDvrService = this.f49n;
        if (iDvrService == null || (i = this.f50o) == 0) {
            return;
        }
        try {
            iDvrService.mo342a(i, this.f47l);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: j */
    public void mo69j() {
        mo37a(13, 0, (byte[]) null);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: k */
    public void mo72k(int i) {
        mo37a(-2147483607, i, (byte[]) null);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    @Deprecated
    /* JADX INFO: renamed from: l */
    public void mo73l() {
        mo37a(-2147483641, 0, (byte[]) null);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: m */
    public void mo74m() {
        mo37a(2, 0, (byte[]) null);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: n */
    public void mo75n() {
        int i;
        IDvrService iDvrService = this.f49n;
        if (iDvrService == null || (i = this.f50o) == 0) {
            return;
        }
        try {
            iDvrService.mo343a(i, this.f48m);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: o */
    public DvrSettings mo76o() {
        int i;
        IDvrService iDvrService = this.f49n;
        if (iDvrService == null || (i = this.f50o) == 0) {
            return null;
        }
        try {
            return iDvrService.mo354g(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: p */
    public void mo77p() {
        mo37a(33, 0, (byte[]) null);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: q */
    public String mo78q() {
        int i;
        IDvrService iDvrService = this.f49n;
        if (iDvrService == null || (i = this.f50o) == 0) {
            return null;
        }
        try {
            return iDvrService.mo363q(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // p000a.p004b.p005a.AbstractHandlerC0001a
    /* JADX INFO: renamed from: r */
    public int mo20r() {
        if (this.f49n != null) {
            return this.f50o;
        }
        return 0;
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: s */
    public String mo79s() {
        int i;
        IDvrService iDvrService = this.f49n;
        if (iDvrService == null || (i = this.f50o) == 0) {
            return null;
        }
        try {
            return iDvrService.mo361o(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: t */
    public DvrConfig mo80t() {
        int i;
        IDvrService iDvrService = this.f49n;
        if (iDvrService == null || (i = this.f50o) == 0) {
            return null;
        }
        try {
            return iDvrService.mo358k(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: u */
    public void mo81u() {
        mo37a(8, 0, (byte[]) null);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: v */
    public void mo82v() {
        mo37a(-2147483644, 0, (byte[]) null);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: w */
    public int mo83w() {
        int i;
        IDvrService iDvrService = this.f49n;
        if (iDvrService == null || (i = this.f50o) == 0) {
            return 0;
        }
        try {
            return iDvrService.mo353f(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return 0;
        }
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: x */
    public void mo84x() {
        mo37a(-2147483598, 0, (byte[]) null);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: y */
    public DvrStatus mo85y() {
        int i;
        IDvrService iDvrService = this.f49n;
        if (iDvrService == null || (i = this.f50o) == 0) {
            return null;
        }
        try {
            return iDvrService.mo359l(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: z */
    public int mo86z() {
        int i;
        IDvrService iDvrService = this.f49n;
        if (iDvrService == null || (i = this.f50o) == 0) {
            return 0;
        }
        try {
            return iDvrService.mo352e(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return 0;
        }
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: b */
    public boolean mo50b(SurfaceTexture surfaceTexture) {
        return mo42a(surfaceTexture.hashCode(), new Surface(surfaceTexture));
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: c */
    public String mo53c(String str) {
        int i;
        IDvrService iDvrService = this.f49n;
        if (iDvrService == null || (i = this.f50o) == 0) {
            return null;
        }
        try {
            return iDvrService.mo335a(i, str);
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: d */
    public void mo57d(MediaItem mediaItem) {
        if (mediaItem.m655i()) {
            return;
        }
        mo37a(22, mediaItem.m645b() | mediaItem.m652f(), (byte[]) null);
        mediaItem.m657k();
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: e */
    public void mo60e(int i) {
        mo37a(48, i, (byte[]) null);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: g */
    public void mo64g(int i) {
        mo37a(-2147483643, i, (byte[]) null);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: h */
    public void mo65h() {
        mo37a(33, 1, (byte[]) null);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: j */
    public void mo70j(int i) {
        mo37a(34, i, (byte[]) null);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: k */
    public void mo71k() {
        mo37a(13, 1, (byte[]) null);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: b */
    public void mo47b(int i, int i2) {
        int i3;
        IDvrService iDvrService = this.f49n;
        if (iDvrService == null || (i3 = this.f50o) == 0) {
            return;
        }
        try {
            iDvrService.mo338a(i3, i, i2, this.f47l);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // p000a.p004b.p005a.AbstractHandlerC0001a
    /* JADX INFO: renamed from: a */
    public IInterface mo14a(IBinder iBinder) {
        this.f49n = IDvrService.Stub.m365a(iBinder);
        return this.f49n;
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: f */
    public void mo62f(int i) {
        mo37a(-2147483599, i, (byte[]) null);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: i */
    public void mo68i(int i) {
        mo37a(-2147483608, i, (byte[]) null);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: c */
    public boolean mo55c(int i) {
        int i2;
        IDvrService iDvrService = this.f49n;
        if (iDvrService == null || (i2 = this.f50o) == 0) {
            return false;
        }
        try {
            return iDvrService.mo344a(i2, i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: d */
    public void mo56d(int i) {
        mo37a(26, i, (byte[]) null);
    }

    @Override // p000a.p004b.p005a.AbstractHandlerC0001a
    /* JADX INFO: renamed from: a */
    public Bundle mo13a(Bundle bundle) {
        IDvrService iDvrService = this.f49n;
        if (iDvrService == null) {
            return null;
        }
        try {
            return iDvrService.mo334a(bundle);
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: b */
    public boolean mo52b(String str) {
        int i;
        IDvrService iDvrService = this.f49n;
        if (iDvrService == null || (i = this.f50o) == 0) {
            return false;
        }
        try {
            return iDvrService.mo350b(i, str);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: d */
    public void mo58d(String str) {
        if (this.f49n == null || this.f50o == 0) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("name", "upgrade");
            bundle.putString("binFilename", str);
            this.f49n.mo341a(this.f50o, bundle);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: c */
    public void mo54c(MediaItem mediaItem) {
        mo37a(6, mediaItem.m652f() | mediaItem.m645b(), (byte[]) null);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m28c(HandlerC0004d handlerC0004d) {
        InterfaceC0108a interfaceC0108a;
        C0107f c0107f = handlerC0004d.f53r;
        if (c0107f != null) {
            c0107f.m256a();
            handlerC0004d.f53r = null;
            if (handlerC0004d.f50o == 0 || (interfaceC0108a = handlerC0004d.f54s) == null) {
                return;
            }
            interfaceC0108a.mo201k(handlerC0004d);
        }
    }

    @Override // p000a.p004b.p005a.AbstractHandlerC0001a
    /* JADX INFO: renamed from: a */
    public boolean mo15a(String str) {
        int iHashCode;
        if (str == null) {
            iHashCode = 0;
        } else if (Pattern.matches("-?\\d+", str)) {
            iHashCode = Integer.parseInt(str);
        } else {
            iHashCode = str.hashCode();
        }
        IDvrService iDvrService = this.f49n;
        if (iDvrService != null) {
            try {
                this.f50o = iDvrService.mo333a(iHashCode, this.f46k);
                return this.f50o != 0;
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        } else {
            String strValueOf = String.valueOf(iHashCode);
            removeMessages(4);
            sendMessageDelayed(obtainMessage(4, strValueOf), 250L);
        }
        return (this.f49n == null || this.f50o == 0) ? false : true;
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: b */
    public void mo49b(boolean z) {
        mo37a(-2147483611, z ? 1 : 0, (byte[]) null);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: b */
    public void mo46b(int i) {
        mo37a(-2147483609, i, (byte[]) null);
    }

    /* JADX INFO: renamed from: a.b.a.d$b */
    /* JADX INFO: compiled from: ProxyDvr.java */
    public static final class b extends IDvrServiceCallback.Stub implements Runnable {

        /* JADX INFO: renamed from: a */
        public final Object f63a = new Object();

        /* JADX INFO: renamed from: b */
        public Context f64b;

        /* JADX INFO: renamed from: c */
        public String f65c;

        /* JADX INFO: renamed from: d */
        public HandlerC0004d f66d;

        /* JADX INFO: renamed from: e */
        public InterfaceC0108a f67e;

        public /* synthetic */ b(Context context, String str, InterfaceC0108a interfaceC0108a, a aVar) {
            this.f64b = context;
            this.f65c = str;
            this.f67e = interfaceC0108a;
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        /* JADX INFO: renamed from: a */
        public void mo87a(int i) {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d != null) {
                if (handlerC0004d.f3d) {
                    handlerC0004d.removeMessages(6);
                }
                HandlerC0004d handlerC0004d2 = this.f66d;
                handlerC0004d2.f50o = i;
                handlerC0004d2.f51p = 0;
                if (handlerC0004d2.f50o != 0) {
                    InterfaceC0116e interfaceC0116e = handlerC0004d2.f55t;
                    if (interfaceC0116e != null) {
                        interfaceC0116e.m266a(handlerC0004d2);
                    }
                    HandlerC0004d handlerC0004d3 = this.f66d;
                    InterfaceC0108a interfaceC0108a = handlerC0004d3.f54s;
                    if (interfaceC0108a != null) {
                        interfaceC0108a.mo188e(handlerC0004d3);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC0105d m92b() {
            if (this.f66d == null) {
                synchronized (this.f63a) {
                    if (this.f66d == null) {
                        try {
                            this.f63a.wait();
                        } catch (InterruptedException unused) {
                        }
                    }
                }
            }
            return this.f66d;
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        /* JADX INFO: renamed from: c */
        public void mo93c(int i) {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d != null) {
                if (handlerC0004d.f3d) {
                    handlerC0004d.sendEmptyMessageDelayed(6, 2500L);
                }
                HandlerC0004d handlerC0004d2 = this.f66d;
                if (handlerC0004d2.f50o != 0) {
                    handlerC0004d2.f50o = 0;
                    handlerC0004d2.f51p = 0;
                    InterfaceC0118f interfaceC0118f = handlerC0004d2.f56u;
                    if (interfaceC0118f != null) {
                        interfaceC0118f.m268a(handlerC0004d2);
                    }
                    HandlerC0004d handlerC0004d3 = this.f66d;
                    InterfaceC0108a interfaceC0108a = handlerC0004d3.f54s;
                    if (interfaceC0108a != null) {
                        interfaceC0108a.mo160a(handlerC0004d3);
                    }
                    HandlerC0004d handlerC0004d4 = this.f66d;
                    C0107f c0107f = handlerC0004d4.f52q;
                    if (c0107f != null) {
                        c0107f.m256a();
                        handlerC0004d4.f52q = null;
                    }
                    C0107f c0107f2 = handlerC0004d4.f53r;
                    if (c0107f2 != null) {
                        c0107f2.m256a();
                        handlerC0004d4.f53r = null;
                    }
                }
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onBroken(String str) {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0110b interfaceC0110b = handlerC0004d.f60y;
            if (interfaceC0110b != null) {
                interfaceC0110b.m260a(handlerC0004d, str);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo172a(handlerC0004d2, str);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onCaptureMjpegCompletion(String str) {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0112c interfaceC0112c = handlerC0004d.f58w;
            if (interfaceC0112c != null) {
                interfaceC0112c.m262a(handlerC0004d, str);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo194g(handlerC0004d2, str);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onCaptureVideoCompletion(String str) {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0114d interfaceC0114d = handlerC0004d.f59x;
            if (interfaceC0114d != null) {
                interfaceC0114d.m264a(handlerC0004d, str);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo192f(handlerC0004d2, str);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onCmdAny(int i, int i2, byte[] bArr) {
            EnumC0104c i2c;
            InterfaceC0108a interfaceC0108a;
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0 || (i2c = EnumC0104c.getI2C(i)) == null || i2c.ordinal() != 0) {
                return;
            }
            if (i2 == 0) {
                InterfaceC0108a interfaceC0108a2 = handlerC0004d.f54s;
                if (interfaceC0108a2 != null) {
                    interfaceC0108a2.mo167a(handlerC0004d, EnumC0104c.getI2C(i));
                    return;
                }
                return;
            }
            if (i2 != 1 || (interfaceC0108a = handlerC0004d.f54s) == null) {
                return;
            }
            interfaceC0108a.mo168a(handlerC0004d, EnumC0104c.getI2C(i), bArr);
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onDownloadFileCompletion(String str) {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0120g interfaceC0120g = handlerC0004d.f35S;
            if (interfaceC0120g != null) {
                interfaceC0120g.m270a(handlerC0004d, str);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo202k(handlerC0004d2, str);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onDownloadFileError(String str) {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0122h interfaceC0122h = handlerC0004d.f34R;
            if (interfaceC0122h != null) {
                interfaceC0122h.m272a(handlerC0004d, str);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo190e(handlerC0004d2, str);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onDownloadFilePrepared(String str) {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0124i interfaceC0124i = handlerC0004d.f33Q;
            if (interfaceC0124i != null) {
                interfaceC0124i.m274a(handlerC0004d, str);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo196h(handlerC0004d2, str);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onDownloadFileProgress(int i, int i2) {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0126j interfaceC0126j = handlerC0004d.f36T;
            if (interfaceC0126j != null) {
                interfaceC0126j.m276a(handlerC0004d, i, i2);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo182c(handlerC0004d2, i, i2);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onDownloadThumbnailCompletion(String str) {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0128k interfaceC0128k = handlerC0004d.f39W;
            if (interfaceC0128k != null) {
                interfaceC0128k.m278a(handlerC0004d, str);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo187d(handlerC0004d2, str);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onDownloadThumbnailError(String str) {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0130l interfaceC0130l = handlerC0004d.f38V;
            if (interfaceC0130l != null) {
                interfaceC0130l.m280a(handlerC0004d, str);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo198i(handlerC0004d2, str);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onDownloadThumbnailPrepared(String str) {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0132m interfaceC0132m = handlerC0004d.f37U;
            if (interfaceC0132m != null) {
                interfaceC0132m.m282a(handlerC0004d, str);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo200j(handlerC0004d2, str);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onDvrRecording(int i, int i2) {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0134n interfaceC0134n = handlerC0004d.f22F;
            if (interfaceC0134n != null) {
                interfaceC0134n.m283b(handlerC0004d, i, i2);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo176b(handlerC0004d2, i, i2);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onException() {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0137q interfaceC0137q = handlerC0004d.f61z;
            if (interfaceC0137q != null) {
                interfaceC0137q.m286c(handlerC0004d);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo180c(handlerC0004d2);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onFirmwareEdition(String str) {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0138r interfaceC0138r = handlerC0004d.f19C;
            if (interfaceC0138r != null) {
                interfaceC0138r.m287c(handlerC0004d, str);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo183c(handlerC0004d2, str);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onFirmwareVersion(String str) {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0139s interfaceC0139s = handlerC0004d.f18B;
            if (interfaceC0139s != null) {
                interfaceC0139s.m288b(handlerC0004d, str);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo178b(handlerC0004d2, str);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onFormatTFCompletion() {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0140t interfaceC0140t = handlerC0004d.f24H;
            if (interfaceC0140t != null) {
                interfaceC0140t.m289a(handlerC0004d);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo193g(handlerC0004d2);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onFormatTFPrepared() {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0141u interfaceC0141u = handlerC0004d.f23G;
            if (interfaceC0141u != null) {
                interfaceC0141u.m290a(handlerC0004d);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo199j(handlerC0004d2);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onGSensorStatus(float f, float f2, float f3) {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0142v interfaceC0142v = handlerC0004d.f45c0;
            if (interfaceC0142v != null) {
                interfaceC0142v.m291a(handlerC0004d, f, f2, f3);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo161a(handlerC0004d2, f, f2, f3);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onInitialized() {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0143w interfaceC0143w = handlerC0004d.f17A;
            if (interfaceC0143w != null) {
                interfaceC0143w.m292b(handlerC0004d);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo174b(handlerC0004d2);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onLoadPlaybackError(int i) {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0145y interfaceC0145y = handlerC0004d.f26J;
            if (interfaceC0145y != null) {
                interfaceC0145y.m294a(handlerC0004d, i);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo162a(handlerC0004d2, i);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onLoadPlaybackExit(int i) {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0146z interfaceC0146z = handlerC0004d.f28L;
            if (interfaceC0146z != null) {
                interfaceC0146z.m295a(handlerC0004d, i);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo181c(handlerC0004d2, i);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onLoadPlaybackPrepared(int i) {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0109a0 interfaceC0109a0 = handlerC0004d.f25I;
            if (interfaceC0109a0 != null) {
                interfaceC0109a0.m259a(handlerC0004d, i);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo175b(handlerC0004d2, i);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onPlaybackPaused() {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0111b0 interfaceC0111b0 = handlerC0004d.f31O;
            if (interfaceC0111b0 != null) {
                interfaceC0111b0.m261a(handlerC0004d);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo206o(handlerC0004d2);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onPlaybackPlaying(int i, int i2) {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0113c0 interfaceC0113c0 = handlerC0004d.f29M;
            if (interfaceC0113c0 != null) {
                interfaceC0113c0.m263a(handlerC0004d, i, i2);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo186d(handlerC0004d2, i, i2);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onPlaybackStarted() {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0115d0 interfaceC0115d0 = handlerC0004d.f30N;
            if (interfaceC0115d0 != null) {
                interfaceC0115d0.m265a(handlerC0004d);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo197i(handlerC0004d2);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onPlaybackStopped() {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0117e0 interfaceC0117e0 = handlerC0004d.f32P;
            if (interfaceC0117e0 != null) {
                interfaceC0117e0.m267a(handlerC0004d);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo191f(handlerC0004d2);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onShareSrcClosed() {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d != null) {
                HandlerC0004d.m24a(handlerC0004d);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onShareSrcOpened(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, int i3, int i4, int i5) {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d != null) {
                HandlerC0004d.m25a(handlerC0004d, parcelFileDescriptor, i, i2, i3, i4, i5);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onShareSrcUpdated() {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d != null) {
                HandlerC0004d.m26b(handlerC0004d);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onShareYUVClosed() {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d != null) {
                HandlerC0004d.m28c(handlerC0004d);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onShareYUVOpened(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, int i3, int i4, int i5) {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d != null) {
                HandlerC0004d.m27b(handlerC0004d, parcelFileDescriptor, i, i2, i3, i4, i5);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onShareYUVUpdated() {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d != null) {
                HandlerC0004d.m29d(handlerC0004d);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onSized(int i, int i2) {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0121g0 interfaceC0121g0 = handlerC0004d.f57v;
            if (interfaceC0121g0 != null) {
                interfaceC0121g0.m271a(handlerC0004d, i, i2);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo163a(handlerC0004d2, i, i2);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onUpgradeError(int i, String str) {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0123h0 interfaceC0123h0 = handlerC0004d.f41Y;
            if (interfaceC0123h0 != null) {
                interfaceC0123h0.m273a(handlerC0004d, i, str);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo165a(handlerC0004d2, i, str);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onUpgradeExecute() {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0125i0 interfaceC0125i0 = handlerC0004d.f44b0;
            if (interfaceC0125i0 != null) {
                interfaceC0125i0.m275a(handlerC0004d);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo203l(handlerC0004d2);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onUpgradeReady() {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0127j0 interfaceC0127j0 = handlerC0004d.f42Z;
            if (interfaceC0127j0 != null) {
                interfaceC0127j0.m277a(handlerC0004d);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo195h(handlerC0004d2);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onUpgradeUpload(int i, int i2) {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0129k0 interfaceC0129k0 = handlerC0004d.f43a0;
            if (interfaceC0129k0 != null) {
                interfaceC0129k0.m279a(handlerC0004d, i, i2);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo189e(handlerC0004d2, i, i2);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Looper.prepare();
            synchronized (this.f63a) {
                this.f66d = new HandlerC0004d(this.f64b, this.f65c, IDvrService.class.getName());
                this.f66d.f54s = this.f67e;
                this.f66d.f46k = this;
                this.f66d.f47l = new c(this.f66d);
                this.f66d.f48m = new d(this.f66d);
                this.f64b = null;
                this.f65c = null;
                this.f67e = null;
                this.f63a.notifyAll();
            }
            Looper.loop();
            synchronized (this.f63a) {
                this.f66d.f46k = null;
                if (this.f66d.f47l != null) {
                    ((c) this.f66d.f47l).f68a = null;
                    this.f66d.f47l = null;
                }
                if (this.f66d.f48m != null) {
                    ((d) this.f66d.f48m).f69a = null;
                    this.f66d.f48m = null;
                }
                this.f66d.f54s = null;
                this.f66d = null;
                this.f63a.notifyAll();
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        /* JADX INFO: renamed from: a */
        public void mo90a(DvrSettings dvrSettings) {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0135o interfaceC0135o = handlerC0004d.f20D;
            if (interfaceC0135o != null) {
                interfaceC0135o.m284a(handlerC0004d, dvrSettings);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo170a(handlerC0004d2, dvrSettings);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        /* JADX INFO: renamed from: a */
        public void mo91a(DvrStatus dvrStatus) {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0136p interfaceC0136p = handlerC0004d.f21E;
            if (interfaceC0136p != null) {
                interfaceC0136p.m285a(handlerC0004d, dvrStatus);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo171a(handlerC0004d2, dvrStatus);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        /* JADX INFO: renamed from: a */
        public void mo89a(int i, List<MediaItem> list) {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0144x interfaceC0144x = handlerC0004d.f27K;
            if (interfaceC0144x != null) {
                interfaceC0144x.m293a(handlerC0004d, i, list);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo166a(handlerC0004d2, i, list);
            }
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        /* JADX INFO: renamed from: a */
        public void mo88a(int i, long j, ReviewItem reviewItem) {
            HandlerC0004d handlerC0004d = this.f66d;
            if (handlerC0004d == null || handlerC0004d.f50o == 0) {
                return;
            }
            InterfaceC0119f0 interfaceC0119f0 = handlerC0004d.f40X;
            if (interfaceC0119f0 != null) {
                interfaceC0119f0.m269a(handlerC0004d, i, j, reviewItem);
            }
            HandlerC0004d handlerC0004d2 = this.f66d;
            InterfaceC0108a interfaceC0108a = handlerC0004d2.f54s;
            if (interfaceC0108a != null) {
                interfaceC0108a.mo164a(handlerC0004d2, i, j, reviewItem);
            }
        }
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: b */
    public void mo48b(MediaItem mediaItem) {
        mo37a(20, mediaItem.m652f() | mediaItem.m645b(), (byte[]) null);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m26b(HandlerC0004d handlerC0004d) {
        InterfaceC0108a interfaceC0108a;
        if (handlerC0004d.f50o == 0 || handlerC0004d.f52q == null || (interfaceC0108a = handlerC0004d.f54s) == null) {
            return;
        }
        interfaceC0108a.mo205n(handlerC0004d);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m29d(HandlerC0004d handlerC0004d) {
        InterfaceC0108a interfaceC0108a;
        if (handlerC0004d.f50o == 0 || handlerC0004d.f53r == null || (interfaceC0108a = handlerC0004d.f54s) == null) {
            return;
        }
        interfaceC0108a.mo185d(handlerC0004d);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m27b(HandlerC0004d handlerC0004d, ParcelFileDescriptor parcelFileDescriptor, int i, int i2, int i3, int i4, int i5) {
        InterfaceC0108a interfaceC0108a;
        if (handlerC0004d.f53r == null) {
            C0107f c0107f = new C0107f();
            c0107f.m258a(parcelFileDescriptor, i);
            handlerC0004d.f53r = c0107f;
            if (handlerC0004d.f50o == 0 || (interfaceC0108a = handlerC0004d.f54s) == null) {
                return;
            }
            interfaceC0108a.mo177b(handlerC0004d, parcelFileDescriptor, i, i2, i3, i4, i5);
        }
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: a */
    public boolean mo42a(int i, Surface surface) {
        int i2;
        IDvrService iDvrService = this.f49n;
        if (iDvrService == null || (i2 = this.f50o) == 0) {
            return false;
        }
        try {
            return iDvrService.mo345a(i2, i, surface);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: a */
    public boolean mo44a(SurfaceHolder surfaceHolder) {
        return mo55c(surfaceHolder.hashCode());
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: a */
    public boolean mo43a(SurfaceTexture surfaceTexture) {
        return mo55c(surfaceTexture.hashCode());
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: a */
    public void mo34a(int i, int i2) {
        int i3;
        IDvrService iDvrService = this.f49n;
        if (iDvrService == null || (i3 = this.f50o) == 0) {
            return;
        }
        try {
            iDvrService.mo339a(i3, i, i2, this.f48m);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: a */
    public boolean mo45a(String str, int i) {
        int i2;
        IDvrService iDvrService = this.f49n;
        if (iDvrService == null || (i2 = this.f50o) == 0) {
            return false;
        }
        try {
            return iDvrService.mo346a(i2, str, i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: a */
    public void mo37a(int i, int i2, byte[] bArr) {
        int i3;
        IDvrService iDvrService = this.f49n;
        if (iDvrService == null || (i3 = this.f50o) == 0) {
            return;
        }
        try {
            iDvrService.mo340a(i3, i, i2, bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: a */
    public void mo36a(int i, int i2, int i3, int i4, byte[] bArr, int i5) {
        int i6;
        IDvrService iDvrService = this.f49n;
        if (iDvrService == null || (i6 = this.f50o) == 0) {
            return;
        }
        try {
            iDvrService.mo337a(i6, i, i2, i3, i4, bArr, i5);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: a */
    public void mo41a(boolean z) {
        mo37a(-2147483610, z ? 1 : 0, (byte[]) null);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: a */
    public void mo33a(int i) {
        mo37a(-2147483600, i, (byte[]) null);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: a */
    public void mo35a(int i, int i2, int i3, int i4, int i5, int i6) {
        if (this.f49n == null || this.f50o == 0) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("name", "sync_time");
            bundle.putInt("year", i);
            bundle.putInt("mon", i2);
            bundle.putInt("day", i3);
            bundle.putInt("hour", i4);
            bundle.putInt("min", i5);
            bundle.putInt("sec", i6);
            this.f49n.mo341a(this.f50o, bundle);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: a */
    public void mo32a(double d2, double d3, float f) {
        if (this.f49n == null || this.f50o == 0) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("name", "sync_gps");
            bundle.putDouble("longitude", d2);
            bundle.putDouble("latitude", d3);
            bundle.putFloat("speed", f);
            this.f49n.mo341a(this.f50o, bundle);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: a */
    public void mo39a(MediaItem mediaItem) {
        if (mediaItem.m655i()) {
            return;
        }
        mo37a(21, mediaItem.m645b() | mediaItem.m652f(), (byte[]) null);
        mediaItem.m656j();
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: a */
    public void mo40a(MediaItem mediaItem, String str) {
        mo37a(35, mediaItem.m652f() | mediaItem.m645b(), str.getBytes());
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: a */
    public void mo38a(int i, long[] jArr, String str) {
        if (this.f49n == null || this.f50o == 0) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("name", "review_history");
            bundle.putInt("position", i);
            bundle.putLongArray("times", jArr);
            bundle.putString("path", str);
            this.f49n.mo341a(this.f50o, bundle);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m25a(HandlerC0004d handlerC0004d, ParcelFileDescriptor parcelFileDescriptor, int i, int i2, int i3, int i4, int i5) {
        InterfaceC0108a interfaceC0108a;
        if (handlerC0004d.f52q == null) {
            C0107f c0107f = new C0107f();
            c0107f.m258a(parcelFileDescriptor, i);
            handlerC0004d.f52q = c0107f;
            if (handlerC0004d.f50o == 0 || (interfaceC0108a = handlerC0004d.f54s) == null) {
                return;
            }
            interfaceC0108a.mo169a(handlerC0004d, parcelFileDescriptor, i, i2, i3, i4, i5);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m24a(HandlerC0004d handlerC0004d) {
        InterfaceC0108a interfaceC0108a;
        C0107f c0107f = handlerC0004d.f52q;
        if (c0107f != null) {
            c0107f.m256a();
            handlerC0004d.f52q = null;
            if (handlerC0004d.f50o == 0 || (interfaceC0108a = handlerC0004d.f54s) == null) {
                return;
            }
            interfaceC0108a.mo204m(handlerC0004d);
        }
    }
}
