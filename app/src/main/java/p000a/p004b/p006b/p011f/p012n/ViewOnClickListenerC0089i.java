package p000a.p004b.p006b.p011f.p012n;

import com.die2ff.usbcam.R;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.ankai.cardvr.p024ui.MainActivity;
import com.ankai.dvr.service.ProxyService;
import com.die2ff.usbcam.report.DiagnosticsDialog;
import com.die2ff.usbcam.update.UpdateManager;
import p000a.p004b.p006b.p007c.C0010d;
import p000a.p004b.p006b.p008d.C0014c;
import p000a.p004b.p006b.p008d.C0018g;

/* JADX INFO: renamed from: a.b.b.f.n.i */
/* JADX INFO: compiled from: AboutDialog.java */
/* JADX INFO: loaded from: classes.dex */
public class ViewOnClickListenerC0089i extends AbstractDialogC0090j implements View.OnClickListener {

    /* JADX INFO: renamed from: c */
    public Toast f209c;

    /* JADX INFO: renamed from: d */
    public int f210d;

    /* JADX INFO: renamed from: e */
    public int f211e;

    /* JADX INFO: renamed from: f */
    public Runnable f212f;

    /* JADX INFO: renamed from: a.b.b.f.n.i$a */
    /* JADX INFO: compiled from: AboutDialog.java */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewOnClickListenerC0089i viewOnClickListenerC0089i = ViewOnClickListenerC0089i.this;
            viewOnClickListenerC0089i.f210d = 0;
            viewOnClickListenerC0089i.f211e = 0;
        }
    }

    public ViewOnClickListenerC0089i(Context context, float f, float f2) {
        super(context, f, f2);
        this.f212f = new a();
    }

    @Override // p000a.p004b.p006b.p011f.p012n.AbstractDialogC0090j
    @SuppressLint({"SetTextI18n"})
    /* JADX INFO: renamed from: a */
    public void mo215a() {
        setContentView(R.layout.dialog_about);
        View viewFindViewById = findViewById(R.id.ic_launcher_iv);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        int i = this.f215b;
        layoutParams.width = i / 4;
        layoutParams.height = i / 4;
        viewFindViewById.setLayoutParams(layoutParams);
        ((TextView) findViewById(R.id.app_version_tv)).setText(C0010d.m109b(getContext()) + "_20201026_142346");
        String strMo61f = ProxyService.m695c().mo61f();
        String str = "";
        if (strMo61f != null) {
            String[] strArrSplit = strMo61f.split("\n");
            if (strArrSplit.length == 1) {
                strMo61f = strArrSplit[0];
            } else if (strArrSplit.length == 2) {
                strMo61f = strArrSplit[0];
                str = strArrSplit[1];
            }
        } else {
            strMo61f = "";
        }
        ((TextView) findViewById(R.id.fw_version_tv)).setText(strMo61f);
        if (!TextUtils.isEmpty(str)) {
            findViewById(R.id.isp_version_label).setVisibility(0);
            findViewById(R.id.isp_version_tv).setVisibility(0);
            ((TextView) findViewById(R.id.isp_version_tv)).setText(str);
        }
        findViewById(R.id.about_check_version_btn).setOnClickListener(this);
        findViewById(R.id.about_report_issue_btn).setOnClickListener(this);
        findViewById(R.id.about_back_btn).setOnClickListener(this);
        findViewById(R.id.abc_0).setOnClickListener(this);
        findViewById(R.id.abc_1).setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.abc_0 /* 2131034112 */:
                view.removeCallbacks(this.f212f);
                this.f211e = 0;
                int i = this.f210d;
                this.f210d = i + 1;
                if (i <= 5) {
                    view.postDelayed(this.f212f, 2500L);
                    break;
                } else {
                    MainActivity mainActivity = (MainActivity) C0018g.m147c().m153b(MainActivity.class);
                    if (mainActivity != null && !mainActivity.isFinishing()) {
                        mainActivity.m477a(0);
                        break;
                    }
                }
                break;
            case R.id.abc_1 /* 2131034113 */:
                view.removeCallbacks(this.f212f);
                this.f210d = 0;
                int i2 = this.f211e;
                this.f211e = i2 + 1;
                if (i2 <= 5) {
                    view.postDelayed(this.f212f, 2500L);
                    break;
                } else {
                    MainActivity mainActivity2 = (MainActivity) C0018g.m147c().m153b(MainActivity.class);
                    if (mainActivity2 != null && !mainActivity2.isFinishing()) {
                        mainActivity2.m477a(1);
                        break;
                    }
                }
                break;
            case R.id.about_back_btn /* 2131034114 */:
                dismiss();
                break;
            case R.id.about_check_version_btn /* 2131034115 */:
                if (!C0014c.m121b(getContext())) {
                    Toast toast = this.f209c;
                    if (toast != null) {
                        toast.cancel();
                    }
                    this.f209c = Toast.makeText(getContext(), R.string.network_unavailable, 0);
                    this.f209c.show();
                } else {
                    dismiss();
                    // This fork updates itself from its own GitHub releases; the vendor's
                    // original UpgradeService pointed at a server that no longer exists.
                    UpdateManager.get(getContext()).checkNow(getContext(), true);
                }
                break;
            case R.id.about_report_issue_btn /* 2131034115 */:
                dismiss();
                // getContext() is this Dialog's ContextThemeWrapper, not the Activity, so
                // casting it here threw ClassCastException and killed the app. The screen
                // only needs a Context and unwraps the Activity itself when it needs one.
                DiagnosticsDialog.show(getContext());
                break;
        }
    }
}
