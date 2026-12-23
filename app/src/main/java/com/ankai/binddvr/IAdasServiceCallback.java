package com.ankai.binddvr;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.ankai.coreadas.ProcessResult;

/* JADX INFO: loaded from: classes.dex */
public interface IAdasServiceCallback extends IInterface {

    public static class Default implements IAdasServiceCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
                public void m327a(int i) throws android.os.RemoteException {}
            public void m328a(ProcessResult processResult) throws android.os.RemoteException {}
            public void m329a(boolean z, boolean z2) throws android.os.RemoteException {}
            public void m330c(int i) throws android.os.RemoteException {}
            public void m331m(int i) throws android.os.RemoteException {}
        }

    public static abstract class Stub extends Binder implements IAdasServiceCallback {

        /* JADX INFO: renamed from: com.ankai.binddvr.IAdasServiceCallback$Stub$a */
        public static class C0166a implements IAdasServiceCallback {

            /* JADX INFO: renamed from: a */
            public IBinder f308a;

            public C0166a(IBinder iBinder) {
                this.f308a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f308a;
            }
                    public void m327a(int i) throws android.os.RemoteException {}
            public void m328a(ProcessResult processResult) throws android.os.RemoteException {}
            public void m329a(boolean z, boolean z2) throws android.os.RemoteException {}
            public void m330c(int i) throws android.os.RemoteException {}
            public void m331m(int i) throws android.os.RemoteException {}
        }

        public Stub() {
            attachInterface(this, "com.ankai.binddvr.IAdasServiceCallback");
        }

        /* JADX INFO: renamed from: a */
        public static IAdasServiceCallback m332a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ankai.binddvr.IAdasServiceCallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IAdasServiceCallback)) ? new C0166a(iBinder) : (IAdasServiceCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws android.os.RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.ankai.binddvr.IAdasServiceCallback");
                m327a(parcel.readInt());
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface("com.ankai.binddvr.IAdasServiceCallback");
                m330c(parcel.readInt());
                return true;
            }
            if (i == 3) {
                parcel.enforceInterface("com.ankai.binddvr.IAdasServiceCallback");
                m329a(parcel.readInt() != 0, parcel.readInt() != 0);
                return true;
            }
            if (i == 4) {
                parcel.enforceInterface("com.ankai.binddvr.IAdasServiceCallback");
                m331m(parcel.readInt());
                return true;
            }
            if (i == 5) {
                parcel.enforceInterface("com.ankai.binddvr.IAdasServiceCallback");
                m328a(parcel.readInt() != 0 ? ProcessResult.CREATOR.createFromParcel(parcel) : null);
                return true;
            }
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString("com.ankai.binddvr.IAdasServiceCallback");
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    void m327a(int i) throws android.os.RemoteException;
    /* JADX INFO: renamed from: a */
    void m328a(ProcessResult processResult) throws android.os.RemoteException;
    /* JADX INFO: renamed from: a */
    void m329a(boolean z, boolean z2) throws android.os.RemoteException;
    /* JADX INFO: renamed from: c */
    void m330c(int i) throws android.os.RemoteException;
    /* JADX INFO: renamed from: m */
    void m331m(int i) throws android.os.RemoteException;
}
