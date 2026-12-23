package com.ankai.coredvr;

import android.os.Parcel;
import android.os.Parcelable;
import p000a.p001a.p002a.p003a.C0000a;

/* JADX INFO: loaded from: classes.dex */
public class DvrSettings implements Parcelable {
    public static final Parcelable.Creator<DvrSettings> CREATOR = new C0207a();

    /* JADX INFO: renamed from: a */
    public boolean f575a;

    /* JADX INFO: renamed from: b */
    public int f576b;

    /* JADX INFO: renamed from: c */
    public int f577c;

    /* JADX INFO: renamed from: d */
    public boolean f578d;

    /* JADX INFO: renamed from: e */
    public int f579e;

    /* JADX INFO: renamed from: f */
    public int f580f;

    /* JADX INFO: renamed from: g */
    public int f581g;

    /* JADX INFO: renamed from: h */
    public int f582h;

    /* JADX INFO: renamed from: i */
    public int f583i;

    /* JADX INFO: renamed from: j */
    public boolean f584j;

    /* JADX INFO: renamed from: k */
    public boolean f585k;

    /* JADX INFO: renamed from: l */
    public int f586l;

    /* JADX INFO: renamed from: m */
    public int f587m;

    /* JADX INFO: renamed from: n */
    public int f588n;

    /* JADX INFO: renamed from: o */
    public int f589o;

    /* JADX INFO: renamed from: com.ankai.coredvr.DvrSettings$a */
    public static class C0207a implements Parcelable.Creator<DvrSettings> {
        @Override // android.os.Parcelable.Creator
        public DvrSettings createFromParcel(Parcel parcel) {
            return new DvrSettings(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public DvrSettings[] newArray(int i) {
            return new DvrSettings[i];
        }
    }

    public DvrSettings() {
    }

    /* JADX INFO: renamed from: a */
    public static int m583a(int i, int i2) {
        int i3 = i - i2;
        if (i3 > 0) {
            return i3;
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static int m584b(int i, int i2) {
        int i3 = i + i2;
        if (i3 > 0) {
            return i3;
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public int m585a() {
        return this.f580f;
    }

    /* JADX INFO: renamed from: b */
    public void m590b(boolean z) {
        this.f584j = z;
    }

    /* JADX INFO: renamed from: c */
    public int m591c() {
        return this.f577c;
    }

    /* JADX INFO: renamed from: d */
    public void m596d(boolean z) {
        this.f575a = z;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public int m597e() {
        return this.f589o;
    }

    /* JADX INFO: renamed from: f */
    public int m599f() {
        return this.f581g;
    }

    /* JADX INFO: renamed from: g */
    public int m601g() {
        return this.f587m;
    }

    /* JADX INFO: renamed from: h */
    public int m603h() {
        return this.f579e;
    }

    /* JADX INFO: renamed from: i */
    public int m605i() {
        return this.f576b;
    }

    /* JADX INFO: renamed from: j */
    public int m607j() {
        return this.f582h;
    }

    /* JADX INFO: renamed from: k */
    public int m609k() {
        return this.f588n;
    }

    /* JADX INFO: renamed from: l */
    public boolean m611l() {
        return this.f585k;
    }

    /* JADX INFO: renamed from: m */
    public boolean m612m() {
        return this.f584j;
    }

    /* JADX INFO: renamed from: n */
    public boolean m613n() {
        return this.f578d;
    }

    /* JADX INFO: renamed from: o */
    public boolean m614o() {
        return this.f575a;
    }

    public String toString() {
        StringBuilder sbM0a = C0000a.m0a("DvrSettings{isSync=");
        sbM0a.append(this.f575a);
        sbM0a.append(", recordTime=");
        sbM0a.append(this.f576b);
        sbM0a.append(", brightness=");
        sbM0a.append(this.f577c);
        sbM0a.append(", isReverse=");
        sbM0a.append(this.f578d);
        sbM0a.append(", GSensorSensitivity=");
        sbM0a.append(this.f579e);
        sbM0a.append(", bright=");
        sbM0a.append(this.f580f);
        sbM0a.append(", contrast=");
        sbM0a.append(this.f581g);
        sbM0a.append(", saturation=");
        sbM0a.append(this.f582h);
        sbM0a.append(", chroma=");
        sbM0a.append(this.f583i);
        sbM0a.append(", isNightVision=");
        sbM0a.append(this.f584j);
        sbM0a.append(", isLoadedDefault=");
        sbM0a.append(this.f585k);
        sbM0a.append(", brightDefault=");
        sbM0a.append(this.f586l);
        sbM0a.append(", contrastDefault=");
        sbM0a.append(this.f587m);
        sbM0a.append(", saturationDefault=");
        sbM0a.append(this.f588n);
        sbM0a.append(", chromaDefault=");
        sbM0a.append(this.f589o);
        sbM0a.append('}');
        return sbM0a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.f575a ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f576b);
        parcel.writeInt(this.f577c);
        parcel.writeByte(this.f578d ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f579e);
        parcel.writeInt(this.f580f);
        parcel.writeInt(this.f581g);
        parcel.writeInt(this.f582h);
        parcel.writeInt(this.f583i);
        parcel.writeByte(this.f584j ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f585k ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f586l);
        parcel.writeInt(this.f587m);
        parcel.writeInt(this.f588n);
        parcel.writeInt(this.f589o);
    }

    public DvrSettings(Parcel parcel) {
        this.f575a = parcel.readByte() != 0;
        this.f576b = parcel.readInt();
        this.f577c = parcel.readInt();
        this.f578d = parcel.readByte() != 0;
        this.f579e = parcel.readInt();
        this.f580f = parcel.readInt();
        this.f581g = parcel.readInt();
        this.f582h = parcel.readInt();
        this.f583i = parcel.readInt();
        this.f584j = parcel.readByte() != 0;
        this.f585k = parcel.readByte() != 0;
        this.f586l = parcel.readInt();
        this.f587m = parcel.readInt();
        this.f588n = parcel.readInt();
        this.f589o = parcel.readInt();
    }

    /* JADX INFO: renamed from: a */
    public void m586a(int i) {
        this.f580f = i;
    }

    /* JADX INFO: renamed from: b */
    public int m588b() {
        return this.f586l;
    }

    /* JADX INFO: renamed from: c */
    public void m592c(int i) {
        this.f577c = i;
    }

    /* JADX INFO: renamed from: d */
    public int m594d() {
        return this.f583i;
    }

    /* JADX INFO: renamed from: e */
    public void m598e(int i) {
        this.f589o = i;
    }

    /* JADX INFO: renamed from: f */
    public void m600f(int i) {
        this.f581g = i;
    }

    /* JADX INFO: renamed from: g */
    public void m602g(int i) {
        this.f587m = i;
    }

    /* JADX INFO: renamed from: h */
    public void m604h(int i) {
        this.f579e = i;
    }

    /* JADX INFO: renamed from: i */
    public void m606i(int i) {
        this.f576b = i;
    }

    /* JADX INFO: renamed from: j */
    public void m608j(int i) {
        this.f582h = i;
    }

    /* JADX INFO: renamed from: k */
    public void m610k(int i) {
        this.f588n = i;
    }

    /* JADX INFO: renamed from: a */
    public void m587a(boolean z) {
        this.f585k = z;
    }

    /* JADX INFO: renamed from: b */
    public void m589b(int i) {
        this.f586l = i;
    }

    /* JADX INFO: renamed from: c */
    public void m593c(boolean z) {
        this.f578d = z;
    }

    /* JADX INFO: renamed from: d */
    public void m595d(int i) {
        this.f583i = i;
    }
}
