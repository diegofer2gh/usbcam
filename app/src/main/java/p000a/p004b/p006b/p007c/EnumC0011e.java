package p000a.p004b.p006b.p007c;

/* JADX INFO: renamed from: a.b.b.c.e */
/* JADX INFO: compiled from: Type.java */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC0011e {
    UNLOCK,
    LOCK,
    IMAGE;

    public static EnumC0011e get(String str) {
        if (UNLOCK.name().equals(str)) {
            return UNLOCK;
        }
        if (LOCK.name().equals(str)) {
            return LOCK;
        }
        if (IMAGE.name().equals(str)) {
            return IMAGE;
        }
        return null;
    }
}
