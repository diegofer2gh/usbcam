package com.ankai.libs;

import p000a.p004b.p006b.p007c.C0010d;

/* JADX INFO: loaded from: classes.dex */
public final class Security {
    static {
        C0010d.m115d("security");
    }

    public static native byte[] nativeDecrypt(byte[] bArr);

    public static native byte[] nativeEncrypt(byte[] bArr);

    public static native int nativeGet();
}
