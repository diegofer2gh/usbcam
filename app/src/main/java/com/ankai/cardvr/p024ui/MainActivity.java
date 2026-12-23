package com.ankai.cardvr.p024ui;

import com.die2ff.usbcam.R;
import com.die2ff.usbcam.update.UpdateDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.AnimationDrawable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import com.ankai.cardvr.p024ui.BaseActivity;
import com.ankai.cardvr.p024ui.MainActivity;
import com.ankai.cardvr.service.MainService;
import com.ankai.cardvr.service.UpgradeService;
import com.ankai.coredvr.DvrSettings;
import com.ankai.coredvr.DvrStatus;
import com.ankai.dvr.service.ProxyService;
import p000a.p004b.p006b.p007c.C0009c;
import p000a.p004b.p006b.p007c.C0010d;
import p000a.p004b.p006b.p008d.C0014c;
import p000a.p004b.p006b.p008d.C0016e;
import p000a.p004b.p006b.p008d.C0017f;
import p000a.p004b.p006b.p008d.C0018g;
import p000a.p004b.p006b.p011f.p012n.DialogC0088h;
import p000a.p004b.p006b.p011f.p012n.DialogC0092l;
import p000a.p004b.p006b.p011f.p012n.ViewOnClickListenerC0089i;
import p000a.p004b.p006b.p011f.p012n.ViewOnClickListenerC0091k;
import p000a.p004b.p006b.p011f.p012n.ViewOnClickListenerC0094n;
import p000a.p004b.p006b.p011f.p012n.ViewOnClickListenerC0095o;
import p000a.p004b.p006b.p011f.p013o.InterfaceC0096a;
import p000a.p004b.p015c.InterfaceC0100a;
import p000a.p004b.p017d.InterfaceC0105d;
import p000a.p004b.p019e.p022c.C0157h;
import p000a.p004b.p023f.C0160b;

/* JADX INFO: loaded from: classes.dex */
public class MainActivity extends BaseActivity implements View.OnClickListener, DialogInterface.OnShowListener, DialogInterface.OnDismissListener, InterfaceC0096a {

    /* JADX INFO: renamed from: D */
    public Dialog f385D;

    /** In-app update prompt; it survives configuration changes because it lives here. */
    private UpdateDialog f500U;

    /* JADX INFO: renamed from: E */
    public SurfaceView f386E;

    /* JADX INFO: renamed from: F */
    public Toast f387F;

    /* JADX INFO: renamed from: G */
    public FrameLayout f388G;

    /* JADX INFO: renamed from: H */
    public View f389H;

    /* JADX INFO: renamed from: g */
    public FrameLayout f391g;

    /* JADX INFO: renamed from: h */
    public ImageView f392h;

    /* JADX INFO: renamed from: i */
    public ImageView f393i;

    /* JADX INFO: renamed from: j */
    public ImageView f394j;

    /* JADX INFO: renamed from: k */
    public LinearLayout f395k;

    /* JADX INFO: renamed from: l */
    public LinearLayout f396l;

    /* JADX INFO: renamed from: m */
    public LinearLayout f397m;

    /* JADX INFO: renamed from: n */
    public ImageView f398n;

    /* JADX INFO: renamed from: o */
    public ImageView f399o;

    /* JADX INFO: renamed from: p */
    public ImageView f400p;

    /* JADX INFO: renamed from: q */
    public ImageView f401q;

    /* JADX INFO: renamed from: r */
    public ImageView f402r;

    /* JADX INFO: renamed from: s */
    public ImageView f403s;

    /* JADX INFO: renamed from: t */
    public ImageView f404t;

    /* JADX INFO: renamed from: u */
    public View f405u;

    /* JADX INFO: renamed from: v */
    public View f406v;

    /* JADX INFO: renamed from: w */
    public View f407w;

    /* JADX INFO: renamed from: x */
    public View f408x;

    /* JADX INFO: renamed from: y */
    public View f409y;

    /* JADX INFO: renamed from: z */
    public boolean f410z;

    /* JADX INFO: renamed from: f */
    public int f390f = 0;

    /* JADX INFO: renamed from: A */
    public Runnable f382A = new Runnable() { // from class: a.b.b.f.e
        @Override // java.lang.Runnable
        public final void run() {
            MainActivity.this.m490s();
        }
    };

    /* JADX INFO: renamed from: B */
    public Runnable f383B = new Runnable() { // from class: a.b.b.f.b
        @Override // java.lang.Runnable
        public final void run() {
            MainActivity.this.m491t();
        }
    };

    /* JADX INFO: renamed from: C */
    public Runnable f384C = new Runnable() { // from class: a.b.b.f.f
        @Override // java.lang.Runnable
        public final void run() {
            MainActivity.this.m492u();
        }
    };

    @Override // com.ankai.cardvr.p024ui.BaseActivity, p000a.p004b.p015c.p016b.InterfaceC0101a
    /* JADX INFO: renamed from: a */
    public void mo159a(InterfaceC0100a interfaceC0100a) {
    }

    /* JADX INFO: renamed from: a */
    public final void m480a(ViewGroup viewGroup, ImageView imageView, ViewGroup.LayoutParams layoutParams) {
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setBackgroundResource(R.drawable.circle_btn_selector);
        imageView.setLayoutParams(layoutParams);
        viewGroup.addView(imageView);
        imageView.setOnClickListener(this);
    }

