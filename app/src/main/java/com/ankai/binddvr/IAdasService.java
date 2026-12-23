package com.ankai.binddvr;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.ankai.coreadas.AdasConfig;

/* JADX INFO: loaded from: classes.dex */
public interface IAdasService extends IInterface {

    public static class Default implements IAdasService {
        @Override // com.ankai.binddvr.IAdasService
        /* JADX INFO: renamed from: a */
        public int mo314a(int i, IAdasServiceCallback iAdasServiceCallback) throws android.os.RemoteException {
            return 0;
        }

        @Override // com.ankai.binddvr.IAdasService
        /* JADX INFO: renamed from: a */
        public Bundle mo315a(Bundle bundle) throws android.os.RemoteException {
            return null;
        }

        @Override // com.ankai.binddvr.IAdasService
        /* JADX INFO: renamed from: a */
        public boolean mo319a() throws android.os.RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.ankai.binddvr.IAdasService
        /* JADX INFO: renamed from: b */
        public void mo320b(int i, IAdasServiceCallback iAdasServiceCallback) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IAdasService
        /* JADX INFO: renamed from: b */
        public boolean mo321b() throws android.os.RemoteException {
            return false;
        }
                public void m316a(float f, float f2) throws android.os.RemoteException {}
            public void m317a(AdasConfig adasConfig) throws android.os.RemoteException {}
            public void m318a(boolean z) throws android.os.RemoteException {}
            public boolean m322b(int i) throws android.os.RemoteException { return false; }
            public AdasConfig m323c() throws android.os.RemoteException { return null; }
            public int m324d(int i) throws android.os.RemoteException { return 0; }
        }

    /* JADX INFO: renamed from: a */
    int mo314a(int i, IAdasServiceCallback iAdasServiceCallback) throws android.os.RemoteException;
    /* JADX INFO: renamed from: a */
    Bundle mo315a(Bundle bundle) throws android.os.RemoteException;
    /* JADX INFO: renamed from: a */
    void m316a(float f, float f2) throws android.os.RemoteException;
    /* JADX INFO: renamed from: a */
    void m317a(AdasConfig adasConfig) throws android.os.RemoteException;
    /* JADX INFO: renamed from: a */
    void m318a(boolean z) throws android.os.RemoteException;
    /* JADX INFO: renamed from: a */
    boolean mo319a() throws android.os.RemoteException;
    /* JADX INFO: renamed from: b */
    void mo320b(int i, IAdasServiceCallback iAdasServiceCallback) throws android.os.RemoteException;
    /* JADX INFO: renamed from: b */
    boolean mo321b() throws android.os.RemoteException;
    /* JADX INFO: renamed from: b */
    boolean m322b(int i) throws android.os.RemoteException;
    /* JADX INFO: renamed from: c */
    AdasConfig m323c() throws android.os.RemoteException;
    /* JADX INFO: renamed from: d */
    int m324d(int i) throws android.os.RemoteException;
    public static abstract class Stub extends Binder implements IAdasService {
        public Stub() {
            attachInterface(this, "com.ankai.binddvr.IAdasService");
        }

