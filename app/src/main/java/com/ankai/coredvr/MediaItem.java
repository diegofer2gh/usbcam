package com.ankai.coredvr;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.regex.Pattern;
import p000a.p001a.p002a.p003a.C0000a;

/* JADX INFO: loaded from: classes.dex */
public class MediaItem implements Parcelable {
    public static final Parcelable.Creator<MediaItem> CREATOR = new C0209a();

    /* JADX INFO: renamed from: a */
    public int f603a;

    /* JADX INFO: renamed from: b */
    public int f604b;

    /* JADX INFO: renamed from: c */
    public int f605c;

    /* JADX INFO: renamed from: d */
    public String f606d;

    /* JADX INFO: renamed from: e */
    public String f607e;

    /* JADX INFO: renamed from: f */
    public boolean f608f;

    /* JADX INFO: renamed from: com.ankai.coredvr.MediaItem$a */
    public static class C0209a implements Parcelable.Creator<MediaItem> {
        @Override // android.os.Parcelable.Creator
        public MediaItem createFromParcel(Parcel parcel) {
            return new MediaItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public MediaItem[] newArray(int i) {
            return new MediaItem[i];
        }
    }

    public MediaItem() {
    }

    /* JADX INFO: renamed from: a */
    public void m642a(int i) {
        this.f604b = i;
    }

    /* JADX INFO: renamed from: b */
    public void m646b(int i) {
        this.f603a = i;
    }

    /* JADX INFO: renamed from: c */
    public void m649c(int i) {
        this.f605c = i;
    }

    /* JADX INFO: renamed from: d */
    public String m650d() {
        return this.f606d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public int m651e() {
        return this.f603a;
    }

    /* JADX INFO: renamed from: f */
    public int m652f() {
        return this.f605c;
    }

    /* JADX INFO: renamed from: g */
    public String m653g() {
        String str = this.f606d;
        if (Pattern.matches("LOCK[0-9]{4}.avi", str)) {
            return str.replace("LOCK", "MOVI");
        }
        return Pattern.matches("LOK[0-9]{4,5}.avi", this.f606d) ? str.replace("LOK", "MOV") : str;
    }

    /* JADX INFO: renamed from: h */
    public boolean m654h() {
        return this.f608f;
    }

    /* JADX INFO: renamed from: i */
    public boolean m655i() {
        return (this.f605c & 32768) != 0;
    }

    /* JADX INFO: renamed from: j */
    public void m656j() {
        if (Pattern.matches("MOVI[0-9]{4}.avi", this.f606d)) {
            this.f606d = this.f606d.replace("MOVI", "LOCK");
        } else if (Pattern.matches("MOV[0-9]{4,5}.avi", this.f606d)) {
            this.f605c = 16384;
            this.f606d = this.f606d.replace("MOV", "LOK");
        }
        this.f608f = true;
    }

    /* JADX INFO: renamed from: k */
    public void m657k() {
        if (Pattern.matches("LOCK[0-9]{4}.avi", this.f606d)) {
            this.f606d = this.f606d.replace("LOCK", "MOVI");
        } else if (Pattern.matches("LOK[0-9]{4,5}.avi", this.f606d)) {
            this.f605c = 0;
            this.f606d = this.f606d.replace("LOK", "MOV");
        }
        this.f608f = false;
    }

    public String toString() {
        StringBuilder sbM0a = C0000a.m0a("MediaItem{position=");
        sbM0a.append(this.f603a);
        sbM0a.append(", index=");
        sbM0a.append(this.f604b);
        sbM0a.append(", type=");
        sbM0a.append(this.f605c);
        sbM0a.append(", name='");
        sbM0a.append(this.f606d);
        sbM0a.append('\'');
        sbM0a.append(", datetime='");
        sbM0a.append(this.f607e);
        sbM0a.append('\'');
        sbM0a.append(", isLock=");
        sbM0a.append(this.f608f);
        sbM0a.append('}');
        return sbM0a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f603a);
        parcel.writeInt(this.f604b);
        parcel.writeInt(this.f605c);
        parcel.writeString(this.f606d);
        parcel.writeString(this.f607e);
        parcel.writeByte(this.f608f ? (byte) 1 : (byte) 0);
    }

    public MediaItem(Parcel parcel) {
        this.f603a = parcel.readInt();
        this.f604b = parcel.readInt();
        this.f605c = parcel.readInt();
        this.f606d = parcel.readString();
        this.f607e = parcel.readString();
        this.f608f = parcel.readByte() != 0;
    }

    /* JADX INFO: renamed from: a */
    public String m641a() {
        return this.f607e;
    }

    /* JADX INFO: renamed from: b */
    public int m645b() {
        return this.f604b;
    }

    /* JADX INFO: renamed from: c */
    public String m648c() {
        String str = this.f606d;
        if (Pattern.matches("MOVI[0-9]{4}.avi", str)) {
            return str.replace("MOVI", "LOCK");
        }
        return Pattern.matches("MOV[0-9]{4,5}.avi", this.f606d) ? str.replace("MOV", "LOK") : str;
    }

    /* JADX INFO: renamed from: a */
    public void m643a(String str) {
        this.f607e = str;
    }

    /* JADX INFO: renamed from: b */
    public void m647b(String str) {
        this.f606d = str;
    }

    /* JADX INFO: renamed from: a */
    public void m644a(boolean z) {
        this.f608f = z;
    }
}
