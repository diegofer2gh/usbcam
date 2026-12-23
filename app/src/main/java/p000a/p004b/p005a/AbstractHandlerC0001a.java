package p000a.p004b.p005a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: renamed from: a.b.a.a */
/* JADX INFO: compiled from: AbstractProxy.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractHandlerC0001a extends Handler implements InterfaceC0002b {

    /* JADX INFO: renamed from: b */
    public IInterface f1b;

    /* JADX INFO: renamed from: c */
    public boolean f2c;

    /* JADX INFO: renamed from: d */
    public boolean f3d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f4e;

    /* JADX INFO: renamed from: f */
    public final WeakReference<Context> f5f;

    /* JADX INFO: renamed from: g */
    public final String f6g;

    /* JADX INFO: renamed from: h */
    public final String f7h;

    /* JADX INFO: renamed from: a */
    public final Object f0a = new Object();

    /* JADX INFO: renamed from: i */
    public final IBinder.DeathRecipient f8i = new a();

    /* JADX INFO: renamed from: j */
    public final ServiceConnection f9j = new b();

    /* JADX INFO: renamed from: a.b.a.a$a */
    /* JADX INFO: compiled from: AbstractProxy.java */
    public class a implements IBinder.DeathRecipient {
        public a() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            AbstractHandlerC0001a.this.m9J();
        }
    }

    /* JADX INFO: renamed from: a.b.a.a$b */
    /* JADX INFO: compiled from: AbstractProxy.java */
    public class b implements ServiceConnection {
        public b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            AbstractHandlerC0001a abstractHandlerC0001a = AbstractHandlerC0001a.this;
            if (abstractHandlerC0001a.f1b == null) {
                abstractHandlerC0001a.m16b(iBinder);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            AbstractHandlerC0001a abstractHandlerC0001a = AbstractHandlerC0001a.this;
            if (abstractHandlerC0001a.f1b != null) {
                abstractHandlerC0001a.m9J();
            }
        }
    }

    public AbstractHandlerC0001a(Context context, String str, String str2) {
        this.f5f = new WeakReference<>(context);
        this.f6g = str;
        this.f7h = str2;
        m3D();
    }

    /* JADX INFO: renamed from: C */
    public abstract void mo2C();

    /* JADX INFO: renamed from: D */
    public final void m3D() {
        Context context;
        sendEmptyMessageDelayed(-1, 5000L);
        synchronized (this.f0a) {
            if (this.f1b == null && (context = this.f5f.get()) != null) {
                try {
                    Intent intentM12a = m12a(context, new Intent(this.f7h));
                    intentM12a.setPackage(this.f6g);
                    intentM12a.putExtra("service_package_name", this.f6g);
                    intentM12a.putExtra("proxy_package_name", context.getPackageName());
                    if (!context.bindService(intentM12a, this.f9j, 1)) {
                        this.f2c = false;
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m4E() {
        removeMessages(-1);
        synchronized (this.f0a) {
            if (this.f1b != null) {
                Context context = this.f5f.get();
                if (context != null) {
                    try {
                        context.unbindService(this.f9j);
                    } catch (Exception unused) {
                    }
                }
                mo11L();
                this.f1b = null;
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public int m5F() {
        Bundle bundle = new Bundle();
        bundle.putString("name", "get_pid");
        Bundle bundleMo13a = mo13a(bundle);
        if (bundleMo13a != null) {
            return bundleMo13a.getInt("get_pid", 0);
        }
        return 0;
    }

    /* JADX INFO: renamed from: G */
    public String m6G() {
        Bundle bundle = new Bundle();
        bundle.putString("name", "get_pname");
        Bundle bundleMo13a = mo13a(bundle);
        if (bundleMo13a != null) {
            return bundleMo13a.getString("get_pname", null);
        }
        return null;
    }

    /* JADX INFO: renamed from: H */
    public abstract void mo7H();

    /* JADX INFO: renamed from: I */
    public abstract void mo8I();

    /* JADX INFO: renamed from: J */
    public final void m9J() {
        synchronized (this.f0a) {
            if (this.f1b != null) {
                try {
                    this.f1b.asBinder().unlinkToDeath(this.f8i, 0);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                mo11L();
                this.f1b = null;
                this.f0a.notifyAll();
            } else {
                mo11L();
                this.f1b = null;
                this.f0a.notifyAll();
            }
        }
        if (!hasMessages(3)) {
            sendEmptyMessage(3);
        }
        if (!this.f4e && !hasMessages(-1)) {
            sendEmptyMessageDelayed(-1, 50L);
        }
        this.f2c = false;
    }

    /* JADX INFO: renamed from: K */
    public abstract void mo10K();

    /* JADX INFO: renamed from: L */
    public abstract void mo11L();

    /* JADX INFO: renamed from: a */
    public abstract Bundle mo13a(Bundle bundle);

    /* JADX INFO: renamed from: a */
    public abstract IInterface mo14a(IBinder iBinder);

    /* JADX INFO: renamed from: a */
    public abstract boolean mo15a(String str);

    /* JADX INFO: renamed from: b */
    public final void m16b(IBinder iBinder) {
        synchronized (this.f0a) {
            try {
                iBinder.linkToDeath(this.f8i, 0);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
            this.f1b = mo14a(iBinder);
            this.f0a.notifyAll();
        }
        this.f2c = true;
        removeMessages(-1);
        sendEmptyMessage(2);
    }

    /* JADX INFO: renamed from: c */
    public abstract boolean mo17c();

    /* JADX INFO: renamed from: d */
    public void mo18d() {
        if (this.f4e) {
            return;
        }
        this.f4e = true;
        this.f3d = false;
        synchronized (this.f0a) {
            this.f0a.notifyAll();
        }
        removeMessages(6);
        removeMessages(-1);
        sendEmptyMessage(5);
        sendEmptyMessage(0);
    }

    /* JADX INFO: renamed from: e */
    public boolean m19e(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("name", str);
        Bundle bundleMo13a = mo13a(bundle);
        if (bundleMo13a != null) {
            return bundleMo13a.getBoolean(str);
        }
        return false;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        switch (message.what) {
            case -1:
                if (!this.f4e && this.f1b == null) {
                    m3D();
                    break;
                }
                break;
            case 0:
                m4E();
                mo10K();
                break;
            case 2:
                mo7H();
                if (this.f3d) {
                    sendEmptyMessageDelayed(6, 2500L);
                }
                break;
            case 3:
                mo8I();
                if (this.f3d) {
                    removeMessages(6);
                }
                break;
            case 4:
                mo15a((String) message.obj);
                break;
            case 5:
                mo2C();
                break;
            case 6:
                if (this.f3d && !this.f4e && this.f1b != null && !mo17c()) {
                    mo15a((String) null);
                    sendEmptyMessageDelayed(6, 2500L);
                    break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: r */
    public abstract int mo20r();

    @Override // android.os.Handler
    public String toString() {
        return super.toString() + "{isConnected = " + mo17c() + ", idConnected = " + mo20r() + "}";
    }

    /* JADX INFO: renamed from: a */
    public final Intent m12a(Context context, Intent intent) {
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.size() != 1) {
            return intent;
        }
        ResolveInfo resolveInfo = listQueryIntentServices.get(0);
        ComponentName componentName = new ComponentName(resolveInfo.serviceInfo.packageName, resolveInfo.serviceInfo.name);
        Intent intent2 = new Intent(intent);
        intent2.setComponent(componentName);
        return intent2;
    }
}