    /* JADX INFO: renamed from: b */
    public void m483b(View view, boolean z) {
        if (view != null) {
            view.setEnabled(z);
            ImageView imageView = (ImageView) view.findViewById(R.id.menu_item_iv);
            if (imageView != null) {
                imageView.setEnabled(z);
            }
            TextView textView = (TextView) view.findViewById(R.id.menu_item_tv);
            if (textView != null) {
                textView.setEnabled(z);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m485c(boolean z) {
        SurfaceView surfaceView = this.f386E;
        if (surfaceView != null) {
            ViewGroup.LayoutParams layoutParams = surfaceView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            if (!z && C0009c.m95a().f76b != 0 && C0009c.m95a().f77c != 0) {
                int i = C0009c.m95a().f76b;
                int i2 = ((i * 9) / 16) + (C0009c.m95a().f77c > C0009c.m95a().f76b ? C0009c.m95a().f77c / 5 : 0);
                if (i2 < C0009c.m95a().f77c - 0) {
                    layoutParams.width = i;
                    layoutParams.height = i2;
                }
            }
            this.f386E.setLayoutParams(layoutParams);
        }
    }

    @Override // p000a.p004b.p006b.p011f.p013o.InterfaceC0096a
    /* JADX INFO: renamed from: d */
    public void mo231d() {
        Toast toast = this.f387F;
        if (toast != null) {
            toast.cancel();
        }
        this.f387F = Toast.makeText(this, R.string.download_patch_start, 0);
        this.f387F.show();
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: e */
    public void mo188e(InterfaceC0105d interfaceC0105d) {
        m489r();
    }

    @Override // p000a.p004b.p006b.p011f.p013o.InterfaceC0096a
    /* JADX INFO: renamed from: f */
    public void mo233f() {
        Toast toast = this.f387F;
        if (toast != null) {
            toast.cancel();
        }
        this.f387F = Toast.makeText(this, R.string.check_upgrade_unknown, 0);
        this.f387F.show();
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: g */
    public void mo193g(InterfaceC0105d interfaceC0105d) {
        C0017f.m135b().m141a(this);
        C0017f.m135b().m139a(this, R.string.formatting_tf_card_complete, 2000);
    }

    @Override // p000a.p004b.p006b.p011f.p013o.InterfaceC0096a
    /* JADX INFO: renamed from: h */
    public void mo235h() {
        Toast toast = this.f387F;
        if (toast != null) {
            toast.cancel();
        }
        this.f387F = Toast.makeText(this, R.string.patch_apk_fail, 0);
        this.f387F.show();
        m493v();
    }

    @Override // p000a.p004b.p006b.p011f.p013o.InterfaceC0096a
    /* JADX INFO: renamed from: i */
    public void mo236i() {
        Toast toast = this.f387F;
        if (toast != null) {
            toast.cancel();
        }
        this.f387F = Toast.makeText(this, R.string.download_apk_fail, 0);
        this.f387F.show();
        m493v();
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: j */
    public void mo199j(InterfaceC0105d interfaceC0105d) {
        Dialog dialog = this.f385D;
        if (dialog != null && dialog.isShowing()) {
            this.f385D.dismiss();
        }
        this.f385D = C0017f.m135b().m136a(this, R.string.formatting_tf_card);
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity
    /* JADX INFO: renamed from: k */
    public void mo470k() {
        MainService.m388b(getApplicationContext());
        setContentView(R.layout.activity_main);
        if (MainService.f329x) {
            findViewById(R.id.app_tv).setVisibility(0);
        }
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity
    /* JADX INFO: renamed from: m */
    public void mo472m() {
        m468a(this.f382A, 1500L);
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity
    /* JADX INFO: renamed from: n */
    public void mo473n() {
        m467a(this.f383B);
        m467a(this.f382A);
        this.f410z = false;
        Log.d("MainActivity", "removeDraw");
        m494w();
    }

    /* JADX INFO: renamed from: o */
    public void m486o() {
        Log.d("MainActivity", "adjust");
        m487p();
        m488q();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.about_view /* 2131034116 */:
                Dialog dialog = this.f385D;
                if (dialog != null) {
                    dialog.dismiss();
                }
                this.f385D = new ViewOnClickListenerC0089i(this, 0.5f, 0.0f);
                this.f385D.setOnShowListener(this);
                this.f385D.setOnDismissListener(this);
                this.f385D.show();
                break;
            case R.id.adas_iv /* 2131034117 */:
                m495x();
                m465a(view, 500L);
                break;
            case R.id.ar_iv /* 2131034120 */:
                m465a(view, 500L);
                break;
            case R.id.change_position_iv /* 2131034131 */:
                m495x();
                m465a(view, 500L);
                DvrStatus dvrStatusMo85y = ProxyService.m695c().mo85y();
                if (dvrStatusMo85y != null) {
                    if (dvrStatusMo85y.m616a() == 0) {
                        ProxyService.m695c().mo70j(1);
                        C0017f.m135b().m139a(this, R.string.position_rear, 2000);
                    } else if (dvrStatusMo85y.m616a() == 1) {
                        ProxyService.m695c().mo70j(0);
                        C0017f.m135b().m139a(this, R.string.position_front, 2000);
                    }
                }
                break;
            case R.id.exit_view /* 2131034138 */:
                finish();
                break;
            case R.id.format_view /* 2131034141 */:
                Dialog dialog2 = this.f385D;
                if (dialog2 != null) {
                    dialog2.dismiss();
                }
                this.f385D = new ViewOnClickListenerC0091k(this, 0.5f, 0.0f, R.string.format_title, R.string.format_msg, R.string.i_know);
                ((ViewOnClickListenerC0091k) this.f385D).m219a(new ViewOnClickListenerC0091k.a() { // from class: a.b.b.f.c
                    @Override // p000a.p004b.p006b.p011f.p012n.ViewOnClickListenerC0091k.a
                    /* JADX INFO: renamed from: a */
                    public final void mo207a(Object obj) {
                        ProxyService.m695c().mo31B();
                    }
                });
                this.f385D.setOnShowListener(this);
                this.f385D.setOnDismissListener(this);
                this.f385D.show();
                break;
            case R.id.home_iv /* 2131034147 */:
                m495x();
                m465a(view, 250L);
                C0018g.m147c().m148a(0, 0L);
                break;
            case R.id.menu_iv /* 2131034185 */:
                int i = this.f390f;
                if (i == 1) {
                    this.f390f = 2;
                    m467a(this.f384C);
                    m468a(this.f384C, 8000L);
                    if (this.f397m == null) {
                        this.f397m = (LinearLayout) findViewById(R.id.menu_layout);
                        int i2 = C0009c.m95a().f80f;
                        int i3 = C0009c.m95a().f81g;
                        ViewGroup.LayoutParams layoutParams = this.f397m.getLayoutParams();
                        layoutParams.width = i2;
                        layoutParams.height = i3;
                        this.f397m.setLayoutParams(layoutParams);
                        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i2, i3 / 5);
                        this.f405u = LayoutInflater.from(this).inflate(R.layout.menu_item, (ViewGroup) null);
                        this.f405u.setId(R.id.playback_view);
                        m479a(this.f397m, this.f405u, layoutParams2, R.drawable.playback, R.string.playback);
                        this.f406v = LayoutInflater.from(this).inflate(R.layout.menu_item, (ViewGroup) null);
                        this.f406v.setId(R.id.format_view);
                        m479a(this.f397m, this.f406v, layoutParams2, R.drawable.format, R.string.format);
                        this.f407w = LayoutInflater.from(this).inflate(R.layout.menu_item, (ViewGroup) null);
                        this.f407w.setId(R.id.settings_view);
                        m479a(this.f397m, this.f407w, layoutParams2, R.drawable.settings, R.string.settings);
                        this.f408x = LayoutInflater.from(this).inflate(R.layout.menu_item, (ViewGroup) null);
                        this.f408x.setId(R.id.about_view);
                        m479a(this.f397m, this.f408x, layoutParams2, R.drawable.about, R.string.about);
                        this.f409y = LayoutInflater.from(this).inflate(R.layout.menu_item, (ViewGroup) null);
                        this.f409y.setId(R.id.exit_view);
                        m479a(this.f397m, this.f409y, layoutParams2, R.drawable.exit, R.string.exit);
                        m481a(ProxyService.m695c().mo85y());
                    }
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, R.anim.menu_show);
                    this.f397m.setVisibility(0);
                    this.f397m.startAnimation(animationLoadAnimation);
                    Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(this, R.anim.menu_open);
                    this.f403s.setImageResource(R.drawable.menu_opened);
                    this.f403s.startAnimation(animationLoadAnimation2);
                } else if (i == 2) {
                    m487p();
                }
                break;
            case R.id.playback_view /* 2131034192 */:
                DvrStatus dvrStatusMo85y2 = ProxyService.m695c().mo85y();
                if (dvrStatusMo85y2 != null) {
                    this.f390f = 0;
                    m467a(this.f384C);
                    LinearLayout linearLayout = this.f397m;
                    if (linearLayout != null) {
                        linearLayout.setVisibility(8);
                    }
                    ImageView imageView = this.f403s;
                    if (imageView != null) {
                        imageView.setImageResource(R.drawable.menu_closed);
                    }
                    LinearLayout linearLayout2 = this.f396l;
                    if (linearLayout2 != null) {
                        linearLayout2.setVisibility(8);
                    }
                    LinearLayout linearLayout3 = this.f395k;
                    if (linearLayout3 != null) {
                        linearLayout3.setVisibility(8);
                    }
                    if (!dvrStatusMo85y2.m627e()) {
                        startActivity(new Intent(this, (Class<?>) PlaybackActivity.class));
                    } else {
                        Intent intent = new Intent(this, (Class<?>) PlaybackActivity.class);
                        intent.putExtra("position", dvrStatusMo85y2.m616a());
                        startActivity(intent);
                    }
                }
                break;
            case R.id.preview_layout /* 2131034197 */:
                int i4 = this.f390f;
                if (i4 == 0) {
                    this.f390f = 1;
                    m467a(this.f384C);
                    m468a(this.f384C, 8000L);
                    if (this.f395k == null || this.f396l == null) {
                        this.f395k = (LinearLayout) findViewById(R.id.hot_ctrl_layout);
                        this.f396l = (LinearLayout) findViewById(R.id.sub_ctrl_layout);
                        int i5 = C0009c.m95a().f79e;
                        int i6 = C0009c.m95a().f78d;
                        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(i5, i5);
                        layoutParams3.setMargins(i6, i6, i6, i6);
                        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(i5, i5);
                        int i7 = i6 / 2;
                        layoutParams4.setMargins(i7, i7, i7, i7);
                        this.f398n = new ImageView(this);
                        this.f398n.setId(R.id.home_iv);
                        this.f398n.setImageResource(R.drawable.home);
                        m480a(this.f395k, this.f398n, layoutParams3);
                        this.f399o = new ImageView(this);
                        this.f399o.setId(R.id.window_iv);
                        this.f399o.setImageResource(R.drawable.window);
                        m480a(this.f395k, this.f399o, layoutParams3);
                        this.f400p = new ImageView(this);
                        this.f400p.setId(R.id.record_iv);
                        m480a(this.f395k, this.f400p, layoutParams3);
                        this.f401q = new ImageView(this);
                        this.f401q.setId(R.id.sos_record_iv);
                        m480a(this.f395k, this.f401q, layoutParams3);
                        this.f402r = new ImageView(this);
                        this.f402r.setId(R.id.snapshot_iv);
                        this.f402r.setImageResource(R.drawable.snapshot);
                        m480a(this.f395k, this.f402r, layoutParams3);
                        this.f404t = new ImageView(this);
                        this.f404t.setId(R.id.change_position_iv);
                        this.f404t.setImageResource(R.drawable.change_position);
                        m480a(this.f396l, this.f404t, layoutParams4);
                        this.f404t.setVisibility(8);
                        this.f403s = new ImageView(this);
                        this.f403s.setId(R.id.menu_iv);
                        this.f403s.setImageResource(R.drawable.menu_closed);
                        m480a(this.f396l, this.f403s, layoutParams4);
                        m481a(ProxyService.m695c().mo85y());
                    }
                    Animation animationLoadAnimation3 = AnimationUtils.loadAnimation(this, R.anim.ctrl_show);
                    this.f395k.setVisibility(0);
                    this.f395k.startAnimation(animationLoadAnimation3);
                    this.f396l.setVisibility(0);
                    this.f396l.startAnimation(animationLoadAnimation3);
                    break;
                } else if (i4 == 1) {
                    m488q();
                    break;
                } else if (i4 == 2) {
                    m487p();
                    break;
                }
                break;
            case R.id.record_iv /* 2131034200 */:
                m495x();
                m465a(view, 1000L);
                DvrStatus dvrStatusMo85y3 = ProxyService.m695c().mo85y();
                if (dvrStatusMo85y3 != null && dvrStatusMo85y3.m639k()) {
                    if (!dvrStatusMo85y3.m631g()) {
                        ProxyService.m695c().mo59e();
                        C0017f.m135b().m139a(this, R.string.start_record, 2000);
                    } else {
                        ProxyService.m695c().mo74m();
                        C0017f.m135b().m139a(this, R.string.stop_record, 2000);
                    }
                    break;
                }
                break;
            case R.id.settings_view /* 2131034247 */:
                Dialog dialog3 = this.f385D;
                if (dialog3 != null) {
                    dialog3.dismiss();
                }
                this.f385D = new ViewOnClickListenerC0094n(this, 0.5f, 0.0f);
                this.f385D.setOnShowListener(this);
                this.f385D.setOnDismissListener(this);
                this.f385D.show();
                break;
            case R.id.snapshot_iv /* 2131034248 */:
                m495x();
                m465a(view, 500L);
                DvrStatus dvrStatusMo85y4 = ProxyService.m695c().mo85y();
                if (dvrStatusMo85y4 != null && dvrStatusMo85y4.m639k()) {
                    ProxyService.m695c().mo63g();
                    C0018g.m147c().m148a(12, 0L);
                    C0017f.m135b().m139a(this, R.string.snapshot, 2000);
                    break;
                }
                break;
            case R.id.sos_record_iv /* 2131034249 */:
                m495x();
                m465a(view, 1000L);
                DvrStatus dvrStatusMo85y5 = ProxyService.m695c().mo85y();
                if (dvrStatusMo85y5 != null && dvrStatusMo85y5.m639k()) {
                    if (!dvrStatusMo85y5.m633h()) {
                        ProxyService.m695c().mo82v();
                        C0017f.m135b().m139a(this, R.string.sos_record, 2000);
                    } else {
                        C0017f.m135b().m139a(this, R.string.sos_record_already, 2000);
                    }
                    break;
                }
                break;
            case R.id.window_iv /* 2131034274 */:
                m495x();
                m465a(view, 250L);
                C0018g.m147c().m148a(4, 0L);
                break;
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f385D = null;
        if (this.f390f != 0) {
            m468a(this.f384C, 8000L);
        }
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, android.app.Activity
    public void onPause() {
        if (this.f500U != null) {
            this.f500U.detach();
            this.f500U = null;
        }
        if (this.f410z) {
            m467a(this.f383B);
            Log.d("MainActivity", "removeDraw");
            m494w();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        if (this.f410z) {
            return;
        }
        this.f382A.run();
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        DvrStatus dvrStatusMo85y = ProxyService.m695c().mo85y();
        if ((dvrStatusMo85y != null && dvrStatusMo85y.m629f()) || C0018g.m147c().m152a(PlayingActivity.class) || C0018g.m147c().m152a(PlaybackActivity.class)) {
            ProxyService.m695c().mo30A();
        }
        C0018g.m147c().m149a(new C0018g.a() { // from class: a.b.b.f.g
            @Override // p000a.p004b.p006b.p008d.C0018g.a
            /* JADX INFO: renamed from: a */
            public final void mo156a(Object obj) {
                MainActivity.m474a((BaseActivity) obj);
            }
        });
        if (this.f410z) {
            m468a(this.f383B, 500L);
        }
        // Fork: check this repo's releases once per resume window (throttled inside).
        if (this.f500U == null) {
            this.f500U = new UpdateDialog(this);
            this.f500U.attach();
        }
        com.die2ff.usbcam.update.UpdateManager.get(this)
                .maybeAutoCheck(this, false);
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
        if (this.f390f != 0) {
            m467a(this.f384C);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m487p() {
        this.f390f = 1;
        m467a(this.f384C);
        m468a(this.f384C, 8000L);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, R.anim.menu_hide);
        this.f397m.setVisibility(8);
        this.f397m.startAnimation(animationLoadAnimation);
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(this, R.anim.menu_close);
        this.f403s.setImageResource(R.drawable.menu_closed);
        this.f403s.startAnimation(animationLoadAnimation2);
    }

    /* JADX INFO: renamed from: q */
    public final void m488q() {
        this.f390f = 0;
        m467a(this.f384C);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, R.anim.ctrl_hide);
        this.f395k.setVisibility(8);
        this.f395k.startAnimation(animationLoadAnimation);
        this.f396l.setVisibility(8);
        this.f396l.startAnimation(animationLoadAnimation);
    }

    /* JADX INFO: renamed from: r */
    public final void m489r() {
        SurfaceView surfaceViewM302a;
        if (this.f410z) {
            if (!ProxyService.m695c().mo249c()) {
                m481a((DvrStatus) null);
                m494w();
                this.f391g.setBackgroundResource(android.R.color.transparent);
            } else {
                m481a(ProxyService.m695c().mo85y());
                if (m471l() && (surfaceViewM302a = C0157h.m302a(this, this.f391g, new FrameLayout.LayoutParams(-1, -1, 17), null)) != null) {
                    this.f386E = surfaceViewM302a;
                    m485c(C0016e.m133a(this, "is_full_screen", C0009c.m95a().f76b > C0009c.m95a().f77c));
                }
                this.f391g.setBackgroundResource(android.R.color.black);
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public /* synthetic */ void m490s() {
        if (isFinishing()) {
            return;
        }
        this.f391g = (FrameLayout) findViewById(R.id.preview_layout);
        this.f391g.setOnClickListener(this);
        this.f392h = (ImageView) findViewById(R.id.status_iv);
        this.f393i = (ImageView) findViewById(R.id.tag_audio_iv);
        this.f394j = (ImageView) findViewById(R.id.tag_sos_iv);
        this.f410z = true;
        if (C0014c.m121b(this)) {
            if (UpgradeService.f348f != null) {
                UpgradeService.m447d();
            } else {
                C0160b c0160b = C0016e.f90a;
                long j = getSharedPreferences(c0160b.f300a, c0160b.f301b).getLong("check_upgrade_time", 0L);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (Math.abs(jCurrentTimeMillis - j) > 604800000) {
                    Intent intent = new Intent(this, (Class<?>) UpgradeService.class);
                    intent.putExtra("KEY", 1);
                    startService(intent);
                    C0016e.m132a(this, "check_upgrade_time", jCurrentTimeMillis);
                }
            }
        }
        m489r();
    }

    /* JADX INFO: renamed from: t */
    public /* synthetic */ void m491t() {
        if (m471l()) {
            m489r();
        }
    }

    /* JADX INFO: renamed from: u */
    public /* synthetic */ void m492u() {
        int i = this.f390f;
        if (i == 2) {
            m487p();
        } else if (i == 1) {
            m488q();
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m493v() {
        FrameLayout frameLayout = this.f388G;
        if (frameLayout != null) {
            View view = this.f389H;
            if (view != null) {
                frameLayout.removeView(view);
                this.f389H = null;
            }
            this.f388G.setVisibility(8);
            this.f388G.startAnimation(AnimationUtils.loadAnimation(this, R.anim.msg_hide));
            this.f388G = null;
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m494w() {
        this.f386E = null;
        C0157h.m304a(this);
    }

    /* JADX INFO: renamed from: x */
    public final void m495x() {
        m467a(this.f384C);
        m468a(this.f384C, 8000L);
    }

    /* JADX INFO: renamed from: y */
    public void m496y() {
        if (C0014c.m121b(this)) {
            UpgradeService.m435a(this);
            long jCurrentTimeMillis = System.currentTimeMillis();
            C0160b c0160b = C0016e.f90a;
            SharedPreferences.Editor editorEdit = getSharedPreferences(c0160b.f300a, c0160b.f301b).edit();
            editorEdit.putLong("check_upgrade_time", jCurrentTimeMillis);
            editorEdit.apply();
        }
    }

    @Override // p000a.p004b.p006b.p011f.p013o.InterfaceC0096a
    /* JADX INFO: renamed from: e */
    public void mo232e() {
        Toast toast = this.f387F;
        if (toast != null) {
            toast.cancel();
        }
        this.f387F = Toast.makeText(this, R.string.check_upgrade_newest, 0);
        this.f387F.show();
    }

    @Override // p000a.p004b.p006b.p011f.p013o.InterfaceC0096a
    /* JADX INFO: renamed from: g */
    public void mo234g() {
        Toast toast = this.f387F;
        if (toast != null) {
            toast.cancel();
        }
        this.f387F = Toast.makeText(this, R.string.checking_upgrade, 0);
        this.f387F.show();
    }

    @Override // p000a.p004b.p006b.p011f.p013o.InterfaceC0096a
    /* JADX INFO: renamed from: j */
    public void mo237j() {
        Toast toast = this.f387F;
        if (toast != null) {
            toast.cancel();
        }
        this.f387F = Toast.makeText(this, R.string.patch_apk_start, 0);
        this.f387F.show();
        m493v();
    }

    /* JADX INFO: renamed from: a */
    public final void m479a(ViewGroup viewGroup, View view, ViewGroup.LayoutParams layoutParams, int i, int i2) {
        ((ImageView) view.findViewById(R.id.menu_item_iv)).setImageResource(i);
        ((TextView) view.findViewById(R.id.menu_item_tv)).setText(i2);
        view.setLayoutParams(layoutParams);
        viewGroup.addView(view);
        view.setOnClickListener(this);
    }

    /* JADX INFO: renamed from: b */
    public void m484b(boolean z) {
        if (this.f386E != null) {
            if (C0016e.m133a(this, "is_full_screen", C0009c.m95a().f76b > C0009c.m95a().f77c) != z) {
                C0016e.m134b(this, "is_full_screen", z);
                m485c(z);
            }
        }
    }

    @Override // p000a.p004b.p006b.p011f.p013o.InterfaceC0096a
    /* JADX INFO: renamed from: b */
    public void mo229b(int i, int i2) {
        Toast toast = this.f387F;
        if (toast != null) {
            toast.cancel();
            this.f387F = null;
        }
        m478a(R.string.download_apk_ing, i, i2);
    }

    /* JADX INFO: renamed from: a */
    public void m482a(final boolean z) {
        Dialog dialog = this.f385D;
        if (dialog != null) {
            dialog.dismiss();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(getString(R.string.settings_dvr_night_vision));
        sb.append(" (");
        sb.append(getString(z ? R.string.btn_on : R.string.btn_off));
        sb.append(") ");
        this.f385D = new ViewOnClickListenerC0091k(this, 0.5f, 0.0f, sb.toString(), getString(R.string.settings_dvr_will_reboot), R.string.i_know);
        ((ViewOnClickListenerC0091k) this.f385D).f224k = new ViewOnClickListenerC0091k.a() { // from class: a.b.b.f.d
            @Override // p000a.p004b.p006b.p011f.p012n.ViewOnClickListenerC0091k.a
            /* JADX INFO: renamed from: a */
            public final void mo207a(Object obj) {
                ProxyService.m695c().mo41a(z);
            }
        };
        this.f385D.setOnShowListener(this);
        this.f385D.setOnDismissListener(this);
        this.f385D.show();
    }

    @Override // p000a.p004b.p006b.p011f.p013o.InterfaceC0096a
    /* JADX INFO: renamed from: c */
    public void mo230c() {
        Toast toast = this.f387F;
        if (toast != null) {
            toast.cancel();
        }
        this.f387F = Toast.makeText(this, R.string.download_apk_start, 0);
        this.f387F.show();
    }

    @Override // p000a.p004b.p006b.p011f.p013o.InterfaceC0096a
    /* JADX INFO: renamed from: b */
    public void mo228b() {
        Toast toast = this.f387F;
        if (toast != null) {
            toast.cancel();
        }
        this.f387F = Toast.makeText(this, R.string.download_patch_fail, 0);
        this.f387F.show();
        m493v();
    }

    /* JADX INFO: renamed from: a */
    public void m477a(int i) {
        Dialog dialog = this.f385D;
        if (dialog != null) {
            dialog.dismiss();
        }
        this.f385D = new DialogC0088h(this, 0.7f, 0.0f, i);
        this.f385D.setOnShowListener(this);
        this.f385D.setOnDismissListener(this);
        this.f385D.show();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m474a(BaseActivity baseActivity) {
        if (PlayingActivity.class.equals(baseActivity.getClass()) || PlaybackActivity.class.equals(baseActivity.getClass())) {
            try {
                baseActivity.finish();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m481a(DvrStatus dvrStatus) {
        if (this.f410z) {
            int i = R.drawable.unlock;
            boolean z = false;
            if (dvrStatus != null) {
                m466a((View) this.f399o, true);
                if (dvrStatus.m635i()) {
                    ImageView imageView = this.f404t;
                    if (imageView != null) {
                        imageView.setVisibility(dvrStatus.m627e() ? 0 : 8);
                    }
                    m466a(this.f404t, dvrStatus.m627e());
                    if (dvrStatus.m631g()) {
                        this.f394j.setVisibility(dvrStatus.m633h() ? 0 : 8);
                        this.f393i.setVisibility(dvrStatus.m623c() ? 0 : 8);
                        this.f392h.setVisibility(0);
                        this.f392h.setBackgroundResource(R.drawable.light);
                        ((AnimationDrawable) this.f392h.getBackground()).start();
                        m466a((View) this.f400p, true);
                        m466a((View) this.f401q, true);
                        m466a((View) this.f402r, true);
                        ImageView imageView2 = this.f400p;
                        if (imageView2 != null) {
                            imageView2.setImageResource(R.drawable.record_on);
                        }
                        ImageView imageView3 = this.f401q;
                        if (imageView3 != null) {
                            if (dvrStatus.m633h()) {
                                i = R.drawable.lock;
                            }
                            imageView3.setImageResource(i);
                        }
                        m483b(this.f405u, true);
                        m483b(this.f406v, true);
                        m483b(this.f407w, true);
                        return;
                    }
                    if (dvrStatus.m639k()) {
                        this.f394j.setVisibility(8);
                        this.f393i.setVisibility(8);
                        this.f392h.setVisibility(0);
                        this.f392h.setBackgroundResource((dvrStatus.m640l() || dvrStatus.m637j()) ? R.drawable.status_tf_error : R.drawable.light_00);
                        m466a(this.f400p, (dvrStatus.m640l() || dvrStatus.m637j()) ? false : true);
                        m466a(this.f401q, (dvrStatus.m640l() || dvrStatus.m637j()) ? false : true);
                        ImageView imageView4 = this.f402r;
                        if (!dvrStatus.m640l() && !dvrStatus.m637j()) {
                            z = true;
                        }
                        m466a(imageView4, z);
                        ImageView imageView5 = this.f400p;
                        if (imageView5 != null) {
                            imageView5.setImageResource(R.drawable.record_off);
                        }
                        ImageView imageView6 = this.f401q;
                        if (imageView6 != null) {
                            imageView6.setImageResource(R.drawable.unlock);
                        }
                        m483b(this.f405u, !dvrStatus.m637j());
                        m483b(this.f406v, true);
                        m483b(this.f407w, true);
                        return;
                    }
                    this.f394j.setVisibility(8);
                    this.f393i.setVisibility(8);
                    this.f392h.setVisibility(0);
                    this.f392h.setBackgroundResource(R.drawable.status_tf_gone);
                    m466a((View) this.f400p, false);
                    m466a((View) this.f401q, false);
                    m466a((View) this.f402r, false);
                    ImageView imageView7 = this.f400p;
                    if (imageView7 != null) {
                        imageView7.setImageResource(R.drawable.record_off);
                    }
                    ImageView imageView8 = this.f401q;
                    if (imageView8 != null) {
                        imageView8.setImageResource(R.drawable.unlock);
                    }
                    m483b(this.f405u, false);
                    m483b(this.f406v, false);
                    m483b(this.f407w, true);
                    return;
                }
                this.f394j.setVisibility(8);
                this.f393i.setVisibility(8);
                this.f392h.setVisibility(8);
                m466a((View) this.f400p, false);
                m466a((View) this.f401q, false);
                m466a((View) this.f402r, false);
                ImageView imageView9 = this.f400p;
                if (imageView9 != null) {
                    imageView9.setImageResource(R.drawable.record_off);
                }
                ImageView imageView10 = this.f401q;
                if (imageView10 != null) {
                    imageView10.setImageResource(R.drawable.unlock);
                }
                m483b(this.f405u, false);
                m483b(this.f406v, false);
                m483b(this.f407w, false);
                return;
            }
            this.f394j.setVisibility(8);
            this.f393i.setVisibility(8);
            this.f392h.setVisibility(0);
            this.f392h.setBackgroundResource(R.drawable.status_disconnect);
            ImageView imageView11 = this.f404t;
            if (imageView11 != null) {
                imageView11.setVisibility(8);
            }
            m466a((View) this.f404t, false);
            m466a((View) this.f399o, false);
            m466a((View) this.f400p, false);
            m466a((View) this.f401q, false);
            m466a((View) this.f402r, false);
            ImageView imageView12 = this.f400p;
            if (imageView12 != null) {
                imageView12.setImageResource(R.drawable.record_off);
            }
            ImageView imageView13 = this.f401q;
            if (imageView13 != null) {
                imageView13.setImageResource(R.drawable.unlock);
            }
            m483b(this.f405u, false);
            m483b(this.f406v, false);
            m483b(this.f407w, false);
        }
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: a */
    public void mo160a(InterfaceC0105d interfaceC0105d) {
        m489r();
        Dialog dialog = this.f385D;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        String name = this.f385D.getClass().getName();
        if (ViewOnClickListenerC0094n.class.getName().equals(name) || ViewOnClickListenerC0091k.class.getName().equals(name) || DialogC0092l.class.getName().equals(name)) {
            this.f385D.dismiss();
        }
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: a */
    public void mo171a(InterfaceC0105d interfaceC0105d, DvrStatus dvrStatus) {
        Dialog dialog;
        m481a(dvrStatus);
        if (dvrStatus.m639k() || (dialog = this.f385D) == null || !dialog.isShowing()) {
            return;
        }
        String name = this.f385D.getClass().getName();
        if (ViewOnClickListenerC0091k.class.getName().equals(name) || DialogC0092l.class.getName().equals(name)) {
            this.f385D.dismiss();
        }
    }

    @Override // p000a.p004b.p006b.p011f.p013o.InterfaceC0096a
    /* JADX INFO: renamed from: a */
    public void mo226a(UpgradeService.C0184g c0184g) {
        Toast toast = this.f387F;
        if (toast != null) {
            toast.cancel();
            this.f387F = null;
        }
        Dialog dialog = this.f385D;
        if (dialog != null) {
            dialog.dismiss();
        }
        this.f385D = new ViewOnClickListenerC0095o(this, 0.5f, 0.0f, c0184g);
        this.f385D.setOnShowListener(this);
        this.f385D.setOnDismissListener(this);
        this.f385D.show();
        UpgradeService.m436a(this, 60000L);
    }

    @Override // p000a.p004b.p006b.p011f.p013o.InterfaceC0096a
    /* JADX INFO: renamed from: a */
    public void mo227a(String str) {
        Toast toast = this.f387F;
        if (toast != null) {
            toast.cancel();
            this.f387F = null;
        }
        m493v();
    }

    @Override // p000a.p004b.p006b.p011f.p013o.InterfaceC0096a
    /* JADX INFO: renamed from: a */
    public void mo225a(int i, int i2) {
        Toast toast = this.f387F;
        if (toast != null) {
            toast.cancel();
            this.f387F = null;
        }
        m478a(R.string.download_patch_ing, i, i2);
    }

    @Override // p000a.p004b.p006b.p011f.p013o.InterfaceC0096a
    /* JADX INFO: renamed from: a */
    public void mo224a() {
        Toast toast = this.f387F;
        if (toast != null) {
            toast.cancel();
        }
        this.f387F = Toast.makeText(this, R.string.upgrade_fail, 0);
        this.f387F.show();
        m493v();
    }

    /* JADX INFO: renamed from: a */
    public final void m478a(int i, int i2, int i3) {
        if (this.f388G == null) {
            this.f388G = (FrameLayout) findViewById(R.id.msg_layout);
            if (this.f389H == null) {
                this.f389H = LayoutInflater.from(this).inflate(R.layout.msg_upgrade, (ViewGroup) null);
                this.f388G.addView(this.f389H, new FrameLayout.LayoutParams((int) (C0009c.m95a().f76b * 0.6f), -2, 1));
            }
            this.f388G.setVisibility(0);
            this.f388G.startAnimation(AnimationUtils.loadAnimation(this, R.anim.msg_show));
        }
        View view = this.f389H;
        if (view != null) {
            ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.progress_bar);
            progressBar.setMax(i3);
            progressBar.setProgress(i2);
            ((TextView) this.f389H.findViewById(R.id.msg_tv)).setText(getString(i) + " (" + C0010d.m100a(i2) + " / " + C0010d.m100a(i3) + ") ");
        }
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: a */
    public void mo170a(InterfaceC0105d interfaceC0105d, DvrSettings dvrSettings) {
        Dialog dialog = this.f385D;
        if ((dialog instanceof ViewOnClickListenerC0094n) && dialog.isShowing()) {
            ViewOnClickListenerC0094n viewOnClickListenerC0094n = (ViewOnClickListenerC0094n) this.f385D;
            if (viewOnClickListenerC0094n.f247k == null || dvrSettings == null || !dvrSettings.m611l()) {
                return;
            }
            viewOnClickListenerC0094n.f248l = dvrSettings.m585a();
            viewOnClickListenerC0094n.f253q = dvrSettings.m599f();
            viewOnClickListenerC0094n.f258v = dvrSettings.m607j();
            viewOnClickListenerC0094n.f234A = dvrSettings.m594d();
            SeekBar seekBar = viewOnClickListenerC0094n.f252p;
            if (seekBar != null) {
                seekBar.setProgress(viewOnClickListenerC0094n.f248l - viewOnClickListenerC0094n.f250n);
            }
            SeekBar seekBar2 = viewOnClickListenerC0094n.f257u;
            if (seekBar2 != null) {
                seekBar2.setProgress(viewOnClickListenerC0094n.f253q - viewOnClickListenerC0094n.f255s);
            }
            SeekBar seekBar3 = viewOnClickListenerC0094n.f262z;
            if (seekBar3 != null) {
                seekBar3.setProgress(viewOnClickListenerC0094n.f258v - viewOnClickListenerC0094n.f260x);
            }
            SeekBar seekBar4 = viewOnClickListenerC0094n.f237D;
            if (seekBar4 != null) {
                seekBar4.setProgress(viewOnClickListenerC0094n.f234A - viewOnClickListenerC0094n.f235B);
            }
            viewOnClickListenerC0094n.f238E = true;
        }
    }
}
