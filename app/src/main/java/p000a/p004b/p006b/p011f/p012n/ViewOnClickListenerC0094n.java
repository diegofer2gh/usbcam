package p000a.p004b.p006b.p011f.p012n;

import com.die2ff.usbcam.R;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.ToggleButton;
import com.ankai.cardvr.p024ui.MainActivity;
import com.ankai.coredvr.DvrConfig;
import com.ankai.coredvr.DvrSettings;
import com.ankai.coredvr.DvrStatus;
import com.ankai.dvr.service.ProxyService;
import p000a.p004b.p006b.p007c.C0009c;
import p000a.p004b.p006b.p008d.C0016e;
import p000a.p004b.p006b.p008d.C0018g;

/* JADX INFO: renamed from: a.b.b.f.n.n */
/* JADX INFO: compiled from: SettingsDialog.java */
/* JADX INFO: loaded from: classes.dex */
public class ViewOnClickListenerC0094n extends AbstractDialogC0090j implements View.OnClickListener, CompoundButton.OnCheckedChangeListener, RadioGroup.OnCheckedChangeListener, SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: A */
    public int f234A;

    /* JADX INFO: renamed from: B */
    public int f235B;

    /* JADX INFO: renamed from: C */
    public int f236C;

    /* JADX INFO: renamed from: D */
    public SeekBar f237D;

    /* JADX INFO: renamed from: E */
    public boolean f238E;

    /* JADX INFO: renamed from: c */
    public LinearLayout f239c;

    /* JADX INFO: renamed from: d */
    public TextView f240d;

    /* JADX INFO: renamed from: e */
    public TextView f241e;

    /* JADX INFO: renamed from: f */
    public TextView f242f;

    /* JADX INFO: renamed from: g */
    public View f243g;

    /* JADX INFO: renamed from: h */
    public View f244h;

    /* JADX INFO: renamed from: i */
    public View f245i;

    /* JADX INFO: renamed from: j */
    public FrameLayout f246j;

    /* JADX INFO: renamed from: k */
    public View f247k;

    /* JADX INFO: renamed from: l */
    public int f248l;

    /* JADX INFO: renamed from: m */
    public int f249m;

    /* JADX INFO: renamed from: n */
    public int f250n;

    /* JADX INFO: renamed from: o */
    public int f251o;

    /* JADX INFO: renamed from: p */
    public SeekBar f252p;

    /* JADX INFO: renamed from: q */
    public int f253q;

    /* JADX INFO: renamed from: r */
    public int f254r;

    /* JADX INFO: renamed from: s */
    public int f255s;

    /* JADX INFO: renamed from: t */
    public int f256t;

    /* JADX INFO: renamed from: u */
    public SeekBar f257u;

    /* JADX INFO: renamed from: v */
    public int f258v;

    /* JADX INFO: renamed from: w */
    public int f259w;

    /* JADX INFO: renamed from: x */
    public int f260x;

    /* JADX INFO: renamed from: y */
    public int f261y;

    /* JADX INFO: renamed from: z */
    public SeekBar f262z;

    /* JADX INFO: renamed from: a.b.b.f.n.n$a */
    /* JADX INFO: compiled from: SettingsDialog.java */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewOnClickListenerC0094n.this.f238E = true;
        }
    }

    public ViewOnClickListenerC0094n(Context context, float f, float f2) {
        super(context, R.style.dialog_transparent_light, f, f2);
        this.f238E = true;
    }

    @Override // p000a.p004b.p006b.p011f.p012n.AbstractDialogC0090j
    /* JADX INFO: renamed from: a */
    public void mo215a() {
        String strMo61f;
        setContentView(R.layout.dialog_settings);
        this.f239c = (LinearLayout) findViewById(R.id.tab_view);
        this.f246j = (FrameLayout) findViewById(R.id.content_view);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1, 17);
        FrameLayout frameLayout = this.f246j;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.settings_dvr, (ViewGroup) null);
        viewInflate.setLayoutParams(layoutParams);
        frameLayout.addView(viewInflate);
        this.f243g = viewInflate;
        this.f243g.setVisibility(0);
        DvrConfig dvrConfigMo80t = ProxyService.m695c().mo80t();
        DvrSettings dvrSettingsMo76o = ProxyService.m695c().mo76o();
        DvrStatus dvrStatusMo85y = ProxyService.m695c().mo85y();
        if (dvrConfigMo80t != null && dvrConfigMo80t.m582d() && dvrSettingsMo76o != null && dvrSettingsMo76o.m614o()) {
            ToggleButton toggleButton = (ToggleButton) viewInflate.findViewById(R.id.settings_dvr_audio_tb);
            toggleButton.setChecked(dvrConfigMo80t.m579b());
            toggleButton.setOnCheckedChangeListener(this);
            viewInflate.findViewById(R.id.settings_dvr_gps_layout).setVisibility(0);
            ToggleButton toggleButton2 = (ToggleButton) viewInflate.findViewById(R.id.settings_dvr_gps_tb);
            toggleButton2.setChecked(dvrConfigMo80t.m581c());
            toggleButton2.setOnCheckedChangeListener(this);
            viewInflate.findViewById(R.id.settings_dvr_preview_layout).setVisibility(0);
            boolean zM133a = C0016e.m133a(getContext(), "is_full_screen", C0009c.m95a().f76b > C0009c.m95a().f77c);
            ((RadioButton) viewInflate.findViewById(R.id.preview_full_screen_rb)).setChecked(zM133a);
            ((RadioButton) viewInflate.findViewById(R.id.preview_auto_adapt_rb)).setChecked(!zM133a);
            ((RadioGroup) viewInflate.findViewById(R.id.settings_dvr_preview_rg)).setOnCheckedChangeListener(this);
            if (dvrStatusMo85y != null && (dvrStatusMo85y.m619b() == 0 || dvrStatusMo85y.m619b() == 1)) {
                viewInflate.findViewById(R.id.settings_dvr_reverse_layout).setVisibility(0);
                ToggleButton toggleButton3 = (ToggleButton) viewInflate.findViewById(R.id.settings_dvr_reverse_tb);
                toggleButton3.setChecked(dvrSettingsMo76o.m613n());
                toggleButton3.setOnCheckedChangeListener(this);
                viewInflate.findViewById(R.id.settings_dvr_time_layout).setVisibility(0);
                int iM605i = dvrSettingsMo76o.m605i();
                RadioButton radioButton = (RadioButton) viewInflate.findViewById(R.id.time_1_min_rb);
                radioButton.setChecked(iM605i == 1);
                if (dvrStatusMo85y.m619b() == 0) {
                    radioButton.setVisibility(0);
                    viewInflate.findViewById(R.id.time_1_min_block).setVisibility(0);
                }
                ((RadioButton) viewInflate.findViewById(R.id.time_2_min_rb)).setChecked(iM605i == 2);
                ((RadioButton) viewInflate.findViewById(R.id.time_3_min_rb)).setChecked(iM605i == 3);
                RadioButton radioButton2 = (RadioButton) viewInflate.findViewById(R.id.time_5_min_rb);
                radioButton2.setChecked(iM605i == 5);
                if (dvrStatusMo85y.m619b() == 1) {
                    radioButton2.setVisibility(0);
                    viewInflate.findViewById(R.id.time_5_min_block).setVisibility(0);
                }
                ((RadioGroup) viewInflate.findViewById(R.id.settings_dvr_time_rg)).setOnCheckedChangeListener(this);
            }
            if (dvrStatusMo85y != null && dvrStatusMo85y.m619b() == 1) {
                viewInflate.findViewById(R.id.night_vision_layout).setVisibility(0);
                ToggleButton toggleButton4 = (ToggleButton) viewInflate.findViewById(R.id.settings_dvr_night_vision_tb);
                toggleButton4.setChecked(dvrSettingsMo76o.m612m());
                toggleButton4.setOnCheckedChangeListener(this);
            }
            if (dvrStatusMo85y != null && dvrStatusMo85y.m619b() == 0) {
                viewInflate.findViewById(R.id.brightness_bar_layout).setVisibility(0);
                int iM591c = dvrSettingsMo76o.m591c();
                SeekBar seekBar = (SeekBar) viewInflate.findViewById(R.id.brightness_bar);
                seekBar.setMax(100);
                seekBar.setProgress(iM591c);
                seekBar.setOnSeekBarChangeListener(this);
            }
            int iM603h = dvrSettingsMo76o.m603h();
            if (iM603h != -1) {
                viewInflate.findViewById(R.id.settings_dvr_g_sensor_layout).setVisibility(0);
                ((RadioButton) viewInflate.findViewById(R.id.g_sensor_off_rb)).setChecked(iM603h == 0);
                ((RadioButton) viewInflate.findViewById(R.id.g_sensor_high_rb)).setChecked(1 == iM603h);
                ((RadioButton) viewInflate.findViewById(R.id.g_sensor_middle_rb)).setChecked(2 == iM603h);
                ((RadioButton) viewInflate.findViewById(R.id.g_sensor_low_rb)).setChecked(3 == iM603h);
                ((RadioGroup) viewInflate.findViewById(R.id.settings_dvr_g_sensor_sensitivity_rg)).setOnCheckedChangeListener(this);
            }
            if (dvrStatusMo85y != null && dvrStatusMo85y.m619b() == 1 && dvrSettingsMo76o.m611l()) {
                this.f247k = viewInflate.findViewById(R.id.isp_layout);
                this.f247k.setVisibility(0);
                ((TextView) viewInflate.findViewById(R.id.isp_title_tv)).setText("ISP");
                this.f248l = dvrSettingsMo76o.m585a();
                this.f249m = dvrSettingsMo76o.m588b();
                this.f250n = DvrSettings.m583a(this.f249m, 20);
                this.f251o = DvrSettings.m584b(this.f249m, 20);
                int i = this.f248l - this.f250n;
                this.f252p = (SeekBar) viewInflate.findViewById(R.id.isp_bright_bar);
                this.f252p.setMax(40);
                this.f252p.setProgress(i);
                this.f252p.setOnSeekBarChangeListener(this);
                viewInflate.findViewById(R.id.isp_bright_cut_iv).setOnClickListener(this);
                viewInflate.findViewById(R.id.isp_bright_add_iv).setOnClickListener(this);
                this.f253q = dvrSettingsMo76o.m599f();
                this.f254r = dvrSettingsMo76o.m601g();
                this.f255s = DvrSettings.m583a(this.f254r, 20);
                this.f256t = DvrSettings.m584b(this.f254r, 20);
                int i2 = this.f253q - this.f255s;
                this.f257u = (SeekBar) viewInflate.findViewById(R.id.isp_contrast_bar);
                this.f257u.setMax(40);
                this.f257u.setProgress(i2);
                this.f257u.setOnSeekBarChangeListener(this);
                viewInflate.findViewById(R.id.isp_contrast_cut_iv).setOnClickListener(this);
                viewInflate.findViewById(R.id.isp_contrast_add_iv).setOnClickListener(this);
                this.f258v = dvrSettingsMo76o.m607j();
                this.f259w = dvrSettingsMo76o.m609k();
                this.f260x = DvrSettings.m583a(this.f259w, 20);
                this.f261y = DvrSettings.m584b(this.f259w, 20);
                int i3 = this.f258v - this.f260x;
                this.f262z = (SeekBar) viewInflate.findViewById(R.id.isp_saturation_bar);
                this.f262z.setMax(40);
                this.f262z.setProgress(i3);
                this.f262z.setOnSeekBarChangeListener(this);
                viewInflate.findViewById(R.id.isp_saturation_cut_iv).setOnClickListener(this);
                viewInflate.findViewById(R.id.isp_saturation_add_iv).setOnClickListener(this);
                viewInflate.findViewById(R.id.isp_restore_default_btn).setOnClickListener(this);
            }
            if (dvrStatusMo85y != null && dvrStatusMo85y.m619b() == 0 && dvrSettingsMo76o.m611l() && dvrStatusMo85y.m627e() && (strMo61f = ProxyService.m695c().mo61f()) != null && strMo61f.toUpperCase().contains("AHD")) {
                this.f247k = viewInflate.findViewById(R.id.isp_layout);
                this.f247k.setVisibility(0);
                ((TextView) viewInflate.findViewById(R.id.isp_title_tv)).setText("AHD");
                viewInflate.findViewById(R.id.isp_chroma_layout).setVisibility(0);
                this.f248l = dvrSettingsMo76o.m585a();
                this.f249m = dvrSettingsMo76o.m588b();
                this.f250n = 16;
                this.f251o = 117;
                int i4 = this.f248l - this.f250n;
                this.f252p = (SeekBar) viewInflate.findViewById(R.id.isp_bright_bar);
                this.f252p.setMax(101);
                this.f252p.setProgress(i4);
                this.f252p.setOnSeekBarChangeListener(this);
                viewInflate.findViewById(R.id.isp_bright_cut_iv).setOnClickListener(this);
                viewInflate.findViewById(R.id.isp_bright_add_iv).setOnClickListener(this);
                this.f253q = dvrSettingsMo76o.m599f();
                this.f254r = dvrSettingsMo76o.m601g();
                this.f255s = 16;
                this.f256t = 240;
                int i5 = this.f253q - this.f255s;
                this.f257u = (SeekBar) viewInflate.findViewById(R.id.isp_contrast_bar);
                this.f257u.setMax(224);
                this.f257u.setProgress(i5);
                this.f257u.setOnSeekBarChangeListener(this);
                viewInflate.findViewById(R.id.isp_contrast_cut_iv).setOnClickListener(this);
                viewInflate.findViewById(R.id.isp_contrast_add_iv).setOnClickListener(this);
                this.f258v = dvrSettingsMo76o.m607j();
                this.f259w = dvrSettingsMo76o.m609k();
                this.f260x = 80;
                this.f261y = 240;
                int i6 = this.f258v - this.f260x;
                this.f262z = (SeekBar) viewInflate.findViewById(R.id.isp_saturation_bar);
                this.f262z.setMax(160);
                this.f262z.setProgress(i6);
                this.f262z.setOnSeekBarChangeListener(this);
                viewInflate.findViewById(R.id.isp_saturation_cut_iv).setOnClickListener(this);
                viewInflate.findViewById(R.id.isp_saturation_add_iv).setOnClickListener(this);
                this.f234A = dvrSettingsMo76o.m594d();
                dvrSettingsMo76o.m597e();
                this.f235B = 16;
                this.f236C = 240;
                int i7 = this.f234A - this.f235B;
                this.f237D = (SeekBar) viewInflate.findViewById(R.id.isp_chroma_bar);
                this.f237D.setMax(224);
                this.f237D.setProgress(i7);
                this.f237D.setOnSeekBarChangeListener(this);
                viewInflate.findViewById(R.id.isp_chroma_cut_iv).setOnClickListener(this);
                viewInflate.findViewById(R.id.isp_chroma_add_iv).setOnClickListener(this);
                viewInflate.findViewById(R.id.isp_restore_default_btn).setOnClickListener(this);
            }
        }
        if (this.f241e == null && this.f242f == null) {
            return;
        }
        this.f239c.setVisibility(0);
        this.f240d = (TextView) this.f239c.findViewById(R.id.tab_dvr);
        this.f240d.setBackgroundResource(R.color.tab_view_color);
        this.f240d.setOnClickListener(this);
    }

    /* JADX INFO: renamed from: c */
    public final void m222c() {
        View view = this.f247k;
        if (view != null) {
            this.f238E = false;
            view.postDelayed(new a(), 500L);
        }
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        switch (compoundButton.getId()) {
            case R.id.settings_dvr_audio_tb /* 2131034226 */:
                if (!z) {
                    ProxyService.m695c().mo69j();
                } else {
                    ProxyService.m695c().mo71k();
                }
                break;
            case R.id.settings_dvr_gps_tb /* 2131034231 */:
                if (!z) {
                    ProxyService.m695c().mo77p();
                } else {
                    ProxyService.m695c().mo65h();
                }
                break;
            case R.id.settings_dvr_night_vision_tb /* 2131034232 */:
                MainActivity mainActivity = (MainActivity) C0018g.m147c().m153b(MainActivity.class);
                if (mainActivity != null && !mainActivity.isFinishing()) {
                    mainActivity.m482a(z);
                    break;
                }
                break;
            case R.id.settings_dvr_notification_tb /* 2131034234 */:
                C0018g.m147c().m148a(z ? 7 : 8, 0L);
                break;
            case R.id.settings_dvr_reverse_tb /* 2131034239 */:
                ProxyService.m695c().mo49b(z);
                break;
            case R.id.settings_dvr_snapshot_sound_tb /* 2131034241 */:
                C0016e.m134b(getContext(), "is_snapshot_sound", z);
                break;
            case R.id.settings_dvr_window_tb /* 2131034246 */:
                C0016e.m134b(getContext(), "is_window", z);
                break;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.isp_bright_add_iv /* 2131034152 */:
                int i = this.f248l + 1;
                if (i >= this.f250n && i <= this.f251o && this.f238E) {
                    ProxyService.m695c().mo68i(i);
                    m222c();
                    break;
                }
                break;
            case R.id.isp_bright_cut_iv /* 2131034154 */:
                int i2 = this.f248l - 1;
                if (i2 >= this.f250n && i2 <= this.f251o && this.f238E) {
                    ProxyService.m695c().mo68i(i2);
                    m222c();
                    break;
                }
                break;
            case R.id.isp_chroma_add_iv /* 2131034156 */:
                int i3 = this.f234A + 1;
                if (i3 >= this.f235B && i3 <= this.f236C && this.f238E) {
                    ProxyService.m695c().mo62f(i3);
                    m222c();
                    break;
                }
                break;
            case R.id.isp_chroma_cut_iv /* 2131034158 */:
                int i4 = this.f234A - 1;
                if (i4 >= this.f235B && i4 <= this.f236C && this.f238E) {
                    ProxyService.m695c().mo62f(i4);
                    m222c();
                    break;
                }
                break;
            case R.id.isp_contrast_add_iv /* 2131034161 */:
                int i5 = this.f253q + 1;
                if (i5 >= this.f255s && i5 <= this.f256t && this.f238E) {
                    ProxyService.m695c().mo72k(i5);
                    m222c();
                    break;
                }
                break;
            case R.id.isp_contrast_cut_iv /* 2131034163 */:
                int i6 = this.f253q - 1;
                if (i6 >= this.f255s && i6 <= this.f256t && this.f238E) {
                    ProxyService.m695c().mo72k(i6);
                    m222c();
                    break;
                }
                break;
            case R.id.isp_restore_default_btn /* 2131034166 */:
                if (this.f238E) {
                    ProxyService.m695c().mo84x();
                    m222c();
                }
                break;
            case R.id.isp_saturation_add_iv /* 2131034167 */:
                int i7 = this.f258v + 1;
                if (i7 >= this.f260x && i7 <= this.f261y && this.f238E) {
                    ProxyService.m695c().mo33a(i7);
                    m222c();
                    break;
                }
                break;
            case R.id.isp_saturation_cut_iv /* 2131034169 */:
                int i8 = this.f258v - 1;
                if (i8 >= this.f260x && i8 <= this.f261y && this.f238E) {
                    ProxyService.m695c().mo33a(i8);
                    m222c();
                    break;
                }
                break;
            case R.id.settings_adas_adjust_layout /* 2131034203 */:
                dismiss();
                MainActivity mainActivity = (MainActivity) C0018g.m147c().m153b(MainActivity.class);
                if (mainActivity != null && !mainActivity.isFinishing()) {
                    mainActivity.m486o();
                    break;
                }
                break;
            case R.id.tab_adas /* 2131034254 */:
                TextView textView = this.f240d;
                if (textView != null) {
                    textView.setBackgroundResource(android.R.color.transparent);
                }
                View view2 = this.f243g;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                TextView textView2 = this.f241e;
                if (textView2 != null) {
                    textView2.setBackgroundResource(R.color.tab_view_color);
                }
                View view3 = this.f244h;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                TextView textView3 = this.f242f;
                if (textView3 != null) {
                    textView3.setBackgroundResource(android.R.color.transparent);
                }
                View view4 = this.f245i;
                if (view4 != null) {
                    view4.setVisibility(8);
                }
                break;
            case R.id.tab_dvr /* 2131034255 */:
                TextView textView4 = this.f240d;
                if (textView4 != null) {
                    textView4.setBackgroundResource(R.color.tab_view_color);
                }
                View view5 = this.f243g;
                if (view5 != null) {
                    view5.setVisibility(0);
                }
                TextView textView5 = this.f241e;
                if (textView5 != null) {
                    textView5.setBackgroundResource(android.R.color.transparent);
                }
                View view6 = this.f244h;
                if (view6 != null) {
                    view6.setVisibility(8);
                }
                TextView textView6 = this.f242f;
                if (textView6 != null) {
                    textView6.setBackgroundResource(android.R.color.transparent);
                }
                View view7 = this.f245i;
                if (view7 != null) {
                    view7.setVisibility(8);
                }
                break;
            case R.id.tab_others /* 2131034256 */:
                TextView textView7 = this.f240d;
                if (textView7 != null) {
                    textView7.setBackgroundResource(android.R.color.transparent);
                }
                View view8 = this.f243g;
                if (view8 != null) {
                    view8.setVisibility(8);
                }
                TextView textView8 = this.f241e;
                if (textView8 != null) {
                    textView8.setBackgroundResource(android.R.color.transparent);
                }
                View view9 = this.f244h;
                if (view9 != null) {
                    view9.setVisibility(8);
                }
                TextView textView9 = this.f242f;
                if (textView9 != null) {
                    textView9.setBackgroundResource(R.color.tab_view_color);
                }
                View view10 = this.f245i;
                if (view10 != null) {
                    view10.setVisibility(0);
                }
                break;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0004. Please report as an issue. */
    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        switch (seekBar.getId()) {
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        switch (seekBar.getId()) {
            case R.id.brightness_bar /* 2131034122 */:
                ProxyService.m695c().mo46b(seekBar.getProgress());
                break;
            case R.id.isp_bright_bar /* 2131034153 */:
                int progress = seekBar.getProgress() + this.f250n;
                if (progress <= this.f251o && this.f238E) {
                    ProxyService.m695c().mo68i(progress);
                    m222c();
                    break;
                }
                break;
            case R.id.isp_chroma_bar /* 2131034157 */:
                int progress2 = seekBar.getProgress() + this.f235B;
                if (progress2 <= this.f236C && this.f238E) {
                    ProxyService.m695c().mo62f(progress2);
                    m222c();
                    break;
                }
                break;
            case R.id.isp_contrast_bar /* 2131034162 */:
                int progress3 = seekBar.getProgress() + this.f255s;
                if (progress3 <= this.f256t && this.f238E) {
                    ProxyService.m695c().mo72k(progress3);
                    m222c();
                    break;
                }
                break;
            case R.id.isp_saturation_bar /* 2131034168 */:
                int progress4 = seekBar.getProgress() + this.f260x;
                if (progress4 <= this.f261y && this.f238E) {
                    ProxyService.m695c().mo33a(progress4);
                    m222c();
                    break;
                }
                break;
        }
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i) {
        MainActivity mainActivity;
        switch (radioGroup.getId()) {
            case R.id.settings_dvr_g_sensor_sensitivity_rg /* 2131034228 */:
                if (R.id.g_sensor_off_rb == i) {
                    ProxyService.m695c().mo56d(0);
                } else if (R.id.g_sensor_high_rb == i) {
                    ProxyService.m695c().mo56d(1);
                } else if (R.id.g_sensor_middle_rb == i) {
                    ProxyService.m695c().mo56d(2);
                } else if (R.id.g_sensor_low_rb == i) {
                    ProxyService.m695c().mo56d(3);
                }
                break;
            case R.id.settings_dvr_preview_rg /* 2131034236 */:
                if (R.id.preview_full_screen_rb == i) {
                    MainActivity mainActivity2 = (MainActivity) C0018g.m147c().m153b(MainActivity.class);
                    if (mainActivity2 != null && !mainActivity2.isFinishing()) {
                        mainActivity2.m484b(true);
                        break;
                    }
                } else if (R.id.preview_auto_adapt_rb == i && (mainActivity = (MainActivity) C0018g.m147c().m153b(MainActivity.class)) != null && !mainActivity.isFinishing()) {
                    mainActivity.m484b(false);
                    break;
                }
                break;
            case R.id.settings_dvr_time_rg /* 2131034243 */:
                if (R.id.time_1_min_rb == i) {
                    ProxyService.m695c().mo66h(1);
                } else if (R.id.time_2_min_rb == i) {
                    ProxyService.m695c().mo66h(2);
                } else if (R.id.time_3_min_rb == i) {
                    ProxyService.m695c().mo66h(3);
                } else if (R.id.time_5_min_rb == i) {
                    ProxyService.m695c().mo66h(5);
                }
                break;
        }
    }
}
