package p000a.p004b.p006b.p011f.p012n;

import com.die2ff.usbcam.R;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.WindowManager;
import p000a.p004b.p006b.p007c.C0009c;

/* JADX INFO: renamed from: a.b.b.f.n.j */
/* JADX INFO: compiled from: BaseDialog.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractDialogC0090j extends Dialog {

    /* JADX INFO: renamed from: a */
    public int f214a;

    /* JADX INFO: renamed from: b */
    public int f215b;

    public AbstractDialogC0090j(Context context, int i, float f, float f2) {
        super(context, i);
        this.f214a = ((int) (C0009c.m95a().f76b * f)) + 64;
        if (f2 == 0.0f) {
            this.f215b = (int) (((C0009c.m95a().f76b * f) * 9.0f) / 16.0f);
        } else {
            this.f215b = (int) (C0009c.m95a().f77c * f2);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo215a();

    /* JADX INFO: renamed from: b */
    public void mo218b() {
        getWindow().setBackgroundDrawableResource(R.drawable.bubble_bg);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        mo215a();
        if (this.f214a > 0 && this.f215b > 0) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.width = this.f214a;
            attributes.height = this.f215b;
            getWindow().setAttributes(attributes);
        }
        mo218b();
    }

    public AbstractDialogC0090j(Context context, int i, int i2) {
        super(context, R.style.dialog_transparent);
        this.f214a = i;
        this.f215b = i2;
    }

    public AbstractDialogC0090j(Context context, float f, float f2) {
        super(context, R.style.dialog_transparent);
        this.f214a = ((int) (C0009c.m95a().f76b * f)) + 64;
        if (f2 == 0.0f) {
            this.f215b = (int) (((C0009c.m95a().f76b * f) * 9.0f) / 16.0f);
        } else {
            this.f215b = (int) (C0009c.m95a().f77c * f2);
        }
    }
}
