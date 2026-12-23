package com.ankai.coreadas;

import android.os.Parcel;
import android.os.Parcelable;
import p000a.p001a.p002a.p003a.C0000a;

/* JADX INFO: loaded from: classes.dex */
public class LdwInfo implements Parcelable {
    public static final Parcelable.Creator<LdwInfo> CREATOR = new C0197a();

    /* JADX INFO: renamed from: a */
    public int f524a;

    /* JADX INFO: renamed from: b */
    public LaneInfo f525b;

    /* JADX INFO: renamed from: c */
    public LaneInfo f526c;

    /* JADX INFO: renamed from: com.ankai.coreadas.LdwInfo$a */
    public static class C0197a implements Parcelable.Creator<LdwInfo> {
        @Override // android.os.Parcelable.Creator
        public LdwInfo createFromParcel(Parcel parcel) {
            return new LdwInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public LdwInfo[] newArray(int i) {
            return new LdwInfo[i];
        }
    }

    public LdwInfo() {
        this.f525b = new LaneInfo();
        this.f526c = new LaneInfo();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbM0a = C0000a.m0a("LdwInfo{state=");
        sbM0a.append(this.f524a);
        sbM0a.append(", left=");
        sbM0a.append(this.f525b);
        sbM0a.append(", right=");
        sbM0a.append(this.f526c);
        sbM0a.append('}');
        return sbM0a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f524a);
        parcel.writeParcelable(this.f525b, i);
        parcel.writeParcelable(this.f526c, i);
    }

    public LdwInfo(Parcel parcel) {
        this.f525b = new LaneInfo();
        this.f526c = new LaneInfo();
        this.f524a = parcel.readInt();
        this.f525b = (LaneInfo) parcel.readParcelable(LaneInfo.class.getClassLoader());
        this.f526c = (LaneInfo) parcel.readParcelable(LaneInfo.class.getClassLoader());
    }
}
