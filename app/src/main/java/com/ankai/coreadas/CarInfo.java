package com.ankai.coreadas;

import android.os.Parcel;
import android.os.Parcelable;
import p000a.p001a.p002a.p003a.C0000a;

/* JADX INFO: loaded from: classes.dex */
public class CarInfo implements Parcelable {
    public static final Parcelable.Creator<CarInfo> CREATOR = new C0194a();

    /* JADX INFO: renamed from: a */
    public float f514a;

    /* JADX INFO: renamed from: b */
    public float f515b;

    /* JADX INFO: renamed from: c */
    public float f516c;

    /* JADX INFO: renamed from: d */
    public int f517d;

    /* JADX INFO: renamed from: e */
    public RectInt f518e;

    /* JADX INFO: renamed from: com.ankai.coreadas.CarInfo$a */
    public static class C0194a implements Parcelable.Creator<CarInfo> {
        @Override // android.os.Parcelable.Creator
        public CarInfo createFromParcel(Parcel parcel) {
            return new CarInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public CarInfo[] newArray(int i) {
            return new CarInfo[i];
        }
    }

    public CarInfo() {
        this.f518e = new RectInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbM0a = C0000a.m0a("CarInfo{dis=");
        sbM0a.append(this.f514a);
        sbM0a.append(", t=");
        sbM0a.append(this.f515b);
        sbM0a.append(", s=");
        sbM0a.append(this.f516c);
        sbM0a.append(", state=");
        sbM0a.append(this.f517d);
        sbM0a.append(", carRect=");
        sbM0a.append(this.f518e);
        sbM0a.append('}');
        return sbM0a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.f514a);
        parcel.writeFloat(this.f515b);
        parcel.writeFloat(this.f516c);
        parcel.writeInt(this.f517d);
        parcel.writeParcelable(this.f518e, i);
    }

    public CarInfo(Parcel parcel) {
        this.f518e = new RectInt();
        this.f514a = parcel.readFloat();
        this.f515b = parcel.readFloat();
        this.f516c = parcel.readFloat();
        this.f517d = parcel.readInt();
        this.f518e = (RectInt) parcel.readParcelable(RectInt.class.getClassLoader());
    }
}