        /* JADX INFO: renamed from: a */
        public static IAdasService m325a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ankai.binddvr.IAdasService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IAdasService)) ? new C0165a(iBinder) : (IAdasService) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: renamed from: d */
        public static IAdasService m326d() {
            return C0165a.f306b;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws android.os.RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.ankai.binddvr.IAdasService");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.ankai.binddvr.IAdasService");
                    Bundle bundleMo315a = mo315a(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    if (bundleMo315a != null) {
                        parcel2.writeInt(1);
                        bundleMo315a.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 2:
                    parcel.enforceInterface("com.ankai.binddvr.IAdasService");
                    int iMo314a = mo314a(parcel.readInt(), IAdasServiceCallback.Stub.m332a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(iMo314a);
                    return true;
                case 3:
                    parcel.enforceInterface("com.ankai.binddvr.IAdasService");
                    mo320b(parcel.readInt(), IAdasServiceCallback.Stub.m332a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface("com.ankai.binddvr.IAdasService");
                    boolean zM322b = m322b(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zM322b ? 1 : 0);
                    return true;
                case 5:
                    parcel.enforceInterface("com.ankai.binddvr.IAdasService");
                    int iM324d = m324d(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iM324d);
                    return true;
                case 6:
                    parcel.enforceInterface("com.ankai.binddvr.IAdasService");
                    boolean zMo319a = mo319a();
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo319a ? 1 : 0);
                    return true;
                case 7:
                    parcel.enforceInterface("com.ankai.binddvr.IAdasService");
                    boolean zMo321b = mo321b();
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo321b ? 1 : 0);
                    return true;
                case 8:
                    parcel.enforceInterface("com.ankai.binddvr.IAdasService");
                    m318a(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 9:
                    parcel.enforceInterface("com.ankai.binddvr.IAdasService");
                    AdasConfig adasConfigM323c = m323c();
                    parcel2.writeNoException();
                    if (adasConfigM323c != null) {
                        parcel2.writeInt(1);
                        adasConfigM323c.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 10:
                    parcel.enforceInterface("com.ankai.binddvr.IAdasService");
                    m317a(parcel.readInt() != 0 ? AdasConfig.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 11:
                    parcel.enforceInterface("com.ankai.binddvr.IAdasService");
                    m316a(parcel.readFloat(), parcel.readFloat());
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* JADX INFO: renamed from: com.ankai.binddvr.IAdasService$Stub$a */
        public static class C0165a implements IAdasService {

            /* JADX INFO: renamed from: b */
            public static IAdasService f306b;

            /* JADX INFO: renamed from: a */
            public IBinder f307a;

            public C0165a(IBinder iBinder) {
                this.f307a = iBinder;
            }

            @Override // com.ankai.binddvr.IAdasService
            /* JADX INFO: renamed from: a */
            public Bundle mo315a(Bundle bundle) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IAdasService");
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f307a.transact(1, parcelObtain, parcelObtain2, 0) && Stub.m326d() != null) {
                        return f306b.mo315a(bundle);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f307a;
            }

            @Override // com.ankai.binddvr.IAdasService
            /* JADX INFO: renamed from: b */
            public void mo320b(int i, IAdasServiceCallback iAdasServiceCallback) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IAdasService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongBinder(iAdasServiceCallback != null ? iAdasServiceCallback.asBinder() : null);
                    if (this.f307a.transact(3, parcelObtain, parcelObtain2, 0) || Stub.m326d() == null) {
                        parcelObtain2.readException();
                    } else {
                        f306b.mo320b(i, iAdasServiceCallback);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IAdasService
            /* JADX INFO: renamed from: b */
            public boolean mo321b() throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IAdasService");
                    if (!this.f307a.transact(7, parcelObtain, parcelObtain2, 0) && Stub.m326d() != null) {
                        return f306b.mo321b();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IAdasService
            /* JADX INFO: renamed from: a */
            public int mo314a(int i, IAdasServiceCallback iAdasServiceCallback) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IAdasService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongBinder(iAdasServiceCallback != null ? iAdasServiceCallback.asBinder() : null);
                    if (!this.f307a.transact(2, parcelObtain, parcelObtain2, 0) && Stub.m326d() != null) {
                        return f306b.mo314a(i, iAdasServiceCallback);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IAdasService
            /* JADX INFO: renamed from: a */
            public boolean mo319a() throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IAdasService");
                    if (!this.f307a.transact(6, parcelObtain, parcelObtain2, 0) && Stub.m326d() != null) {
                        return f306b.mo319a();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
                    public void m316a(float f, float f2) throws android.os.RemoteException {}
            public void m317a(AdasConfig adasConfig) throws android.os.RemoteException {}
            public void m318a(boolean z) throws android.os.RemoteException {}
            public boolean m322b(int i) throws android.os.RemoteException { return false; }
            public AdasConfig m323c() throws android.os.RemoteException { return null; }
            public int m324d(int i) throws android.os.RemoteException { return 0; }
        }
    }
}
