package p000a.p004b.p005a;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.ankai.binddvr.IAdasService;
import com.ankai.binddvr.IAdasServiceCallback;
import java.util.regex.Pattern;
import p000a.p004b.p015c.InterfaceC0100a;
import p000a.p004b.p015c.p016b.InterfaceC0101a;

/* JADX INFO: renamed from: a.b.a.c */
/* JADX INFO: compiled from: ProxyAdas.java */
/* JADX INFO: loaded from: classes.dex */
public class HandlerC0003c extends AbstractHandlerC0001a implements InterfaceC0100a {

    /* JADX INFO: renamed from: k */
    public IAdasServiceCallback.Stub f12k;

    /* JADX INFO: renamed from: l */
    public IAdasService f13l;

    /* JADX INFO: renamed from: m */
    public int f14m;

    /* JADX INFO: renamed from: n */
    public int f15n;

    /* JADX INFO: renamed from: o */
    public InterfaceC0101a f16o;

    public HandlerC0003c(Context context, String str, String str2) {
        super(context, str, str2);
    }

    @Override // p000a.p004b.p005a.AbstractHandlerC0001a
    /* JADX INFO: renamed from: C */
    public void mo2C() {
        int i;
        IAdasService iAdasService = this.f13l;
        if (iAdasService == null || (i = this.f14m) == 0) {
            return;
        }
        try {
            iAdasService.mo320b(i, this.f12k);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // p000a.p004b.p005a.AbstractHandlerC0001a
    /* JADX INFO: renamed from: H */
    public void mo7H() {
        IAdasService iAdasService;
        int i = this.f15n;
        if (i == 0 || (iAdasService = this.f13l) == null) {
            return;
        }
        try {
            try {
                this.f14m = iAdasService.mo314a(i, this.f12k);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        } finally {
            this.f15n = 0;
        }
    }

    @Override // p000a.p004b.p005a.AbstractHandlerC0001a
    /* JADX INFO: renamed from: I */
    public void mo8I() {
        if (this.f14m != 0) {
            InterfaceC0101a interfaceC0101a = this.f16o;
            if (interfaceC0101a != null) {
                interfaceC0101a.mo159a(this);
            }
            this.f15n = this.f14m;
            this.f14m = 0;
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
        this.f13l = null;
    }

    @Override // p000a.p004b.p005a.AbstractHandlerC0001a
    /* JADX INFO: renamed from: a */
    public IInterface mo14a(IBinder iBinder) {
        this.f13l = IAdasService.Stub.m325a(iBinder);
        return this.f13l;
    }

    /**
     * Fork: the live ADAS service, or null while it is not bound. The settings screen needs
     * it to read and write {@code AdasConfig}, which has no wrapper on this class.
     */
    public IAdasService m513a() {
        return this.f13l;
    }

    @Override // p000a.p004b.p015c.InterfaceC0100a
    /* JADX INFO: renamed from: b */
    public boolean mo22b() {
        IAdasService iAdasService = this.f13l;
        if (iAdasService == null || this.f14m == 0) {
            return false;
        }
        try {
            return iAdasService.mo321b();
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // p000a.p004b.p005a.AbstractHandlerC0001a, p000a.p004b.p015c.InterfaceC0100a
    /* JADX INFO: renamed from: c */
    public boolean mo17c() {
        return (this.f13l == null || this.f14m == 0) ? false : true;
    }

    @Override // p000a.p004b.p005a.AbstractHandlerC0001a, p000a.p004b.p015c.InterfaceC0100a
    /* JADX INFO: renamed from: d */
    public void mo18d() {
        super.mo18d();
    }

    public void finalize() throws Throwable {
        super.finalize();
    }

    @Override // p000a.p004b.p005a.AbstractHandlerC0001a
    /* JADX INFO: renamed from: r */
    public int mo20r() {
        if (this.f13l != null) {
            return this.f14m;
        }
        return 0;
    }

    @Override // p000a.p004b.p005a.AbstractHandlerC0001a
    /* JADX INFO: renamed from: a */
    public Bundle mo13a(Bundle bundle) {
        IAdasService iAdasService = this.f13l;
        if (iAdasService == null) {
            return null;
        }
        try {
            return iAdasService.mo315a(bundle);
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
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
        IAdasService iAdasService = this.f13l;
        if (iAdasService != null) {
            try {
                this.f14m = iAdasService.mo314a(iHashCode, this.f12k);
                return this.f14m != 0;
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        } else {
            String strValueOf = String.valueOf(iHashCode);
            removeMessages(4);
            sendMessageDelayed(obtainMessage(4, strValueOf), 250L);
        }
        return (this.f13l == null || this.f14m == 0) ? false : true;
    }

    @Override // p000a.p004b.p015c.InterfaceC0100a
    /* JADX INFO: renamed from: a */
    public boolean mo21a() {
        IAdasService iAdasService = this.f13l;
        if (iAdasService == null || this.f14m == 0) {
            return false;
        }
        try {
            return iAdasService.mo319a();
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }
}
