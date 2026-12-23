package com.ankai.binddvr;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;

/* JADX INFO: loaded from: classes.dex */
public interface IShareYUVCallback extends IInterface {

    public static class Default implements IShareYUVCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.ankai.binddvr.IShareYUVCallback
        public void onShareYUVClosed() throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IShareYUVCallback
        public void onShareYUVOpened(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, int i3, int i4, int i5) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IShareYUVCallback
        public void onShareYUVUpdated() throws android.os.RemoteException {
        }
    }

    void onShareYUVClosed() throws android.os.RemoteException;
    void onShareYUVOpened(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, int i3, int i4, int i5) throws android.os.RemoteException;
    void onShareYUVUpdated() throws android.os.RemoteException;
    public static abstract class Stub extends Binder implements IShareYUVCallback {

        /* JADX INFO: renamed from: com.ankai.binddvr.IShareYUVCallback$Stub$a */
        public static class C0170a implements IShareYUVCallback {

            /* JADX INFO: renamed from: b */
            public static IShareYUVCallback f315b;

            /* JADX INFO: renamed from: a */
            public IBinder f316a;

            public C0170a(IBinder iBinder) {
                this.f316a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f316a;
            }

            @Override // com.ankai.binddvr.IShareYUVCallback
            public void onShareYUVClosed() throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IShareYUVCallback");
                    if (this.f316a.transact(2, parcelObtain, null, 1) || Stub.m370a() == null) {
                        return;
                    }
                    f315b.onShareYUVClosed();
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IShareYUVCallback
            public void onShareYUVOpened(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, int i3, int i4, int i5) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IShareYUVCallback");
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
                    if (this.f316a.transact(1, parcelObtain, null, 1) || Stub.m370a() == null) {
                        return;
                    }
                    f315b.onShareYUVOpened(parcelFileDescriptor, i, i2, i3, i4, i5);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IShareYUVCallback
            public void onShareYUVUpdated() throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IShareYUVCallback");
                    if (this.f316a.transact(3, parcelObtain, null, 1) || Stub.m370a() == null) {
                        return;
                    }
                    f315b.onShareYUVUpdated();
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.ankai.binddvr.IShareYUVCallback");
        }

        /* JADX INFO: renamed from: a */
        public static IShareYUVCallback m371a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ankai.binddvr.IShareYUVCallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IShareYUVCallback)) ? new C0170a(iBinder) : (IShareYUVCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws android.os.RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.ankai.binddvr.IShareYUVCallback");
                onShareYUVOpened(parcel.readInt() != 0 ? (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(parcel) : null, parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface("com.ankai.binddvr.IShareYUVCallback");
                onShareYUVClosed();
                return true;
            }
            if (i == 3) {
                parcel.enforceInterface("com.ankai.binddvr.IShareYUVCallback");
                onShareYUVUpdated();
                return true;
            }
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString("com.ankai.binddvr.IShareYUVCallback");
            return true;
        }

        /* JADX INFO: renamed from: a */
        public static IShareYUVCallback m370a() {
            return C0170a.f315b;
        }
    }
}
