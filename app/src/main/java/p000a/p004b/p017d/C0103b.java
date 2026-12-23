package p000a.p004b.p017d;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.lang.ref.WeakReference;
import java.util.LinkedList;

/* JADX INFO: renamed from: a.b.d.b */
/* JADX INFO: compiled from: DvrMonitor.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0103b {

    /* JADX INFO: renamed from: b */
    public final WeakReference<Context> f275b;

    /* JADX INFO: renamed from: c */
    public final b f276c;

    /* JADX INFO: renamed from: a */
    public BroadcastReceiver f274a = new a();

    /* JADX INFO: renamed from: d */
    public LinkedList<String> f277d = new LinkedList<>();

    /* JADX INFO: renamed from: a.b.d.b$a */
    /* JADX INFO: compiled from: DvrMonitor.java */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String strM238a;
            String dataString;
            String action = intent.getAction();
            if (action != null) {
                byte b = -1;
                int iHashCode = action.hashCode();
                if (iHashCode != -1514214344) {
                    if (iHashCode == -963871873 && action.equals("android.intent.action.MEDIA_UNMOUNTED")) {
                        b = 1;
                    }
                } else if (action.equals("android.intent.action.MEDIA_MOUNTED")) {
                    b = 0;
                }
                if (b == 0) {
                    String dataString2 = intent.getDataString();
                    if (dataString2 == null || !dataString2.startsWith("file://")) {
                        return;
                    }
                    String str = dataString2.substring(7) + "/";
                    Context context2 = C0103b.this.f275b.get();
                    if (context2 == null || (strM238a = C0102a.m238a(context2, str)) == null) {
                        return;
                    }
                    C0103b.this.f277d.add(strM238a);
                    C0103b.this.f276c.mo247c(strM238a);
                    return;
                }
                if (b == 1 && (dataString = intent.getDataString()) != null && dataString.startsWith("file://")) {
                    String str2 = dataString.substring(7) + "/";
                    for (String str3 : C0103b.this.f277d) {
                        if (str3 != null && str3.startsWith(str2)) {
                            C0103b.this.f277d.remove(str3);
                            C0103b.this.f276c.mo245a(str3);
                            return;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a.b.d.b$b */
    /* JADX INFO: compiled from: DvrMonitor.java */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo245a(String str);

        /* JADX INFO: renamed from: b */
        void mo246b(String str);

        /* JADX INFO: renamed from: c */
        void mo247c(String str);
    }

    public C0103b(Context context, b bVar) {
        if (context == null) {
            throw new RuntimeException("context is null.");
        }
        if (bVar == null) {
            throw new RuntimeException("listener is null.");
        }
        this.f275b = new WeakReference<>(context);
        this.f276c = bVar;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m243a() {
        Context context = this.f275b.get();
        if (context != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.MEDIA_MOUNTED");
            intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTED");
            intentFilter.addDataScheme("file");
            context.registerReceiver(this.f274a, intentFilter);
            for (String str : C0102a.m241a(context)) {
                this.f277d.add(str);
                this.f276c.mo246b(str);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m244b() {
        Context context = this.f275b.get();
        if (context != null) {
            context.unregisterReceiver(this.f274a);
        }
        this.f277d.clear();
    }
}
