package com.ankai.coreadas;

import android.os.Parcel;
import android.os.Parcelable;
import p000a.p001a.p002a.p003a.C0000a;

/* JADX INFO: loaded from: classes.dex */
public class AdasConfig implements Parcelable {
    public static final Parcelable.Creator<AdasConfig> CREATOR = new C0193a();

    /* JADX INFO: renamed from: a */
    public int f496a;

    /* JADX INFO: renamed from: b */
    public float f497b;

    /* JADX INFO: renamed from: c */
    public float f498c;

    /* JADX INFO: renamed from: d */
    public float f499d;

    /* JADX INFO: renamed from: e */
    public float f500e;

    /* JADX INFO: renamed from: f */
    public int f501f;

    /* JADX INFO: renamed from: g */
    public int f502g;

    /* JADX INFO: renamed from: h */
    public int f503h;

    /* JADX INFO: renamed from: i */
    public int f504i;

    /* JADX INFO: renamed from: j */
    public int f505j;

    /* JADX INFO: renamed from: k */
    public int f506k;

    /* JADX INFO: renamed from: l */
    public int f507l;

    /* JADX INFO: renamed from: m */
    public int f508m;

    /* JADX INFO: renamed from: n */
    public int f509n;

    /* JADX INFO: renamed from: o */
    public int f510o;

    /* JADX INFO: renamed from: p */
    public int f511p;

    /* JADX INFO: renamed from: q */
    public int f512q;

    /* JADX INFO: renamed from: r */
    public int f513r;

    /* JADX INFO: renamed from: com.ankai.coreadas.AdasConfig$a */
    public static class C0193a implements Parcelable.Creator<AdasConfig> {
        @Override // android.os.Parcelable.Creator
        public AdasConfig createFromParcel(Parcel parcel) {
            return new AdasConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public AdasConfig[] newArray(int i) {
            return new AdasConfig[i];
        }
    }

    public AdasConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbM0a = C0000a.m0a("AdasConfig{isCalibCredible=");
        sbM0a.append(this.f496a);
        sbM0a.append(", x=");
        sbM0a.append(this.f497b);
        sbM0a.append(", y=");
        sbM0a.append(this.f498c);
        sbM0a.append(", vehicleHeight=");
        sbM0a.append(this.f499d);
        sbM0a.append(", vehicleWidth=");
        sbM0a.append(this.f500e);
        sbM0a.append(", ldwSensitivity=");
        sbM0a.append(this.f501f);
        sbM0a.append(", fcwSensitivity=");
        sbM0a.append(this.f502g);
        sbM0a.append(", pedSensitivity=");
        sbM0a.append(this.f503h);
        sbM0a.append(", dfwSensitivity=");
        sbM0a.append(this.f504i);
        sbM0a.append(", ldwMinVelocity=");
        sbM0a.append(this.f505j);
        sbM0a.append(", fcwMinVelocity=");
        sbM0a.append(this.f506k);
        sbM0a.append(", pedMinVelocity=");
        sbM0a.append(this.f507l);
        sbM0a.append(", dfwMinVelocity=");
        sbM0a.append(this.f508m);
        sbM0a.append(", isLdwEnable=");
        sbM0a.append(this.f509n);
        sbM0a.append(", isFcwEnable=");
        sbM0a.append(this.f510o);
        sbM0a.append(", isStopgoEnable=");
        sbM0a.append(this.f511p);
        sbM0a.append(", isPedEnable=");
        sbM0a.append(this.f512q);
        sbM0a.append(", isDfwEnable=");
        sbM0a.append(this.f513r);
        sbM0a.append('}');
        return sbM0a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f496a);
        parcel.writeFloat(this.f497b);
        parcel.writeFloat(this.f498c);
        parcel.writeFloat(this.f499d);
        parcel.writeFloat(this.f500e);
        parcel.writeInt(this.f501f);
        parcel.writeInt(this.f502g);
        parcel.writeInt(this.f503h);
        parcel.writeInt(this.f504i);
        parcel.writeInt(this.f505j);
        parcel.writeInt(this.f506k);
        parcel.writeInt(this.f507l);
        parcel.writeInt(this.f508m);
        parcel.writeInt(this.f509n);
        parcel.writeInt(this.f510o);
        parcel.writeInt(this.f511p);
        parcel.writeInt(this.f512q);
        parcel.writeInt(this.f513r);
    }

    public AdasConfig(Parcel parcel) {
        this.f496a = parcel.readInt();
        this.f497b = parcel.readFloat();
        this.f498c = parcel.readFloat();
        this.f499d = parcel.readFloat();
        this.f500e = parcel.readFloat();
        this.f501f = parcel.readInt();
        this.f502g = parcel.readInt();
        this.f503h = parcel.readInt();
        this.f504i = parcel.readInt();
        this.f505j = parcel.readInt();
        this.f506k = parcel.readInt();
        this.f507l = parcel.readInt();
        this.f508m = parcel.readInt();
        this.f509n = parcel.readInt();
        this.f510o = parcel.readInt();
        this.f511p = parcel.readInt();
        this.f512q = parcel.readInt();
        this.f513r = parcel.readInt();
    }
}
