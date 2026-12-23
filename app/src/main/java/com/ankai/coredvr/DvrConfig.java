package com.ankai.coredvr;

import android.os.Parcel;
import android.os.Parcelable;
import p000a.p001a.p002a.p003a.C0000a;

/* JADX INFO: loaded from: classes.dex */
public class DvrConfig implements Parcelable {
    public static final Parcelable.Creator<DvrConfig> CREATOR = new C0206a();

    /* JADX INFO: renamed from: a */
    public boolean f571a;

    /* JADX INFO: renamed from: b */
    public int f572b;

    /* JADX INFO: renamed from: c */
    public boolean f573c;

    /* JADX INFO: renamed from: d */
    public boolean f574d;

    /* JADX INFO: renamed from: com.ankai.coredvr.DvrConfig$a */
    public static class C0206a implements Parcelable.Creator<DvrConfig> {
        @Override // android.os.Parcelable.Creator
        public DvrConfig createFromParcel(Parcel parcel) {
            return new DvrConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public DvrConfig[] newArray(int i) {
            return new DvrConfig[i];
        }
    }

    public DvrConfig() {
        this.f571a = false;
        this.f572b = 0;
        this.f573c = true;
        this.f574d = false;
    }

    /* JADX INFO: renamed from: a */
    public int m575a() {
        return this.f572b;
    }

    /* JADX INFO: renamed from: b */
    public boolean m579b() {
        return this.f573c;
    }

    /* JADX INFO: renamed from: c */
    public void m580c(boolean z) {
        this.f571a = z;
    }

    /* JADX INFO: renamed from: d */
    public boolean m582d() {
        return this.f571a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbM0a = C0000a.m0a("DvrConfig{isSync=");
        sbM0a.append(this.f571a);
        sbM0a.append(", position=");
        sbM0a.append(this.f572b);
        sbM0a.append(", isAudioEnable=");
        sbM0a.append(this.f573c);
        sbM0a.append(", isGpsEnable=");
        sbM0a.append(this.f574d);
        sbM0a.append('}');
        return sbM0a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.f571a ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f572b);
        parcel.writeByte(this.f573c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f574d ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: a */
    public void m576a(int i) {
        this.f572b = i;
    }

    /* JADX INFO: renamed from: b */
    public void m578b(boolean z) {
        this.f574d = z;
    }

    /* JADX INFO: renamed from: c */
    public boolean m581c() {
        return this.f574d;
    }

    /* JADX INFO: renamed from: a */
    public void m577a(boolean z) {
        this.f573c = z;
    }

    public DvrConfig(Parcel parcel) {
        this.f571a = false;
        this.f572b = 0;
        this.f573c = true;
        this.f574d = false;
        this.f571a = parcel.readByte() != 0;
        this.f572b = parcel.readInt();
        this.f573c = parcel.readByte() != 0;
        this.f574d = parcel.readByte() != 0;
    }
}
