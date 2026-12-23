package p000a.p004b.p006b.p008d;

import com.ankai.cardvr.p024ui.BaseActivity;
import com.ankai.cardvr.service.MainService;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: renamed from: a.b.b.d.g */
/* JADX INFO: compiled from: UiManager.java */
/* JADX INFO: loaded from: classes.dex */
public class C0018g {

    /* JADX INFO: renamed from: c */
    public static C0018g f97c;

    /* JADX INFO: renamed from: a */
    public MainService f99a;

    /* JADX INFO: renamed from: b */
    public static final Object f96b = C0018g.class;

    /* JADX INFO: renamed from: d */
    public static LinkedList<BaseActivity> f98d = new LinkedList<>();

    /* JADX INFO: renamed from: a.b.b.d.g$a */
    /* JADX INFO: compiled from: UiManager.java */
    public interface a<T> {
        /* JADX INFO: renamed from: a */
        void mo156a(T t);
    }

    /* JADX INFO: renamed from: c */
    public static C0018g m147c() {
        if (f97c == null) {
            synchronized (f96b) {
                if (f97c == null) {
                    f97c = new C0018g();
                }
            }
        }
        return f97c;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m150a(BaseActivity baseActivity) {
        if (baseActivity == null) {
            return;
        }
        f98d.add(baseActivity);
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m154b(BaseActivity baseActivity) {
        if (baseActivity == null) {
            return;
        }
        f98d.remove(baseActivity);
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean m152a(Class<? extends BaseActivity> cls) {
        Iterator<BaseActivity> it = f98d.iterator();
        while (it.hasNext()) {
            if (it.next().getClass().equals(cls)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public synchronized BaseActivity m153b(Class<? extends BaseActivity> cls) {
        BaseActivity baseActivity;
        baseActivity = null;
        BaseActivity baseActivityPeekLast = f98d.peekLast();
        if (baseActivityPeekLast != null && baseActivityPeekLast.getClass().equals(cls)) {
            baseActivity = baseActivityPeekLast;
        }
        return baseActivity;
    }

    /* JADX INFO: renamed from: b */
    public synchronized boolean m155b() {
        Iterator<BaseActivity> it = f98d.iterator();
        while (it.hasNext()) {
            if (it.next().m471l()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean m151a() {
        return f98d.isEmpty();
    }

    /* JADX INFO: renamed from: a */
    public void m149a(final a<BaseActivity> aVar) {
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(f98d);
        while (!linkedList.isEmpty()) {
            final BaseActivity baseActivity = (BaseActivity) linkedList.removeLast();
            if (!baseActivity.isFinishing()) {
                baseActivity.runOnUiThread(new Runnable() { // from class: a.b.b.d.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        aVar.mo156a(baseActivity);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m148a(int i, long j) {
        MainService mainService = this.f99a;
        if (mainService != null) {
            mainService.m406a(i, j);
        }
    }
}
