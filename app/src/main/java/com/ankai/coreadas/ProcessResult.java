package com.ankai.coreadas;

import android.os.Parcel;
import android.os.Parcelable;
import p000a.p001a.p002a.p003a.C0000a;

/* JADX INFO: loaded from: classes.dex */
public class ProcessResult implements Parcelable {
    public static final Parcelable.Creator<ProcessResult> CREATOR = new C0198a();

    /* JADX INFO: renamed from: a */
    public float f527a;

    /* JADX INFO: renamed from: b */
    public AdasConfig f528b;

    /* JADX INFO: renamed from: c */
    public LdwInfo f529c;

    /* JADX INFO: renamed from: d */
    public FcwInfo f530d;

    /* JADX INFO: renamed from: com.ankai.coreadas.ProcessResult$a */
    public static class C0198a implements Parcelable.Creator<ProcessResult> {
        @Override // android.os.Parcelable.Creator
        public ProcessResult createFromParcel(Parcel parcel) {
            return new ProcessResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public ProcessResult[] newArray(int i) {
            return new ProcessResult[i];
        }
    }

    public ProcessResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbM0a = C0000a.m0a("ProcessResult{speed=");
        sbM0a.append(this.f527a);
        sbM0a.append(", config=");
        sbM0a.append(this.f528b);
        sbM0a.append(", ldwResults=");
        sbM0a.append(this.f529c);
        sbM0a.append(", fcwResults=");
        sbM0a.append(this.f530d);
        sbM0a.append('}');
        return sbM0a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.f527a);
        parcel.writeParcelable(this.f528b, i);
        parcel.writeParcelable(this.f529c, i);
        parcel.writeParcelable(this.f530d, i);
    }

    public ProcessResult(Parcel parcel) {
        this.f527a = parcel.readFloat();
        this.f528b = (AdasConfig) parcel.readParcelable(AdasConfig.class.getClassLoader());
        this.f529c = (LdwInfo) parcel.readParcelable(LdwInfo.class.getClassLoader());
        this.f530d = (FcwInfo) parcel.readParcelable(FcwInfo.class.getClassLoader());
    }
}
