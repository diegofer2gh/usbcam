package p000a.p004b.p006b.p011f.p012n;

import com.die2ff.usbcam.R;
import android.content.Context;
import android.widget.ProgressBar;
import android.widget.TextView;

/* JADX INFO: renamed from: a.b.b.f.n.m */
/* JADX INFO: compiled from: ProgressDialog.java */
/* JADX INFO: loaded from: classes.dex */
public class DialogC0093m extends AbstractDialogC0090j {

    /* JADX INFO: renamed from: c */
    public int f229c;

    /* JADX INFO: renamed from: d */
    public String f230d;

    /* JADX INFO: renamed from: e */
    public ProgressBar f231e;

    /* JADX INFO: renamed from: f */
    public TextView f232f;

    /* JADX INFO: renamed from: g */
    public TextView f233g;

    public DialogC0093m(Context context, String str) {
        super(context, 0, 0);
        this.f230d = str;
    }

    @Override // p000a.p004b.p006b.p011f.p012n.AbstractDialogC0090j
    /* JADX INFO: renamed from: a */
    public void mo215a() {
        setContentView(R.layout.diloag_progress);
        this.f231e = (ProgressBar) findViewById(R.id.progress_bar);
        this.f232f = (TextView) findViewById(R.id.msg_tv);
        String str = this.f230d;
        if (str != null) {
            this.f232f.setText(str);
        } else {
            int i = this.f229c;
            if (i != 0) {
                this.f232f.setText(i);
            }
        }
        this.f233g = (TextView) findViewById(R.id.progress_tv);
    }

    @Override // p000a.p004b.p006b.p011f.p012n.AbstractDialogC0090j
    /* JADX INFO: renamed from: b */
    public void mo218b() {
        getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        setCancelable(false);
    }
}
