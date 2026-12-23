package com.ankai.binddvr;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;

/* JADX INFO: loaded from: classes.dex */
public interface IShareSrcCallback extends IInterface {

    public static class Default implements IShareSrcCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.ankai.binddvr.IShareSrcCallback
        public void onShareSrcClosed() throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IShareSrcCallback
        public void onShareSrcOpened(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, int i3, int i4, int i5) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IShareSrcCallback
        public void onShareSrcUpdated() throws android.os.RemoteException {
        }
    }

    void onShareSrcClosed() throws android.os.RemoteException;
    void onShareSrcOpened(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, int i3, int i4, int i5) throws android.os.RemoteException;
    void onShareSrcUpdated() throws android.os.RemoteException;
    public static abstract class Stub extends Binder implements IShareSrcCallback {

        /* JADX INFO: renamed from: com.ankai.binddvr.IShareSrcCallback$Stub$a */
        public static class C0169a implements IShareSrcCallback {

            /* JADX INFO: renamed from: b */
            public static IShareSrcCallback f313b;

            /* JADX INFO: renamed from: a */
            public IBinder f314a;

            public C0169a(IBinder iBinder) {
                this.f314a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f314a;
            }

            @Override // com.ankai.binddvr.IShareSrcCallback
            public void onShareSrcClosed() throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IShareSrcCallback");
                    if (this.f314a.transact(2, parcelObtain, null, 1) || Stub.m368a() == null) {
                        return;
                    }
                    f313b.onShareSrcClosed();
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IShareSrcCallback
            public void onShareSrcOpened(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, int i3, int i4, int i5) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IShareSrcCallback");
                    if (parcelFileDescriptor != null) {
                        parcelObtain.writeInt(1);
                        parcelFileDescriptor.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeInt(i5);
                    if (this.f314a.transact(1, parcelObtain, null, 1) || Stub.m368a() == null) {
                        return;
                    }
                    f313b.onShareSrcOpened(parcelFileDescriptor, i, i2, i3, i4, i5);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IShareSrcCallback
            public void onShareSrcUpdated() throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IShareSrcCallback");
                    if (this.f314a.transact(3, parcelObtain, null, 1) || Stub.m368a() == null) {
                        return;
                    }
                    f313b.onShareSrcUpdated();
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.ankai.binddvr.IShareSrcCallback");
        }

        /* JADX INFO: renamed from: a */
        public static IShareSrcCallback m369a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ankai.binddvr.IShareSrcCallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IShareSrcCallback)) ? new C0169a(iBinder) : (IShareSrcCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws android.os.RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.ankai.binddvr.IShareSrcCallback");
                onShareSrcOpened(parcel.readInt() != 0 ? (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(parcel) : null, parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface("com.ankai.binddvr.IShareSrcCallback");
                onShareSrcClosed();
                return true;
            }
            if (i == 3) {
                parcel.enforceInterface("com.ankai.binddvr.IShareSrcCallback");
                onShareSrcUpdated();
                return true;
            }
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString("com.ankai.binddvr.IShareSrcCallback");
            return true;
        }

        /* JADX INFO: renamed from: a */
        public static IShareSrcCallback m368a() {
            return C0169a.f313b;
        }
    }
}
