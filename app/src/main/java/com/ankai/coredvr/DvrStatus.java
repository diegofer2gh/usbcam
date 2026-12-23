package com.ankai.coredvr;

import android.os.Parcel;
import android.os.Parcelable;
import p000a.p001a.p002a.p003a.C0000a;

/* JADX INFO: loaded from: classes.dex */
public class DvrStatus implements Parcelable {
    public static final Parcelable.Creator<DvrStatus> CREATOR = new C0208a();

    /* JADX INFO: renamed from: a */
    public boolean f590a;

    /* JADX INFO: renamed from: b */
    public boolean f591b;

    /* JADX INFO: renamed from: c */
    public boolean f592c;

    /* JADX INFO: renamed from: d */
    public boolean f593d;

    /* JADX INFO: renamed from: e */
    public boolean f594e;

    /* JADX INFO: renamed from: f */
    public boolean f595f;

    /* JADX INFO: renamed from: g */
    public boolean f596g;

    /* JADX INFO: renamed from: h */
    public boolean f597h;

    /* JADX INFO: renamed from: i */
    public int f598i;

    /* JADX INFO: renamed from: j */
    public boolean f599j;

    /* JADX INFO: renamed from: k */
    public boolean f600k;

    /* JADX INFO: renamed from: l */
    public boolean f601l;

    /* JADX INFO: renamed from: m */
    public int f602m;

    /* JADX INFO: renamed from: com.ankai.coredvr.DvrStatus$a */
    public static class C0208a implements Parcelable.Creator<DvrStatus> {
        @Override // android.os.Parcelable.Creator
        public DvrStatus createFromParcel(Parcel parcel) {
            return new DvrStatus(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public DvrStatus[] newArray(int i) {
            return new DvrStatus[i];
        }
    }

    public DvrStatus() {
        this.f598i = 0;
        this.f599j = true;
        this.f600k = false;
        this.f601l = false;
        this.f602m = -1;
    }

    /* JADX INFO: renamed from: a */
    public int m616a() {
        return this.f598i;
    }

    /* JADX INFO: renamed from: b */
    public void m621b(boolean z) {
        this.f600k = z;
    }

    /* JADX INFO: renamed from: c */
    public void m622c(boolean z) {
        this.f591b = z;
    }

    /* JADX INFO: renamed from: d */
    public boolean m625d() {
        return this.f600k;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public boolean m627e() {
        return this.f591b;
    }

    /* JADX INFO: renamed from: f */
    public void m628f(boolean z) {
        this.f595f = z;
    }

    /* JADX INFO: renamed from: g */
    public void m630g(boolean z) {
        this.f590a = z;
    }

    /* JADX INFO: renamed from: h */
    public void m632h(boolean z) {
        this.f593d = z;
    }

    /* JADX INFO: renamed from: i */
    public boolean m635i() {
        return this.f590a;
    }

    /* JADX INFO: renamed from: j */
    public boolean m637j() {
        return this.f593d;
    }

    /* JADX INFO: renamed from: k */
    public boolean m639k() {
        return this.f592c;
    }

    /* JADX INFO: renamed from: l */
    public boolean m640l() {
        return this.f596g;
    }

    public String toString() {
        StringBuilder sbM0a = C0000a.m0a("DvrStatus{isSync=");
        sbM0a.append(this.f590a);
        sbM0a.append(", isMulti=");
        sbM0a.append(this.f591b);
        sbM0a.append(", isTFExist=");
        sbM0a.append(this.f592c);
        sbM0a.append(", isTFError=");
        sbM0a.append(this.f593d);
        sbM0a.append(", isRecording=");
        sbM0a.append(this.f594e);
        sbM0a.append(", isSosRecording=");
        sbM0a.append(this.f595f);
        sbM0a.append(", isTFFull=");
        sbM0a.append(this.f596g);
        sbM0a.append(", isWifiConnected=");
        sbM0a.append(this.f597h);
        sbM0a.append(", position=");
        sbM0a.append(this.f598i);
        sbM0a.append(", isAudioEnable=");
        sbM0a.append(this.f599j);
        sbM0a.append(", isGpsEnable=");
        sbM0a.append(this.f600k);
        sbM0a.append(", isPlayback=");
        sbM0a.append(this.f601l);
        sbM0a.append(", week=");
        sbM0a.append(this.f602m);
        sbM0a.append('}');
        return sbM0a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.f590a ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f591b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f592c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f593d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f594e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f595f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f596g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f597h ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f598i);
        parcel.writeByte(this.f599j ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f600k ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f601l ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f602m);
    }

    /* JADX INFO: renamed from: a */
    public void m617a(int i) {
        this.f598i = i;
    }

    /* JADX INFO: renamed from: b */
    public int m619b() {
        return this.f602m;
    }

    /* JADX INFO: renamed from: c */
    public boolean m623c() {
        return this.f599j;
    }

    /* JADX INFO: renamed from: d */
    public void m624d(boolean z) {
        this.f601l = z;
    }

    /* JADX INFO: renamed from: e */
    public void m626e(boolean z) {
        this.f594e = z;
    }

    /* JADX INFO: renamed from: f */
    public boolean m629f() {
        return this.f601l;
    }

    /* JADX INFO: renamed from: g */
    public boolean m631g() {
        return this.f594e;
    }

    /* JADX INFO: renamed from: h */
    public boolean m633h() {
        return this.f595f;
    }

    /* JADX INFO: renamed from: i */
    public void m634i(boolean z) {
        this.f592c = z;
    }

    /* JADX INFO: renamed from: j */
    public void m636j(boolean z) {
        this.f596g = z;
    }

    /* JADX INFO: renamed from: k */
    public void m638k(boolean z) {
        this.f597h = z;
    }

    /* JADX INFO: renamed from: a */
    public void m618a(boolean z) {
        this.f599j = z;
    }

    /* JADX INFO: renamed from: b */
    public void m620b(int i) {
        this.f602m = i;
    }

    /* JADX INFO: renamed from: a */
    public static int m615a(DvrStatus dvrStatus) {
        if (dvrStatus == null) {
            return 0;
        }
        if (!dvrStatus.f590a) {
            return 8;
        }
        if (dvrStatus.f594e) {
            return dvrStatus.f595f ? 3 : 2;
        }
        if (!dvrStatus.f592c) {
            return 6;
        }
        if (dvrStatus.f596g) {
            return 4;
        }
        if (dvrStatus.f593d) {
            return 5;
        }
        return dvrStatus.f601l ? 7 : 1;
    }

    public DvrStatus(Parcel parcel) {
        this.f598i = 0;
        this.f599j = true;
        this.f600k = false;
        this.f601l = false;
        this.f602m = -1;
        this.f590a = parcel.readByte() != 0;
        this.f591b = parcel.readByte() != 0;
        this.f592c = parcel.readByte() != 0;
        this.f593d = parcel.readByte() != 0;
        this.f594e = parcel.readByte() != 0;
        this.f595f = parcel.readByte() != 0;
        this.f596g = parcel.readByte() != 0;
        this.f597h = parcel.readByte() != 0;
        this.f598i = parcel.readInt();
        this.f599j = parcel.readByte() != 0;
        this.f600k = parcel.readByte() != 0;
        this.f601l = parcel.readByte() != 0;
        this.f602m = parcel.readInt();
    }
}
