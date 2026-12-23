package com.ankai.libs;

import p000a.p004b.p006b.p007c.C0010d;

/* JADX INFO: loaded from: classes.dex */
public class Avilib {
    static {
        C0010d.m115d("avilib");
    }

    public static native long nativeCreate(String str, int i, int i2, int i3);

    public static native void nativeDestroy(long j);

    public static native int nativeWrite(long j, byte[] bArr, int i);
}
