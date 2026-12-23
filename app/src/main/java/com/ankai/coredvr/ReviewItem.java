package com.ankai.coredvr;

import android.os.Parcel;
import android.os.Parcelable;
import java.text.SimpleDateFormat;
import p000a.p001a.p002a.p003a.C0000a;

/* JADX INFO: loaded from: classes.dex */
public class ReviewItem implements Parcelable {
    public static final Parcelable.Creator<ReviewItem> CREATOR;

    /* JADX INFO: renamed from: a */
    public int f609a;

    /* JADX INFO: renamed from: b */
    public long f610b;

    /* JADX INFO: renamed from: c */
    public int f611c;

    /* JADX INFO: renamed from: d */
    public String f612d;

    /* JADX INFO: renamed from: e */
    public int f613e;

    /* JADX INFO: renamed from: f */
    public long f614f;

    /* JADX INFO: renamed from: g */
    public String f615g;

    /* JADX INFO: renamed from: com.ankai.coredvr.ReviewItem$a */
    public static class C0210a implements Parcelable.Creator<ReviewItem> {
        @Override // android.os.Parcelable.Creator
        public ReviewItem createFromParcel(Parcel parcel) {
            return new ReviewItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public ReviewItem[] newArray(int i) {
            return new ReviewItem[i];
        }
    }

    static {
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        CREATOR = new C0210a();
    }

    public ReviewItem() {
    }

    /* JADX INFO: renamed from: a */
    public void m660a(String str) {
        this.f612d = str;
    }

    /* JADX INFO: renamed from: b */
    public void m662b(long j) {
        this.f610b = j;
    }

    /* JADX INFO: renamed from: c */
    public void m664c(int i) {
        this.f609a = i;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbM0a = C0000a.m0a("ReviewItem{position=");
        sbM0a.append(this.f609a);
        sbM0a.append(", time=");
        sbM0a.append(this.f610b);
        sbM0a.append(", index=");
        sbM0a.append(this.f611c);
        sbM0a.append(", datetime='");
        sbM0a.append(this.f612d);
        sbM0a.append('\'');
        sbM0a.append(", duration=");
        sbM0a.append(this.f613e);
        sbM0a.append(", target=");
        sbM0a.append(this.f614f);
        sbM0a.append(", filename='");
        sbM0a.append(this.f615g);
        sbM0a.append('\'');
        sbM0a.append('}');
        return sbM0a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f609a);
        parcel.writeLong(this.f610b);
        parcel.writeInt(this.f611c);
        parcel.writeString(this.f612d);
        parcel.writeInt(this.f613e);
        parcel.writeLong(this.f614f);
        parcel.writeString(this.f615g);
    }

    public ReviewItem(Parcel parcel) {
        this.f609a = parcel.readInt();
        this.f610b = parcel.readLong();
        this.f611c = parcel.readInt();
        this.f612d = parcel.readString();
        this.f613e = parcel.readInt();
        this.f614f = parcel.readLong();
        this.f615g = parcel.readString();
    }

    /* JADX INFO: renamed from: a */
    public void m658a(int i) {
        this.f613e = i;
    }

    /* JADX INFO: renamed from: b */
    public void m661b(int i) {
        this.f611c = i;
    }

    /* JADX INFO: renamed from: a */
    public void m659a(long j) {
        this.f614f = j;
    }

    /* JADX INFO: renamed from: b */
    public void m663b(String str) {
        this.f615g = str;
    }
}
