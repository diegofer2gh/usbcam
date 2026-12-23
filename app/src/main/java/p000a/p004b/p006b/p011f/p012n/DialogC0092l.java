package p000a.p004b.p006b.p011f.p012n;

import com.die2ff.usbcam.R;
import android.content.Context;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: renamed from: a.b.b.f.n.l */
/* JADX INFO: compiled from: LoadingDialog.java */
/* JADX INFO: loaded from: classes.dex */
public class DialogC0092l extends AbstractDialogC0090j {

    /* JADX INFO: renamed from: c */
    public int f225c;

    /* JADX INFO: renamed from: d */
    public String f226d;

    /* JADX INFO: renamed from: e */
    public TextView f227e;

    /* JADX INFO: renamed from: f */
    public Button f228f;

    /* JADX INFO: renamed from: a.b.b.f.n.l$a */
    /* JADX INFO: compiled from: LoadingDialog.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo208a();
    }

    public DialogC0092l(Context context, int i) {
        super(context, 0, 0);
        this.f225c = i;
    }

    @Override // p000a.p004b.p006b.p011f.p012n.AbstractDialogC0090j
    /* JADX INFO: renamed from: a */
    public void mo215a() {
        setContentView(R.layout.dialog_loading);
        ((ImageView) findViewById(R.id.loading_iv)).startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.rotate_loading));
        this.f227e = (TextView) findViewById(R.id.msg_tv);
        String str = this.f226d;
        if (str != null) {
            this.f227e.setText(str);
        } else {
            int i = this.f225c;
            if (i != 0) {
                this.f227e.setText(i);
            }
        }
        this.f228f = (Button) findViewById(R.id.cancel_btn);
    }

    @Override // p000a.p004b.p006b.p011f.p012n.AbstractDialogC0090j
    /* JADX INFO: renamed from: b */
    public void mo218b() {
        getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        setCancelable(false);
    }

    public DialogC0092l(Context context, String str) {
        super(context, 0, 0);
        this.f226d = str;
    }
}
