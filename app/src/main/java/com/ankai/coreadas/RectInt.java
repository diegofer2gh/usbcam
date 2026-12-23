package com.ankai.coreadas;

import android.os.Parcel;
import android.os.Parcelable;
import p000a.p001a.p002a.p003a.C0000a;

/* JADX INFO: loaded from: classes.dex */
public class RectInt implements Parcelable {
    public static final Parcelable.Creator<RectInt> CREATOR = new C0199a();

    /* JADX INFO: renamed from: a */
    public int f531a;

    /* JADX INFO: renamed from: b */
    public int f532b;

    /* JADX INFO: renamed from: c */
    public int f533c;

    /* JADX INFO: renamed from: d */
    public int f534d;

    /* JADX INFO: renamed from: com.ankai.coreadas.RectInt$a */
    public static class C0199a implements Parcelable.Creator<RectInt> {
        @Override // android.os.Parcelable.Creator
        public RectInt createFromParcel(Parcel parcel) {
            return new RectInt(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public RectInt[] newArray(int i) {
            return new RectInt[i];
        }
    }

    public RectInt() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbM0a = C0000a.m0a("RectInt{x=");
        sbM0a.append(this.f531a);
        sbM0a.append(", y=");
        sbM0a.append(this.f532b);
        sbM0a.append(", w=");
        sbM0a.append(this.f533c);
        sbM0a.append(", h=");
        sbM0a.append(this.f534d);
        sbM0a.append('}');
        return sbM0a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f531a);
        parcel.writeInt(this.f532b);
        parcel.writeInt(this.f533c);
        parcel.writeInt(this.f534d);
    }

    public RectInt(Parcel parcel) {
        this.f531a = parcel.readInt();
        this.f532b = parcel.readInt();
        this.f533c = parcel.readInt();
        this.f534d = parcel.readInt();
    }
}
