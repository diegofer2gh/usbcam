package p000a.p004b.p006b.p011f.p012n;

import com.die2ff.usbcam.R;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ankai.cardvr.service.UpgradeService;
import java.io.File;
import p000a.p001a.p002a.p003a.C0000a;
import p000a.p004b.p006b.p007c.C0010d;
import p000a.p004b.p006b.p008d.C0014c;

/* JADX INFO: renamed from: a.b.b.f.n.o */
/* JADX INFO: compiled from: UpgradeDialog.java */
/* JADX INFO: loaded from: classes.dex */
public class ViewOnClickListenerC0095o extends AbstractDialogC0090j implements View.OnClickListener {

    /* JADX INFO: renamed from: c */
    public UpgradeService.C0184g f264c;

    /* JADX INFO: renamed from: d */
    public String f265d;

    /* JADX INFO: renamed from: e */
    public Button f266e;

    /* JADX INFO: renamed from: f */
    public Button f267f;

    public ViewOnClickListenerC0095o(Context context, float f, float f2, UpgradeService.C0184g c0184g) {
        super(context, f, f2);
        this.f264c = c0184g;
    }

    @Override // p000a.p004b.p006b.p011f.p012n.AbstractDialogC0090j
    @SuppressLint({"SetTextI18n"})
    /* JADX INFO: renamed from: a */
    public void mo215a() {
        setContentView(R.layout.dialog_upgrade);
        this.f266e = (Button) findViewById(R.id.btn_ok);
        this.f266e.setOnClickListener(this);
        this.f267f = (Button) findViewById(R.id.btn_cancel);
        this.f267f.setOnClickListener(this);
        ((TextView) findViewById(R.id.title_tv)).setText(getContext().getPackageName().equals(this.f264c.f365e) ? getContext().getString(R.string.find_upgrade) + " - " + this.f264c.f364d + " (" + C0010d.m100a(this.f264c.f369i) + ") " : getContext().getString(R.string.app_ar) + " - " + this.f264c.f364d + " (" + C0010d.m100a(this.f264c.f369i) + ") ");
        File file = new File(C0010d.m98a(), this.f264c.f367g);
        if (file.exists() && TextUtils.equals(C0010d.m102a(file), this.f264c.f368h)) {
            this.f266e.setText(R.string.install_upgrade);
            this.f265d = file.getAbsolutePath();
        } else {
            this.f266e.setTag(false);
            this.f266e.setText(R.string.download_apk);
            if (this.f264c.f370j != null && C0010d.m113c(getContext(), "bs")) {
                CheckBox checkBox = (CheckBox) findViewById(R.id.cb);
                StringBuilder sbM0a = C0000a.m0a(" ");
                sbM0a.append(getContext().getString(R.string.patch_file));
                sbM0a.append(" (");
                sbM0a.append(C0010d.m100a(this.f264c.f370j.f375d));
                sbM0a.append(") ");
                checkBox.setText(sbM0a.toString());
                checkBox.setVisibility(0);
                checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: a.b.b.f.n.g
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        ViewOnClickListenerC0095o.this.m223a(compoundButton, z);
                    }
                });
                checkBox.setChecked(true);
            }
        }
        if (this.f264c.f371k != null) {
            LinearLayout linearLayout = (LinearLayout) findViewById(R.id.layout);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            for (String str : this.f264c.f371k) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.dialog_upgrade_item, (ViewGroup) null);
                ((TextView) viewInflate.findViewById(R.id.msg_tv)).setText(str);
                linearLayout.addView(viewInflate, layoutParams);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.btn_cancel) {
            dismiss();
            return;
        }
        if (id != R.id.btn_ok) {
            return;
        }
        if (this.f265d != null) {
            C0014c.m119a(getContext(), this.f265d);
        } else if (getContext().getPackageName().equals(this.f264c.f365e)) {
            Boolean bool = (Boolean) view.getTag();
            if (bool == null || !bool.booleanValue()) {
                Context context = getContext();
                UpgradeService.f348f = this.f264c;
                Intent intent = new Intent(context, (Class<?>) UpgradeService.class);
                intent.putExtra("KEY", 3);
                context.startService(intent);
            } else {
                Context context2 = getContext();
                UpgradeService.f348f = this.f264c;
                Intent intent2 = new Intent(context2, (Class<?>) UpgradeService.class);
                intent2.putExtra("KEY", 4);
                context2.startService(intent2);
            }
        } else {
            Context context3 = getContext();
            UpgradeService.f348f = this.f264c;
            Intent intent3 = new Intent(context3, (Class<?>) UpgradeService.class);
            intent3.putExtra("KEY", 6);
            context3.startService(intent3);
        }
        dismiss();
    }

    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m223a(CompoundButton compoundButton, boolean z) {
        this.f266e.setTag(Boolean.valueOf(z));
        this.f266e.setText(z ? R.string.download_patch : R.string.download_apk);
    }
}
