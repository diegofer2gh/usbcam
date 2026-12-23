package p000a.p004b.p017d;

import android.os.Looper;
import com.ankai.coredvr.AbstractDvr;
import com.ankai.coredvr.MediaItem;
import p000a.p004b.p017d.p018g.InterfaceC0108a;

/* JADX INFO: renamed from: a.b.d.e */
/* JADX INFO: compiled from: MyDvr.java */
/* JADX INFO: loaded from: classes.dex */
public class HandlerC0106e extends AbstractDvr {

    /* JADX INFO: renamed from: a.b.d.e$b */
    /* JADX INFO: compiled from: MyDvr.java */
    public static final class b extends Thread {

        /* JADX INFO: renamed from: a */
        public final Object f280a = new Object();

        /* JADX INFO: renamed from: b */
        public InterfaceC0105d f281b;

        /* JADX INFO: renamed from: c */
        public InterfaceC0108a f282c;

        public b(InterfaceC0108a interfaceC0108a) {
            this.f282c = interfaceC0108a;
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC0105d m254a() {
            if (this.f281b == null) {
                synchronized (this.f280a) {
                    if (this.f281b == null) {
                        try {
                            this.f280a.wait();
                        } catch (InterruptedException unused) {
                        }
                    }
                }
            }
            return this.f281b;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Looper.prepare();
            synchronized (this.f280a) {
                this.f281b = new HandlerC0106e(this.f282c);
                this.f282c = null;
                this.f280a.notifyAll();
            }
            Looper.loop();
            synchronized (this.f280a) {
                this.f281b = null;
                this.f280a.notifyAll();
            }
        }
    }

    public HandlerC0106e(InterfaceC0108a interfaceC0108a) {
        super(interfaceC0108a);
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC0105d m252a(InterfaceC0108a interfaceC0108a) {
        b bVar = new b(interfaceC0108a);
        bVar.start();
        return bVar.m254a();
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

    @Override // com.ankai.coredvr.AbstractDvr
    /* JADX INFO: renamed from: E */
    public void mo253E() {
        Looper.myLooper().quit();
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: b */
    public void mo49b(boolean z) {
        mo37a(-2147483611, z ? 1 : 0, (byte[]) null);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: c */
    public String mo53c(String str) {
        return null;
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: c */
    public void mo54c(MediaItem mediaItem) {
        mo37a(6, mediaItem.m652f() | mediaItem.m645b(), (byte[]) null);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: d */
    public void mo57d(MediaItem mediaItem) {
        if (!mediaItem.m655i()) {
            mo37a(22, mediaItem.m645b() | mediaItem.m652f(), (byte[]) null);
            mediaItem.m657k();
        }
        m563g(mediaItem);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: e */
    public void mo59e() {
        mo37a(1, 0, (byte[]) null);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: f */
    public void mo62f(int i) {
        mo37a(-2147483599, i, (byte[]) null);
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
    public void mo68i(int i) {
        mo37a(-2147483608, i, (byte[]) null);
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
    /* JADX INFO: renamed from: p */
    public void mo77p() {
        mo37a(33, 0, (byte[]) null);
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
    /* JADX INFO: renamed from: x */
    public void mo84x() {
        mo37a(-2147483598, 0, (byte[]) null);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: b */
    public void mo46b(int i) {
        mo37a(-2147483609, i, (byte[]) null);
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
    public void mo48b(MediaItem mediaItem) {
        mo37a(20, mediaItem.m645b() | mediaItem.m652f(), (byte[]) null);
        m561e(mediaItem);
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
    /* JADX INFO: renamed from: d */
    public void mo56d(int i) {
        mo37a(26, i, (byte[]) null);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: a */
    public void mo39a(MediaItem mediaItem) {
        if (!mediaItem.m655i()) {
            mo37a(21, mediaItem.m645b() | mediaItem.m652f(), (byte[]) null);
            mediaItem.m656j();
        }
        m562f(mediaItem);
    }

    @Override // p000a.p004b.p017d.InterfaceC0105d
    /* JADX INFO: renamed from: a */
    public void mo40a(MediaItem mediaItem, String str) {
        mo37a(35, mediaItem.m652f() | mediaItem.m645b(), str.getBytes());
    }
}
