package com.ankai.coreadas;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p000a.p001a.p002a.p003a.C0000a;

/* JADX INFO: loaded from: classes.dex */
public class LaneInfo implements Parcelable {
    public static final Parcelable.Creator<LaneInfo> CREATOR = new C0196a();

    /* JADX INFO: renamed from: a */
    public int f522a;

    /* JADX INFO: renamed from: b */
    public Point[] f523b;

    /* JADX INFO: renamed from: com.ankai.coreadas.LaneInfo$a */
    public static class C0196a implements Parcelable.Creator<LaneInfo> {
        @Override // android.os.Parcelable.Creator
        public LaneInfo createFromParcel(Parcel parcel) {
            return new LaneInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public LaneInfo[] newArray(int i) {
            return new LaneInfo[i];
        }
    }

    public LaneInfo() {
        this.f523b = new Point[2];
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbM0a = C0000a.m0a("LaneInfo{isCredible=");
        sbM0a.append(this.f522a);
        sbM0a.append(", points=");
        sbM0a.append(Arrays.toString(this.f523b));
        sbM0a.append('}');
        return sbM0a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f522a);
        parcel.writeTypedArray(this.f523b, i);
    }

    public LaneInfo(Parcel parcel) {
        this.f523b = new Point[2];
        this.f522a = parcel.readInt();
        this.f523b = (Point[]) parcel.createTypedArray(Point.CREATOR);
    }
}
