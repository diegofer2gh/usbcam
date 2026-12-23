package com.ankai.binddvr;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.view.Surface;
import com.ankai.coredvr.DvrConfig;
import com.ankai.coredvr.DvrSettings;
import com.ankai.coredvr.DvrStatus;

/* JADX INFO: loaded from: classes.dex */
public interface IDvrService extends IInterface {

    public static class Default implements IDvrService {
        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: a */
        public int mo333a(int i, IDvrServiceCallback iDvrServiceCallback) throws android.os.RemoteException {
            return 0;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: a */
        public Bundle mo334a(Bundle bundle) throws android.os.RemoteException {
            return null;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: a */
        public String mo335a(int i, String str) throws android.os.RemoteException {
            return null;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: a */
        public void mo337a(int i, int i2, int i3, int i4, int i5, byte[] bArr, int i6) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: a */
        public void mo338a(int i, int i2, int i3, IShareSrcCallback iShareSrcCallback) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: a */
        public void mo339a(int i, int i2, int i3, IShareYUVCallback iShareYUVCallback) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: a */
        public void mo340a(int i, int i2, int i3, byte[] bArr) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: a */
        public void mo341a(int i, Bundle bundle) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: a */
        public void mo342a(int i, IShareSrcCallback iShareSrcCallback) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: a */
        public void mo343a(int i, IShareYUVCallback iShareYUVCallback) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: a */
        public boolean mo344a(int i, int i2) throws android.os.RemoteException {
            return false;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: a */
        public boolean mo345a(int i, int i2, Surface surface) throws android.os.RemoteException {
            return false;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: a */
        public boolean mo346a(int i, String str, int i2) throws android.os.RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: b */
        public void mo348b(int i, IDvrServiceCallback iDvrServiceCallback) throws android.os.RemoteException {
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: b */
        public boolean mo350b(int i, String str) throws android.os.RemoteException {
            return false;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: e */
        public int mo352e(int i) throws android.os.RemoteException {
            return 0;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: f */
        public int mo353f(int i) throws android.os.RemoteException {
            return 0;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: g */
        public DvrSettings mo354g(int i) throws android.os.RemoteException {
            return null;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: k */
        public DvrConfig mo358k(int i) throws android.os.RemoteException {
            return null;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: l */
        public DvrStatus mo359l(int i) throws android.os.RemoteException {
            return null;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: n */
        public String mo360n(int i) throws android.os.RemoteException {
            return null;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: o */
        public String mo361o(int i) throws android.os.RemoteException {
            return null;
        }

        @Override // com.ankai.binddvr.IDvrService
        /* JADX INFO: renamed from: q */
        public String mo363q(int i) throws android.os.RemoteException {
            return null;
        }
                public void mo336a(int i, int i2, int i3) throws android.os.RemoteException {}
            public void mo347b(int i, int i2, int i3) throws android.os.RemoteException {}
            public boolean mo349b(int i) throws android.os.RemoteException { return false; }
            public int mo351d(int i) throws android.os.RemoteException { return 0; }
            public boolean mo355h(int i) throws android.os.RemoteException { return false; }
            public int mo356i(int i) throws android.os.RemoteException { return 0; }
            public void mo357j(int i) throws android.os.RemoteException {}
            public void mo362p(int i) throws android.os.RemoteException {}
        }

    /* JADX INFO: renamed from: a */
    int mo333a(int i, IDvrServiceCallback iDvrServiceCallback) throws android.os.RemoteException;
    /* JADX INFO: renamed from: a */
    Bundle mo334a(Bundle bundle) throws android.os.RemoteException;
    /* JADX INFO: renamed from: a */
    String mo335a(int i, String str) throws android.os.RemoteException;
    /* JADX INFO: renamed from: a */
    void mo336a(int i, int i2, int i3) throws android.os.RemoteException;
    /* JADX INFO: renamed from: a */
    void mo337a(int i, int i2, int i3, int i4, int i5, byte[] bArr, int i6) throws android.os.RemoteException;
    /* JADX INFO: renamed from: a */
    void mo338a(int i, int i2, int i3, IShareSrcCallback iShareSrcCallback) throws android.os.RemoteException;
    /* JADX INFO: renamed from: a */
    void mo339a(int i, int i2, int i3, IShareYUVCallback iShareYUVCallback) throws android.os.RemoteException;
    /* JADX INFO: renamed from: a */
    void mo340a(int i, int i2, int i3, byte[] bArr) throws android.os.RemoteException;
    /* JADX INFO: renamed from: a */
    void mo341a(int i, Bundle bundle) throws android.os.RemoteException;
    /* JADX INFO: renamed from: a */
    void mo342a(int i, IShareSrcCallback iShareSrcCallback) throws android.os.RemoteException;
    /* JADX INFO: renamed from: a */
    void mo343a(int i, IShareYUVCallback iShareYUVCallback) throws android.os.RemoteException;
    /* JADX INFO: renamed from: a */
    boolean mo344a(int i, int i2) throws android.os.RemoteException;
    /* JADX INFO: renamed from: a */
    boolean mo345a(int i, int i2, Surface surface) throws android.os.RemoteException;
    /* JADX INFO: renamed from: a */
    boolean mo346a(int i, String str, int i2) throws android.os.RemoteException;
    /* JADX INFO: renamed from: b */
    void mo347b(int i, int i2, int i3) throws android.os.RemoteException;
    /* JADX INFO: renamed from: b */
    void mo348b(int i, IDvrServiceCallback iDvrServiceCallback) throws android.os.RemoteException;
    /* JADX INFO: renamed from: b */
    boolean mo349b(int i) throws android.os.RemoteException;
    /* JADX INFO: renamed from: b */
    boolean mo350b(int i, String str) throws android.os.RemoteException;
    /* JADX INFO: renamed from: d */
    int mo351d(int i) throws android.os.RemoteException;
    /* JADX INFO: renamed from: e */
    int mo352e(int i) throws android.os.RemoteException;
    /* JADX INFO: renamed from: f */
    int mo353f(int i) throws android.os.RemoteException;
    /* JADX INFO: renamed from: g */
    DvrSettings mo354g(int i) throws android.os.RemoteException;
    /* JADX INFO: renamed from: h */
    boolean mo355h(int i) throws android.os.RemoteException;
    /* JADX INFO: renamed from: i */
    int mo356i(int i) throws android.os.RemoteException;
    /* JADX INFO: renamed from: j */
    void mo357j(int i) throws android.os.RemoteException;
    /* JADX INFO: renamed from: k */
    DvrConfig mo358k(int i) throws android.os.RemoteException;
    /* JADX INFO: renamed from: l */
    DvrStatus mo359l(int i) throws android.os.RemoteException;
    /* JADX INFO: renamed from: n */
    String mo360n(int i) throws android.os.RemoteException;
    /* JADX INFO: renamed from: o */
    String mo361o(int i) throws android.os.RemoteException;
    /* JADX INFO: renamed from: p */
    void mo362p(int i) throws android.os.RemoteException;
    /* JADX INFO: renamed from: q */
    String mo363q(int i) throws android.os.RemoteException;
    public static abstract class Stub extends Binder implements IDvrService {
        public Stub() {
            attachInterface(this, "com.ankai.binddvr.IDvrService");
        }

        /* JADX INFO: renamed from: a */
        public static IDvrService m365a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ankai.binddvr.IDvrService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IDvrService)) ? new C0167a(iBinder) : (IDvrService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws android.os.RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.ankai.binddvr.IDvrService");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    Bundle bundleMo334a = mo334a(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    if (bundleMo334a != null) {
                        parcel2.writeInt(1);
                        bundleMo334a.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 2:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    int iMo333a = mo333a(parcel.readInt(), IDvrServiceCallback.Stub.m367a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(iMo333a);
                    return true;
                case 3:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    mo348b(parcel.readInt(), IDvrServiceCallback.Stub.m367a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    boolean zMo349b = mo349b(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo349b ? 1 : 0);
                    return true;
                case 5:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    int iMo351d = mo351d(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iMo351d);
                    return true;
                case 6:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    DvrConfig dvrConfigMo358k = mo358k(parcel.readInt());
                    parcel2.writeNoException();
                    if (dvrConfigMo358k != null) {
                        parcel2.writeInt(1);
                        dvrConfigMo358k.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 7:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    DvrSettings dvrSettingsMo354g = mo354g(parcel.readInt());
                    parcel2.writeNoException();
                    if (dvrSettingsMo354g != null) {
                        parcel2.writeInt(1);
                        dvrSettingsMo354g.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 8:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    DvrStatus dvrStatusMo359l = mo359l(parcel.readInt());
                    parcel2.writeNoException();
                    if (dvrStatusMo359l != null) {
                        parcel2.writeInt(1);
                        dvrStatusMo359l.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 9:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    String strMo361o = mo361o(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeString(strMo361o);
                    return true;
                case 10:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    String strMo335a = mo335a(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strMo335a);
                    return true;
                case 11:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    int iMo353f = mo353f(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iMo353f);
                    return true;
                case 12:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    int iMo352e = mo352e(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iMo352e);
                    return true;
                case 13:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    boolean zMo345a = mo345a(parcel.readInt(), parcel.readInt(), parcel.readInt() != 0 ? (Surface) Surface.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo345a ? 1 : 0);
                    return true;
                case 14:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    boolean zMo344a = mo344a(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo344a ? 1 : 0);
                    return true;
                case 15:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    boolean zMo355h = mo355h(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo355h ? 1 : 0);
                    return true;
                case 16:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    int iMo356i = mo356i(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iMo356i);
                    return true;
                case 17:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    mo347b(parcel.readInt(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 18:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    mo357j(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 19:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    mo336a(parcel.readInt(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 20:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    mo362p(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 21:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    boolean zMo350b = mo350b(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo350b ? 1 : 0);
                    return true;
                case 22:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    boolean zMo346a = mo346a(parcel.readInt(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo346a ? 1 : 0);
                    return true;
                case 23:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    String strMo360n = mo360n(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeString(strMo360n);
                    return true;
                case 24:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    String strMo363q = mo363q(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeString(strMo363q);
                    return true;
                case 25:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    mo340a(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.createByteArray());
                    parcel2.writeNoException();
                    return true;
                case 26:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    mo341a(parcel.readInt(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 27:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    mo338a(parcel.readInt(), parcel.readInt(), parcel.readInt(), IShareSrcCallback.Stub.m369a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 28:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    mo342a(parcel.readInt(), IShareSrcCallback.Stub.m369a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 29:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    mo339a(parcel.readInt(), parcel.readInt(), parcel.readInt(), IShareYUVCallback.Stub.m371a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 30:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    mo343a(parcel.readInt(), IShareYUVCallback.Stub.m371a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 31:
                    parcel.enforceInterface("com.ankai.binddvr.IDvrService");
                    mo337a(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.createByteArray(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* JADX INFO: renamed from: a */
        public static IDvrService m364a() {
            return C0167a.f309b;
        }

        /* JADX INFO: renamed from: com.ankai.binddvr.IDvrService$Stub$a */
        public static class C0167a implements IDvrService {

            /* JADX INFO: renamed from: b */
            public static IDvrService f309b;

            /* JADX INFO: renamed from: a */
            public IBinder f310a;

            public C0167a(IBinder iBinder) {
                this.f310a = iBinder;
            }

            @Override // com.ankai.binddvr.IDvrService
            /* JADX INFO: renamed from: a */
            public Bundle mo334a(Bundle bundle) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrService");
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f310a.transact(1, parcelObtain, parcelObtain2, 0) && Stub.m364a() != null) {
                        return f309b.mo334a(bundle);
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
                return this.f310a;
            }

            @Override // com.ankai.binddvr.IDvrService
            /* JADX INFO: renamed from: b */
            public void mo348b(int i, IDvrServiceCallback iDvrServiceCallback) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongBinder(iDvrServiceCallback != null ? iDvrServiceCallback.asBinder() : null);
                    if (this.f310a.transact(3, parcelObtain, parcelObtain2, 0) || Stub.m364a() == null) {
                        parcelObtain2.readException();
                    } else {
                        f309b.mo348b(i, iDvrServiceCallback);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrService
            /* JADX INFO: renamed from: e */
            public int mo352e(int i) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrService");
                    parcelObtain.writeInt(i);
                    if (!this.f310a.transact(12, parcelObtain, parcelObtain2, 0) && Stub.m364a() != null) {
                        return f309b.mo352e(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrService
            /* JADX INFO: renamed from: f */
            public int mo353f(int i) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrService");
                    parcelObtain.writeInt(i);
                    if (!this.f310a.transact(11, parcelObtain, parcelObtain2, 0) && Stub.m364a() != null) {
                        return f309b.mo353f(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrService
            /* JADX INFO: renamed from: g */
            public DvrSettings mo354g(int i) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrService");
                    parcelObtain.writeInt(i);
                    if (!this.f310a.transact(7, parcelObtain, parcelObtain2, 0) && Stub.m364a() != null) {
                        return f309b.mo354g(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? DvrSettings.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrService
            /* JADX INFO: renamed from: k */
            public DvrConfig mo358k(int i) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrService");
                    parcelObtain.writeInt(i);
                    if (!this.f310a.transact(6, parcelObtain, parcelObtain2, 0) && Stub.m364a() != null) {
                        return f309b.mo358k(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? DvrConfig.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrService
            /* JADX INFO: renamed from: l */
            public DvrStatus mo359l(int i) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrService");
                    parcelObtain.writeInt(i);
                    if (!this.f310a.transact(8, parcelObtain, parcelObtain2, 0) && Stub.m364a() != null) {
                        return f309b.mo359l(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? DvrStatus.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrService
            /* JADX INFO: renamed from: n */
            public String mo360n(int i) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrService");
                    parcelObtain.writeInt(i);
                    if (!this.f310a.transact(23, parcelObtain, parcelObtain2, 0) && Stub.m364a() != null) {
                        return f309b.mo360n(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrService
            /* JADX INFO: renamed from: o */
            public String mo361o(int i) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrService");
                    parcelObtain.writeInt(i);
                    if (!this.f310a.transact(9, parcelObtain, parcelObtain2, 0) && Stub.m364a() != null) {
                        return f309b.mo361o(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrService
            /* JADX INFO: renamed from: q */
            public String mo363q(int i) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrService");
                    parcelObtain.writeInt(i);
                    if (!this.f310a.transact(24, parcelObtain, parcelObtain2, 0) && Stub.m364a() != null) {
                        return f309b.mo363q(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrService
            /* JADX INFO: renamed from: b */
            public boolean mo350b(int i, String str) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    if (!this.f310a.transact(21, parcelObtain, parcelObtain2, 0) && Stub.m364a() != null) {
                        return f309b.mo350b(i, str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrService
            /* JADX INFO: renamed from: a */
            public int mo333a(int i, IDvrServiceCallback iDvrServiceCallback) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongBinder(iDvrServiceCallback != null ? iDvrServiceCallback.asBinder() : null);
                    if (!this.f310a.transact(2, parcelObtain, parcelObtain2, 0) && Stub.m364a() != null) {
                        return f309b.mo333a(i, iDvrServiceCallback);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrService
            /* JADX INFO: renamed from: a */
            public String mo335a(int i, String str) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    if (!this.f310a.transact(10, parcelObtain, parcelObtain2, 0) && Stub.m364a() != null) {
                        return f309b.mo335a(i, str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrService
            /* JADX INFO: renamed from: a */
            public boolean mo345a(int i, int i2, Surface surface) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (surface != null) {
                        parcelObtain.writeInt(1);
                        surface.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f310a.transact(13, parcelObtain, parcelObtain2, 0) && Stub.m364a() != null) {
                        return f309b.mo345a(i, i2, surface);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrService
            /* JADX INFO: renamed from: a */
            public boolean mo344a(int i, int i2) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (!this.f310a.transact(14, parcelObtain, parcelObtain2, 0) && Stub.m364a() != null) {
                        return f309b.mo344a(i, i2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrService
            /* JADX INFO: renamed from: a */
            public boolean mo346a(int i, String str, int i2) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i2);
                    if (!this.f310a.transact(22, parcelObtain, parcelObtain2, 0) && Stub.m364a() != null) {
                        return f309b.mo346a(i, str, i2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrService
            /* JADX INFO: renamed from: a */
            public void mo340a(int i, int i2, int i3, byte[] bArr) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeByteArray(bArr);
                    if (!this.f310a.transact(25, parcelObtain, parcelObtain2, 0) && Stub.m364a() != null) {
                        f309b.mo340a(i, i2, i3, bArr);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrService
            /* JADX INFO: renamed from: a */
            public void mo341a(int i, Bundle bundle) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrService");
                    parcelObtain.writeInt(i);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f310a.transact(26, parcelObtain, parcelObtain2, 0) && Stub.m364a() != null) {
                        f309b.mo341a(i, bundle);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrService
            /* JADX INFO: renamed from: a */
            public void mo338a(int i, int i2, int i3, IShareSrcCallback iShareSrcCallback) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeStrongBinder(iShareSrcCallback != null ? iShareSrcCallback.asBinder() : null);
                    if (!this.f310a.transact(27, parcelObtain, parcelObtain2, 0) && Stub.m364a() != null) {
                        f309b.mo338a(i, i2, i3, iShareSrcCallback);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrService
            /* JADX INFO: renamed from: a */
            public void mo342a(int i, IShareSrcCallback iShareSrcCallback) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongBinder(iShareSrcCallback != null ? iShareSrcCallback.asBinder() : null);
                    if (!this.f310a.transact(28, parcelObtain, parcelObtain2, 0) && Stub.m364a() != null) {
                        f309b.mo342a(i, iShareSrcCallback);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrService
            /* JADX INFO: renamed from: a */
            public void mo339a(int i, int i2, int i3, IShareYUVCallback iShareYUVCallback) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeStrongBinder(iShareYUVCallback != null ? iShareYUVCallback.asBinder() : null);
                    if (!this.f310a.transact(29, parcelObtain, parcelObtain2, 0) && Stub.m364a() != null) {
                        f309b.mo339a(i, i2, i3, iShareYUVCallback);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrService
            /* JADX INFO: renamed from: a */
            public void mo343a(int i, IShareYUVCallback iShareYUVCallback) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongBinder(iShareYUVCallback != null ? iShareYUVCallback.asBinder() : null);
                    if (!this.f310a.transact(30, parcelObtain, parcelObtain2, 0) && Stub.m364a() != null) {
                        f309b.mo343a(i, iShareYUVCallback);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ankai.binddvr.IDvrService
            /* JADX INFO: renamed from: a */
            public void mo337a(int i, int i2, int i3, int i4, int i5, byte[] bArr, int i6) throws android.os.RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ankai.binddvr.IDvrService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeInt(i5);
                    parcelObtain.writeByteArray(bArr);
                    parcelObtain.writeInt(i6);
                    try {
                        if (!this.f310a.transact(31, parcelObtain, parcelObtain2, 0) && Stub.m364a() != null) {
                            f309b.mo337a(i, i2, i3, i4, i5, bArr, i6);
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        } else {
                            parcelObtain2.readException();
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    } catch (Throwable th) {
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                }
            }
                    public void mo336a(int i, int i2, int i3) throws android.os.RemoteException {}
            public void mo347b(int i, int i2, int i3) throws android.os.RemoteException {}
            public boolean mo349b(int i) throws android.os.RemoteException { return false; }
            public int mo351d(int i) throws android.os.RemoteException { return 0; }
            public boolean mo355h(int i) throws android.os.RemoteException { return false; }
            public int mo356i(int i) throws android.os.RemoteException { return 0; }
            public void mo357j(int i) throws android.os.RemoteException {}
            public void mo362p(int i) throws android.os.RemoteException {}
        }
    }
}
