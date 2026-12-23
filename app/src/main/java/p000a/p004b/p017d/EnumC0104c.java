package p000a.p004b.p017d;

import p000a.p001a.p002a.p003a.C0000a;

/* JADX INFO: renamed from: a.b.d.c */
/* JADX INFO: compiled from: I2C.java */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC0104c {
    G_SENSOR;

    public static final int READ = 1;
    public static final int WRITE = 0;

    public static String bytes2HexString(byte[] bArr) {
        StringBuilder sbM0a = C0000a.m0a("[");
        if (bArr != null && bArr.length > 0) {
            for (int i = 0; i < bArr.length; i++) {
                String str = String.format("%02x", Integer.valueOf(bArr[i] & 255));
                if (i != bArr.length - 1) {
                    sbM0a.append(str);
                    sbM0a.append(", ");
                } else {
                    sbM0a.append(str);
                }
            }
        }
        sbM0a.append("]");
        return sbM0a.toString();
    }

    public static int getCmd(EnumC0104c enumC0104c) {
        return (enumC0104c == null || enumC0104c.ordinal() != 0) ? 255 : 225;
    }

    public static EnumC0104c getI2C(int i) {
        if (i != 225) {
            return null;
        }
        return G_SENSOR;
    }
}
