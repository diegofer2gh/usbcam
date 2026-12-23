package p000a.p004b.p023f;

import android.os.Build;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: a.b.f.a */
/* JADX INFO: compiled from: Bootstrap.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0159a {
    static {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                Method declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
                Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
                Class cls = (Class) declaredMethod.invoke(null, "dalvik.system.VMRuntime");
                Method method = (Method) declaredMethod2.invoke(cls, "getRuntime", null);
                Method method2 = (Method) declaredMethod2.invoke(cls, "setHiddenApiExemptions", new Class[]{String[].class});
                Object objInvoke = method.invoke(null, new Object[0]);
                if (objInvoke == null || method2 == null) {
                    Log.w("Bootstrap", "Bootstrap failed:");
                } else {
                    method2.invoke(objInvoke, new String[]{"L"});
                }
            } catch (Throwable th) {
                Log.w("Bootstrap", "Bootstrap error:", th);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m309a() {
    }
}
