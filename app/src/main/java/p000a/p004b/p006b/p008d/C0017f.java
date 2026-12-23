package p000a.p004b.p006b.p008d;

import com.die2ff.usbcam.R;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import com.ankai.cardvr.p024ui.BaseActivity;
import java.util.HashMap;
import p000a.p001a.p002a.p003a.C0000a;
import p000a.p004b.p006b.p011f.p012n.AbstractDialogC0090j;
import p000a.p004b.p006b.p011f.p012n.DialogC0092l;
import p000a.p004b.p006b.p011f.p012n.DialogC0093m;

/* JADX INFO: renamed from: a.b.b.d.f */
/* JADX INFO: compiled from: UiFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class C0017f {

    /* JADX INFO: renamed from: b */
    public static C0017f f92b;

    /* JADX INFO: renamed from: c */
    public static Toast f93c;

    /* JADX INFO: renamed from: a */
    public static final Object f91a = C0017f.class;

    /* JADX INFO: renamed from: d */
    public static HashMap<BaseActivity, AbstractDialogC0090j> f94d = new HashMap<>();

    /* JADX INFO: renamed from: e */
    public static HashMap<BaseActivity, AbstractDialogC0090j> f95e = new HashMap<>();

    /* JADX INFO: renamed from: b */
    public static C0017f m135b() {
        if (f92b == null) {
            synchronized (f91a) {
                if (f92b == null) {
                    f92b = new C0017f();
                }
            }
        }
        return f92b;
    }

    /* JADX INFO: renamed from: a */
    public void m139a(Context context, int i, int i2) {
        m138a();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bubble_toast, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.toast_tv)).setText(i);
        f93c = new Toast(context);
        f93c.setView(viewInflate);
        f93c.setGravity(17, -25, 0);
        f93c.setDuration(i2);
        f93c.show();
    }

    /* JADX INFO: renamed from: c */
    public void m145c(BaseActivity baseActivity, String str) {
        TextView textView;
        DialogC0092l dialogC0092l = (DialogC0092l) f94d.get(baseActivity);
        if (dialogC0092l == null || !dialogC0092l.isShowing() || (textView = dialogC0092l.f227e) == null) {
            return;
        }
        textView.setText(str);
    }

    /* JADX INFO: renamed from: b */
    public AbstractDialogC0090j m143b(BaseActivity baseActivity, String str) {
        DialogC0093m dialogC0093m = new DialogC0093m(baseActivity, str);
        f95e.put(baseActivity, dialogC0093m);
        dialogC0093m.show();
        return dialogC0093m;
    }

    /* JADX INFO: renamed from: a */
    public void m140a(Context context, String str, int i) {
        m138a();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bubble_toast, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.toast_tv)).setText(str);
        f93c = new Toast(context);
        f93c.setView(viewInflate);
        f93c.setGravity(17, -25, 0);
        f93c.setDuration(i);
        f93c.show();
    }

    /* JADX INFO: renamed from: b */
    public void m144b(BaseActivity baseActivity) {
        DialogC0093m dialogC0093m = (DialogC0093m) f95e.get(baseActivity);
        if (dialogC0093m == null || !dialogC0093m.isShowing()) {
            return;
        }
        dialogC0093m.dismiss();
    }

    /* JADX INFO: renamed from: a */
    public void m138a() {
        Toast toast = f93c;
        if (toast != null) {
            toast.cancel();
            f93c = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public AbstractDialogC0090j m136a(BaseActivity baseActivity, int i) {
        DialogC0092l dialogC0092l = new DialogC0092l(baseActivity, i);
        f94d.put(baseActivity, dialogC0092l);
        dialogC0092l.show();
        return dialogC0092l;
    }

    /* JADX INFO: renamed from: a */
    public AbstractDialogC0090j m137a(BaseActivity baseActivity, String str) {
        DialogC0092l dialogC0092l = new DialogC0092l(baseActivity, str);
        f94d.put(baseActivity, dialogC0092l);
        dialogC0092l.show();
        return dialogC0092l;
    }

    /* JADX INFO: renamed from: a */
    public void m141a(BaseActivity baseActivity) {
        DialogC0092l dialogC0092l = (DialogC0092l) f94d.get(baseActivity);
        if (dialogC0092l == null || !dialogC0092l.isShowing()) {
            return;
        }
        dialogC0092l.dismiss();
    }

    /* JADX INFO: renamed from: a */
    public void m142a(BaseActivity baseActivity, int i, int i2, boolean z) {
        ProgressBar progressBar;
        DialogC0093m dialogC0093m = (DialogC0093m) f95e.get(baseActivity);
        if (dialogC0093m == null || !dialogC0093m.isShowing() || (progressBar = dialogC0093m.f231e) == null) {
            return;
        }
        progressBar.setMax(i2);
        dialogC0093m.f231e.setProgress(i);
        if (z) {
            TextView textView = dialogC0093m.f233g;
            StringBuilder sbM0a = C0000a.m0a("( ");
            sbM0a.append(String.format("%.2f", Float.valueOf((i * 1.0f) / i2)));
            sbM0a.append("% )");
            textView.setText(sbM0a.toString());
            return;
        }
        dialogC0093m.f233g.setText("( " + i + " / " + i2 + " )");
    }
}
