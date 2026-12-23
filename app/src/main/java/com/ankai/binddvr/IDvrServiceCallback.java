package com.ankai.binddvr;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import com.ankai.coredvr.DvrSettings;
import com.ankai.coredvr.DvrStatus;
import com.ankai.coredvr.MediaItem;
import com.ankai.coredvr.ReviewItem;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IDvrServiceCallback extends IInterface {

    public static class Default implements IDvrServiceCallback {
        @Override // com.ankai.binddvr.IDvrServiceCallback
        /* JADX INFO: renamed from: a */
        public void mo87a(int i) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        /* JADX INFO: renamed from: a */
        public void mo88a(int i, long j, ReviewItem reviewItem) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        /* JADX INFO: renamed from: a */
        public void mo89a(int i, List<MediaItem> list) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        /* JADX INFO: renamed from: a */
        public void mo90a(DvrSettings dvrSettings) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        /* JADX INFO: renamed from: a */
        public void mo91a(DvrStatus dvrStatus) throws android.os.RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        /* JADX INFO: renamed from: c */
        public void mo93c(int i) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onBroken(String str) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onCaptureMjpegCompletion(String str) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onCaptureVideoCompletion(String str) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onCmdAny(int i, int i2, byte[] bArr) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onDownloadFileCompletion(String str) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onDownloadFileError(String str) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onDownloadFilePrepared(String str) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onDownloadFileProgress(int i, int i2) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onDownloadThumbnailCompletion(String str) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onDownloadThumbnailError(String str) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onDownloadThumbnailPrepared(String str) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onDvrRecording(int i, int i2) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onException() throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onFirmwareEdition(String str) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onFirmwareVersion(String str) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onFormatTFCompletion() throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onFormatTFPrepared() throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onGSensorStatus(float f, float f2, float f3) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onInitialized() throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onLoadPlaybackError(int i) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onLoadPlaybackExit(int i) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onLoadPlaybackPrepared(int i) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onPlaybackPaused() throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onPlaybackPlaying(int i, int i2) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onPlaybackStarted() throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onPlaybackStopped() throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onSized(int i, int i2) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onUpgradeError(int i, String str) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onUpgradeExecute() throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onUpgradeReady() throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrServiceCallback
        public void onUpgradeUpload(int i, int i2) throws android.os.RemoteException {
        }
                public void onShareSrcClosed() throws android.os.RemoteException {}
            public void onShareSrcOpened(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, int i3, int i4, int i5) throws android.os.RemoteException {}
            public void onShareSrcUpdated() throws android.os.RemoteException {}
            public void onShareYUVClosed() throws android.os.RemoteException {}
            public void onShareYUVOpened(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, int i3, int i4, int i5) throws android.os.RemoteException {}
            public void onShareYUVUpdated() throws android.os.RemoteException {}
        }

    /* JADX INFO: renamed from: a */
    void mo87a(int i) throws android.os.RemoteException;
    /* JADX INFO: renamed from: a */
    void mo88a(int i, long j, ReviewItem reviewItem) throws android.os.RemoteException;
    /* JADX INFO: renamed from: a */
    void mo89a(int i, List<MediaItem> list) throws android.os.RemoteException;
    /* JADX INFO: renamed from: a */
    void mo90a(DvrSettings dvrSettings) throws android.os.RemoteException;
    /* JADX INFO: renamed from: a */
    void mo91a(DvrStatus dvrStatus) throws android.os.RemoteException;
    /* JADX INFO: renamed from: c */
    void mo93c(int i) throws android.os.RemoteException;
    void onBroken(String str) throws android.os.RemoteException;
    void onCaptureMjpegCompletion(String str) throws android.os.RemoteException;
    void onCaptureVideoCompletion(String str) throws android.os.RemoteException;
    void onCmdAny(int i, int i2, byte[] bArr) throws android.os.RemoteException;
    void onDownloadFileCompletion(String str) throws android.os.RemoteException;
    void onDownloadFileError(String str) throws android.os.RemoteException;
    void onDownloadFilePrepared(String str) throws android.os.RemoteException;
    void onDownloadFileProgress(int i, int i2) throws android.os.RemoteException;
    void onDownloadThumbnailCompletion(String str) throws android.os.RemoteException;
    void onDownloadThumbnailError(String str) throws android.os.RemoteException;
    void onDownloadThumbnailPrepared(String str) throws android.os.RemoteException;
    void onDvrRecording(int i, int i2) throws android.os.RemoteException;
    void onException() throws android.os.RemoteException;
    void onFirmwareEdition(String str) throws android.os.RemoteException;
    void onFirmwareVersion(String str) throws android.os.RemoteException;
    void onFormatTFCompletion() throws android.os.RemoteException;
    void onFormatTFPrepared() throws android.os.RemoteException;
    void onGSensorStatus(float f, float f2, float f3) throws android.os.RemoteException;
    void onInitialized() throws android.os.RemoteException;
    void onLoadPlaybackError(int i) throws android.os.RemoteException;
    void onLoadPlaybackExit(int i) throws android.os.RemoteException;
    void onLoadPlaybackPrepared(int i) throws android.os.RemoteException;
    void onPlaybackPaused() throws android.os.RemoteException;
    void onPlaybackPlaying(int i, int i2) throws android.os.RemoteException;
    void onPlaybackStarted() throws android.os.RemoteException;
    void onPlaybackStopped() throws android.os.RemoteException;
    void onShareSrcClosed() throws android.os.RemoteException;
    void onShareSrcOpened(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, int i3, int i4, int i5) throws android.os.RemoteException;
    void onShareSrcUpdated() throws android.os.RemoteException;
    void onShareYUVClosed() throws android.os.RemoteException;
    void onShareYUVOpened(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, int i3, int i4, int i5) throws android.os.RemoteException;
    void onShareYUVUpdated() throws android.os.RemoteException;
    void onSized(int i, int i2) throws android.os.RemoteException;
    void onUpgradeError(int i, String str) throws android.os.RemoteException;
    void onUpgradeExecute() throws android.os.RemoteException;
    void onUpgradeReady() throws android.os.RemoteException;
    void onUpgradeUpload(int i, int i2) throws android.os.RemoteException;
    public static abstract class Stub extends Binder implements IDvrServiceCallback {
        public Stub() {
            attachInterface(this, "com.ankai.binddvr.IDvrServiceCallback");
        }

        /* JADX INFO: renamed from: a */
        public static IDvrServiceCallback m367a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ankai.binddvr.IDvrServiceCallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IDvrServiceCallback)) ? new C0168a(iBinder) : (IDvrServiceCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws android.os.RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.ankai.binddvr.IDvrServiceCallback");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    mo87a(parcel.readInt());
                    return true;
                case 2:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    mo93c(parcel.readInt());
                    return true;
                case 3:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onSized(parcel.readInt(), parcel.readInt());
                    return true;
                case 4:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onShareSrcOpened(parcel.readInt() != 0 ? (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(parcel) : null, parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                case 5:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onShareSrcClosed();
                    return true;
                case 6:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onShareSrcUpdated();
                    return true;
                case 7:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onShareYUVOpened(parcel.readInt() != 0 ? (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(parcel) : null, parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                case 8:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onShareYUVClosed();
                    return true;
                case 9:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onShareYUVUpdated();
                    return true;
                case 10:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onCaptureMjpegCompletion(parcel.readString());
                    return true;
                case 11:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onCaptureVideoCompletion(parcel.readString());
                    return true;
                case 12:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onException();
                    return true;
                case 13:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onInitialized();
                    return true;
                case 14:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onFirmwareVersion(parcel.readString());
                    return true;
                case 15:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onFirmwareEdition(parcel.readString());
                    return true;
                case 16:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    mo90a(parcel.readInt() != 0 ? DvrSettings.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 17:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    mo91a(parcel.readInt() != 0 ? DvrStatus.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 18:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onDvrRecording(parcel.readInt(), parcel.readInt());
                    return true;
                case 19:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onFormatTFPrepared();
                    return true;
                case 20:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onFormatTFCompletion();
                    return true;
                case 21:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onLoadPlaybackPrepared(parcel.readInt());
                    return true;
                case 22:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onLoadPlaybackError(parcel.readInt());
                    return true;
                case 23:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    mo89a(parcel.readInt(), parcel.createTypedArrayList(MediaItem.CREATOR));
                    return true;
                case 24:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onLoadPlaybackExit(parcel.readInt());
                    return true;
                case 25:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onPlaybackPlaying(parcel.readInt(), parcel.readInt());
                    return true;
                case 26:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onPlaybackStarted();
                    return true;
                case 27:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onPlaybackPaused();
                    return true;
                case 28:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onPlaybackStopped();
                    return true;
                case 29:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onDownloadFilePrepared(parcel.readString());
                    return true;
                case 30:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onDownloadFileError(parcel.readString());
                    return true;
                case 31:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onDownloadFileCompletion(parcel.readString());
                    return true;
                case 32:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onDownloadFileProgress(parcel.readInt(), parcel.readInt());
                    return true;
                case 33:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onDownloadThumbnailPrepared(parcel.readString());
                    return true;
                case 34:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onDownloadThumbnailError(parcel.readString());
                    return true;
                case 35:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onDownloadThumbnailCompletion(parcel.readString());
                    return true;
                case 36:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    mo88a(parcel.readInt(), parcel.readLong(), parcel.readInt() != 0 ? ReviewItem.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 37:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onUpgradeError(parcel.readInt(), parcel.readString());
                    return true;
                case 38:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onUpgradeReady();
                    return true;
                case 39:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onUpgradeUpload(parcel.readInt(), parcel.readInt());
                    return true;
                case 40:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onUpgradeExecute();
                    return true;
                case 41:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onGSensorStatus(parcel.readFloat(), parcel.readFloat(), parcel.readFloat());
                    return true;
                case 42:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onCmdAny(parcel.readInt(), parcel.readInt(), parcel.createByteArray());
                    return true;
                case 43:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrServiceCallback");
                    onBroken(parcel.readString());
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* JADX INFO: renamed from: a */
        public static IDvrServiceCallback m366a() {
            return C0168a.f311b;
        }

        /* JADX INFO: renamed from: com.ankai.binddvr.IDvrServiceCallback$Stub$a */
        public static class C0168a implements IDvrServiceCallback {

            /* JADX INFO: renamed from: b */
            public static IDvrServiceCallback f311b;

            /* JADX INFO: renamed from: a */
            public IBinder f312a;

            public C0168a(IBinder iBinder) {
                this.f312a = iBinder;
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            /* JADX INFO: renamed from: a */
            public void mo87a(int i) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    parcelObtain.writeInt(i);
                    if (this.f312a.transact(1, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.mo87a(i);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f312a;
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            /* JADX INFO: renamed from: c */
            public void mo93c(int i) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    parcelObtain.writeInt(i);
                    if (this.f312a.transact(2, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.mo93c(i);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onBroken(String str) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    parcelObtain.writeString(str);
                    if (this.f312a.transact(43, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onBroken(str);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onCaptureMjpegCompletion(String str) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    parcelObtain.writeString(str);
                    if (this.f312a.transact(10, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onCaptureMjpegCompletion(str);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onCaptureVideoCompletion(String str) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    parcelObtain.writeString(str);
                    if (this.f312a.transact(11, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onCaptureVideoCompletion(str);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onCmdAny(int i, int i2, byte[] bArr) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeByteArray(bArr);
                    if (this.f312a.transact(42, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onCmdAny(i, i2, bArr);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onDownloadFileCompletion(String str) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    parcelObtain.writeString(str);
                    if (this.f312a.transact(31, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onDownloadFileCompletion(str);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onDownloadFileError(String str) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    parcelObtain.writeString(str);
                    if (this.f312a.transact(30, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onDownloadFileError(str);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onDownloadFilePrepared(String str) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    parcelObtain.writeString(str);
                    if (this.f312a.transact(29, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onDownloadFilePrepared(str);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onDownloadFileProgress(int i, int i2) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (this.f312a.transact(32, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onDownloadFileProgress(i, i2);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onDownloadThumbnailCompletion(String str) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    parcelObtain.writeString(str);
                    if (this.f312a.transact(35, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onDownloadThumbnailCompletion(str);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onDownloadThumbnailError(String str) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    parcelObtain.writeString(str);
                    if (this.f312a.transact(34, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onDownloadThumbnailError(str);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onDownloadThumbnailPrepared(String str) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    parcelObtain.writeString(str);
                    if (this.f312a.transact(33, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onDownloadThumbnailPrepared(str);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onDvrRecording(int i, int i2) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (this.f312a.transact(18, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onDvrRecording(i, i2);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onException() throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    if (this.f312a.transact(12, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onException();
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onFirmwareEdition(String str) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    parcelObtain.writeString(str);
                    if (this.f312a.transact(15, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onFirmwareEdition(str);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onFirmwareVersion(String str) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    parcelObtain.writeString(str);
                    if (this.f312a.transact(14, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onFirmwareVersion(str);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onFormatTFCompletion() throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    if (this.f312a.transact(20, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onFormatTFCompletion();
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onFormatTFPrepared() throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    if (this.f312a.transact(19, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onFormatTFPrepared();
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onGSensorStatus(float f, float f2, float f3) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    parcelObtain.writeFloat(f);
                    parcelObtain.writeFloat(f2);
                    parcelObtain.writeFloat(f3);
                    if (this.f312a.transact(41, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onGSensorStatus(f, f2, f3);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onInitialized() throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    if (this.f312a.transact(13, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onInitialized();
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onLoadPlaybackError(int i) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    parcelObtain.writeInt(i);
                    if (this.f312a.transact(22, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onLoadPlaybackError(i);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onLoadPlaybackExit(int i) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    parcelObtain.writeInt(i);
                    if (this.f312a.transact(24, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onLoadPlaybackExit(i);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onLoadPlaybackPrepared(int i) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    parcelObtain.writeInt(i);
                    if (this.f312a.transact(21, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onLoadPlaybackPrepared(i);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onPlaybackPaused() throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    if (this.f312a.transact(27, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onPlaybackPaused();
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onPlaybackPlaying(int i, int i2) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (this.f312a.transact(25, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onPlaybackPlaying(i, i2);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onPlaybackStarted() throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    if (this.f312a.transact(26, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onPlaybackStarted();
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onPlaybackStopped() throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    if (this.f312a.transact(28, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onPlaybackStopped();
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onSized(int i, int i2) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (this.f312a.transact(3, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onSized(i, i2);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onUpgradeError(int i, String str) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    if (this.f312a.transact(37, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onUpgradeError(i, str);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onUpgradeExecute() throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    if (this.f312a.transact(40, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onUpgradeExecute();
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onUpgradeReady() throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    if (this.f312a.transact(38, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onUpgradeReady();
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            public void onUpgradeUpload(int i, int i2) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (this.f312a.transact(39, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.onUpgradeUpload(i, i2);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            /* JADX INFO: renamed from: a */
            public void mo90a(DvrSettings dvrSettings) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    if (dvrSettings != null) {
                        parcelObtain.writeInt(1);
                        dvrSettings.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f312a.transact(16, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.mo90a(dvrSettings);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            /* JADX INFO: renamed from: a */
            public void mo91a(DvrStatus dvrStatus) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    if (dvrStatus != null) {
                        parcelObtain.writeInt(1);
                        dvrStatus.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f312a.transact(17, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.mo91a(dvrStatus);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            /* JADX INFO: renamed from: a */
            public void mo89a(int i, List<MediaItem> list) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedList(list);
                    if (this.f312a.transact(23, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.mo89a(i, list);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrServiceCallback
            /* JADX INFO: renamed from: a */
            public void mo88a(int i, long j, ReviewItem reviewItem) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrServiceCallback");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeLong(j);
                    if (reviewItem != null) {
                        parcelObtain.writeInt(1);
                        reviewItem.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f312a.transact(36, parcelObtain, null, 1) || Stub.m366a() == null) {
                        return;
                    }
                    f311b.mo88a(i, j, reviewItem);
                } finally {
                    parcelObtain.recycle();
                }
            }
                    public void onShareSrcClosed() throws android.os.RemoteException {}
            public void onShareSrcOpened(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, int i3, int i4, int i5) throws android.os.RemoteException {}
            public void onShareSrcUpdated() throws android.os.RemoteException {}
            public void onShareYUVClosed() throws android.os.RemoteException {}
            public void onShareYUVOpened(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, int i3, int i4, int i5) throws android.os.RemoteException {}
            public void onShareYUVUpdated() throws android.os.RemoteException {}
        }
    }
}
