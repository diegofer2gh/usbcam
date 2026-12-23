package com.ankai.coreadas;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p000a.p001a.p002a.p003a.C0000a;

/* JADX INFO: loaded from: classes.dex */
public class FcwInfo implements Parcelable {
    public static final Parcelable.Creator<FcwInfo> CREATOR = new C0195a();

    /* JADX INFO: renamed from: a */
    public int f519a;

    /* JADX INFO: renamed from: b */
    public int f520b;

    /* JADX INFO: renamed from: c */
    public CarInfo[] f521c;

    /* JADX INFO: renamed from: com.ankai.coreadas.FcwInfo$a */
    public static class C0195a implements Parcelable.Creator<FcwInfo> {
        @Override // android.os.Parcelable.Creator
        public FcwInfo createFromParcel(Parcel parcel) {
            return new FcwInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public FcwInfo[] newArray(int i) {
            return new FcwInfo[i];
        }
    }

    public FcwInfo() {
        this.f521c = new CarInfo[5];
        int i = 0;
        while (true) {
            CarInfo[] carInfoArr = this.f521c;
            if (i >= carInfoArr.length) {
                return;
            }
            carInfoArr[i] = new CarInfo();
            i++;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbM0a = C0000a.m0a("FcwInfo{state=");
        sbM0a.append(this.f519a);
        sbM0a.append(", carNum=");
        sbM0a.append(this.f520b);
        sbM0a.append(", car=");
        sbM0a.append(Arrays.toString(this.f521c));
        sbM0a.append('}');
        return sbM0a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f519a);
        parcel.writeInt(this.f520b);
        parcel.writeTypedArray(this.f521c, i);
    }

    public FcwInfo(Parcel parcel) {
        this.f521c = new CarInfo[5];
        this.f519a = parcel.readInt();
        this.f520b = parcel.readInt();
        this.f521c = (CarInfo[]) parcel.createTypedArray(CarInfo.CREATOR);
    }
}
