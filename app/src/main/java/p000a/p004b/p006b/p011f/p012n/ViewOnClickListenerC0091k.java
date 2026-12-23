package p000a.p004b.p006b.p011f.p012n;

import com.die2ff.usbcam.R;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;

/* JADX INFO: renamed from: a.b.b.f.n.k */
/* JADX INFO: compiled from: ConfirmDialog.java */
/* JADX INFO: loaded from: classes.dex */
public class ViewOnClickListenerC0091k extends AbstractDialogC0090j implements View.OnClickListener {

    /* JADX INFO: renamed from: c */
    public int f216c;

    /* JADX INFO: renamed from: d */
    public int f217d;

    /* JADX INFO: renamed from: e */
    public int f218e;

    /* JADX INFO: renamed from: f */
    public Button f219f;

    /* JADX INFO: renamed from: g */
    public Button f220g;

    /* JADX INFO: renamed from: h */
    public String f221h;

    /* JADX INFO: renamed from: i */
    public String f222i;

    /* JADX INFO: renamed from: j */
    public Object f223j;

    /* JADX INFO: renamed from: k */
    public a f224k;

    /* JADX INFO: renamed from: a.b.b.f.n.k$a */
    /* JADX INFO: compiled from: ConfirmDialog.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo207a(Object obj);
    }

    public ViewOnClickListenerC0091k(Context context, float f, float f2, int i, int i2, int i3) {
        super(context, f, f2);
        this.f216c = i;
        this.f217d = i2;
        this.f218e = i3;
    }

    @Override // p000a.p004b.p006b.p011f.p012n.AbstractDialogC0090j
    /* JADX INFO: renamed from: a */
    public void mo215a() {
        setContentView(R.layout.dialog_confirm);
        this.f219f = (Button) findViewById(R.id.btn_ok);
        this.f219f.setOnClickListener(this);
        this.f220g = (Button) findViewById(R.id.btn_cancel);
        this.f220g.setOnClickListener(this);
        if (this.f216c != 0) {
            ((TextView) findViewById(R.id.title_tv)).setText(this.f216c);
        }
        if (this.f217d != 0) {
            ((TextView) findViewById(R.id.msg_tv)).setText(this.f217d);
        }
        if (this.f221h != null) {
            ((TextView) findViewById(R.id.title_tv)).setText(this.f221h);
        }
        if (this.f222i != null) {
            ((TextView) findViewById(R.id.msg_tv)).setText(this.f222i);
        }
        if (this.f218e != 0) {
            this.f219f.setEnabled(false);
            CheckBox checkBox = (CheckBox) findViewById(R.id.cb);
            checkBox.setText(this.f218e);
            checkBox.setVisibility(0);
            checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: a.b.b.f.n.e
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    ViewOnClickListenerC0091k.this.m220a(compoundButton, z);
                }
            });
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
        dismiss();
        a aVar = this.f224k;
        if (aVar != null) {
            aVar.mo207a(this.f223j);
        }
    }

    public ViewOnClickListenerC0091k(Context context, float f, float f2, String str, String str2, int i) {
        super(context, f, f2);
        this.f221h = str;
        this.f222i = str2;
        this.f218e = i;
    }

    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m220a(CompoundButton compoundButton, boolean z) {
        this.f219f.setEnabled(z);
    }

    /* JADX INFO: renamed from: a */
    public void m219a(a aVar) {
        this.f224k = aVar;
    }
}
