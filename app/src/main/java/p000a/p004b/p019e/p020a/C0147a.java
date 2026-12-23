package p000a.p004b.p019e.p020a;

import android.app.Application;
import android.util.Log;
import com.ankai.libs.Security;
import java.io.ByteArrayInputStream;
import java.util.HashMap;
import java.util.Properties;
import p000a.p004b.p006b.p007c.C0010d;

/* JADX INFO: renamed from: a.b.e.a.a */
/* JADX INFO: compiled from: Configurator.java */
/* JADX INFO: loaded from: classes.dex */
public class C0147a {

    /* JADX INFO: renamed from: b */
    public static C0147a f288b;

    /* JADX INFO: renamed from: a */
    public static final Object f287a = C0147a.class;

    /* JADX INFO: renamed from: c */
    public static final HashMap<a, Object> f289c = new HashMap<>();

    /* JADX INFO: renamed from: a.b.e.a.a$a */
    /* JADX INFO: compiled from: Configurator.java */
    public enum a {
        READY,
        APPLICATION,
        HOST,
        ADAS
    }

    /* JADX INFO: renamed from: a */
    public static C0147a m296a() {
        if (f288b == null) {
            synchronized (f287a) {
                if (f288b == null) {
                    f288b = new C0147a();
                }
            }
        }
        return f288b;
    }

    /* JADX INFO: renamed from: a */
    public final void m298a(Application application) {
        f289c.put(a.APPLICATION, application);
        if (C0010d.m113c(application, "security")) {
            try {
                byte[] bArrM116d = C0010d.m116d(application, "my.ini");
                if (bArrM116d != null) {
                    byte[] bArrNativeDecrypt = Security.nativeDecrypt(bArrM116d);
                    if (bArrNativeDecrypt != null) {
                        Properties properties = new Properties();
                        properties.load(new ByteArrayInputStream(bArrNativeDecrypt));
                        f289c.put(a.HOST, properties.getProperty("host"));
                        f289c.put(a.ADAS, properties.getProperty("adas"));
                    } else {
                        Log.w("MyDvr", "configure my.ini!!");
                    }
                } else {
                    Log.w("MyDvr", "configure my.ini!");
                }
            } catch (Exception e) {
                e.printStackTrace();
                f289c.put(a.HOST, "http://www.wceui.com/app/MyDvr");
                f289c.put(a.ADAS, "kflong20170606");
            }
        } else {
            f289c.put(a.HOST, "http://www.wceui.com/app/MyDvr");
            f289c.put(a.ADAS, "kflong20170606");
        }
        f289c.put(a.READY, true);
    }

    /* JADX INFO: renamed from: a */
    public final <T> T m297a(Enum<a> r3) {
        if (((Boolean) f289c.get(a.READY)).booleanValue()) {
            return (T) f289c.get(r3);
        }
        throw new RuntimeException("Configuration is not ready.");
    }
}
