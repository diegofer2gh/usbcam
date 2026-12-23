package com.ankai.cardvr.p024ui;

import com.die2ff.usbcam.R;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.view.View;
import com.ankai.cardvr.p024ui.BaseActivity;
import com.ankai.cardvr.service.MainService;
import com.ankai.coredvr.DvrSettings;
import com.ankai.coredvr.DvrStatus;
import com.ankai.coredvr.MediaItem;
import com.ankai.coredvr.ReviewItem;
import java.util.List;
import p000a.p004b.p006b.p007c.C0009c;
import p000a.p004b.p006b.p007c.HandlerC0008b;
import p000a.p004b.p006b.p008d.C0018g;
import p000a.p004b.p015c.InterfaceC0100a;
import p000a.p004b.p015c.p016b.InterfaceC0101a;
import p000a.p004b.p017d.EnumC0104c;
import p000a.p004b.p017d.InterfaceC0105d;
import p000a.p004b.p017d.p018g.InterfaceC0108a;
import p000a.p004b.p019e.p022c.InterfaceC0156g;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseActivity extends Activity implements InterfaceC0156g, InterfaceC0108a, InterfaceC0101a {

    /* JADX INFO: renamed from: e */
    public static Object f377e = new Object();

    /* JADX INFO: renamed from: a */
    public boolean f378a = false;

    /* JADX INFO: renamed from: b */
    public final Handler f379b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c */
    public final Thread f380c = this.f379b.getLooper().getThread();

    /* JADX INFO: renamed from: d */
    public Handler f381d;

    @Override // p000a.p004b.p015c.p016b.InterfaceC0101a
    /* JADX INFO: renamed from: a */
    public void mo159a(InterfaceC0100a interfaceC0100a) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: a */
    public void mo160a(InterfaceC0105d interfaceC0105d) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: a */
    public void mo161a(InterfaceC0105d interfaceC0105d, float f, float f2, float f3) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: a */
    public void mo162a(InterfaceC0105d interfaceC0105d, int i) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: a */
    public void mo163a(InterfaceC0105d interfaceC0105d, int i, int i2) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: a */
    public void mo164a(InterfaceC0105d interfaceC0105d, int i, long j, ReviewItem reviewItem) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: a */
    public void mo165a(InterfaceC0105d interfaceC0105d, int i, String str) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: a */
    public void mo166a(InterfaceC0105d interfaceC0105d, int i, List<MediaItem> list) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: a */
    public void mo167a(InterfaceC0105d interfaceC0105d, EnumC0104c enumC0104c) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: a */
    public void mo168a(InterfaceC0105d interfaceC0105d, EnumC0104c enumC0104c, byte[] bArr) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: a */
    public void mo169a(InterfaceC0105d interfaceC0105d, ParcelFileDescriptor parcelFileDescriptor, int i, int i2, int i3, int i4, int i5) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: a */
    public void mo170a(InterfaceC0105d interfaceC0105d, DvrSettings dvrSettings) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: a */
    public void mo171a(InterfaceC0105d interfaceC0105d, DvrStatus dvrStatus) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: a */
    public void mo172a(InterfaceC0105d interfaceC0105d, String str) {
    }

    /* JADX INFO: renamed from: a */
    public final void m468a(Runnable runnable, long j) {
        if (runnable == null) {
            return;
        }
        this.f379b.removeCallbacks(runnable);
        if (j > 0 || Thread.currentThread() != this.f380c) {
            this.f379b.postDelayed(runnable, j);
        } else {
            try {
                runnable.run();
            } catch (Exception unused) {
            }
        }
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: b */
    public void mo174b(InterfaceC0105d interfaceC0105d) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: b */
    public void mo175b(InterfaceC0105d interfaceC0105d, int i) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: b */
    public void mo176b(InterfaceC0105d interfaceC0105d, int i, int i2) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: b */
    public void mo177b(InterfaceC0105d interfaceC0105d, ParcelFileDescriptor parcelFileDescriptor, int i, int i2, int i3, int i4, int i5) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: b */
    public void mo178b(InterfaceC0105d interfaceC0105d, String str) {
    }

    /* JADX INFO: renamed from: b */
    public void mo469b(String str) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: c */
    public void mo180c(InterfaceC0105d interfaceC0105d) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: c */
    public void mo181c(InterfaceC0105d interfaceC0105d, int i) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: c */
    public void mo182c(InterfaceC0105d interfaceC0105d, int i, int i2) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: c */
    public void mo183c(InterfaceC0105d interfaceC0105d, String str) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: d */
    public void mo185d(InterfaceC0105d interfaceC0105d) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: d */
    public void mo186d(InterfaceC0105d interfaceC0105d, int i, int i2) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: d */
    public void mo187d(InterfaceC0105d interfaceC0105d, String str) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: e */
    public void mo188e(InterfaceC0105d interfaceC0105d) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: e */
    public void mo189e(InterfaceC0105d interfaceC0105d, int i, int i2) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: e */
    public void mo190e(InterfaceC0105d interfaceC0105d, String str) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: f */
    public void mo191f(InterfaceC0105d interfaceC0105d) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: f */
    public void mo192f(InterfaceC0105d interfaceC0105d, String str) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: g */
    public void mo193g(InterfaceC0105d interfaceC0105d) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: g */
    public void mo194g(InterfaceC0105d interfaceC0105d, String str) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: h */
    public void mo195h(InterfaceC0105d interfaceC0105d) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: h */
    public void mo196h(InterfaceC0105d interfaceC0105d, String str) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: i */
    public void mo197i(InterfaceC0105d interfaceC0105d) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: i */
    public void mo198i(InterfaceC0105d interfaceC0105d, String str) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: j */
    public void mo199j(InterfaceC0105d interfaceC0105d) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: j */
    public void mo200j(InterfaceC0105d interfaceC0105d, String str) {
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo470k();

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: k */
    public void mo201k(InterfaceC0105d interfaceC0105d) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: k */
    public void mo202k(InterfaceC0105d interfaceC0105d, String str) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: l */
    public void mo203l(InterfaceC0105d interfaceC0105d) {
    }

    /* JADX INFO: renamed from: l */
    public boolean m471l() {
        return this.f378a;
    }

    /* JADX INFO: renamed from: m */
    public abstract void mo472m();

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: m */
    public void mo204m(InterfaceC0105d interfaceC0105d) {
    }

    /* JADX INFO: renamed from: n */
    public abstract void mo473n();

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: n */
    public void mo205n(InterfaceC0105d interfaceC0105d) {
    }

    @Override // p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: o */
    public void mo206o(InterfaceC0105d interfaceC0105d) {
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.f381d == null) {
            this.f381d = HandlerC0008b.m94a(getClass().getName());
            this.f381d.getLooper().getThread().getId();
        }
        C0009c c0009cM95a = C0009c.m95a();
        if (!c0009cM95a.f75a) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            c0009cM95a.f76b = displayMetrics.widthPixels;
            c0009cM95a.f77c = displayMetrics.heightPixels;
            c0009cM95a.f78d = (int) getResources().getDimension(R.dimen.circle_btn_margin);
            int i = c0009cM95a.f77c;
            c0009cM95a.f79e = ((i - ((c0009cM95a.f78d * 2) * 5)) * 80) / 500;
            c0009cM95a.f81g = (i * 60) / 100;
            c0009cM95a.f80f = ((c0009cM95a.f81g * 9) / 16) + 16;
            c0009cM95a.f75a = true;
        }
        mo470k();
        C0018g.m147c().m150a(this);
        mo472m();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        Handler handler = this.f381d;
        if (handler != null) {
            try {
                handler.getLooper().quit();
            } catch (Exception unused) {
            }
            this.f381d = null;
        }
        C0018g.m147c().m154b(this);
        mo473n();
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onPause() {
        this.f378a = false;
        C0018g c0018gM147c = C0018g.m147c();
        boolean z = this.f378a;
        MainService mainService = c0018gM147c.f99a;
        if (mainService != null) {
            mainService.m412a(z);
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.f378a = true;
        C0018g c0018gM147c = C0018g.m147c();
        boolean z = this.f378a;
        MainService mainService = c0018gM147c.f99a;
        if (mainService != null) {
            mainService.m412a(z);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m467a(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        this.f379b.removeCallbacks(runnable);
    }

    /* JADX INFO: renamed from: a */
    public void m466a(View view, boolean z) {
        if (view != null) {
            if (z) {
                view.setEnabled(view.getTag() == null);
            } else {
                view.setTag(null);
                view.setEnabled(false);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m465a(final View view, long j) {
        if (view == null || !view.isEnabled()) {
            return;
        }
        view.setEnabled(false);
        view.setTag(f377e);
        view.postDelayed(new Runnable() { // from class: a.b.b.f.a
            @Override // java.lang.Runnable
            public final void run() {
                BaseActivity.m464a(view);
            }
        }, j);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m464a(View view) {
        if (view.getTag() != null) {
            view.setEnabled(true);
            view.setTag(null);
        }
    }
}
