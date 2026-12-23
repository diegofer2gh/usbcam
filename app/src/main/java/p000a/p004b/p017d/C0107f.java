package p000a.p004b.p017d;

import android.os.Build;
import android.os.MemoryFile;
import android.os.ParcelFileDescriptor;
import java.io.FileDescriptor;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p000a.p004b.p023f.C0159a;

/* JADX INFO: renamed from: a.b.d.f */
/* JADX INFO: compiled from: Share.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0107f {

    /* JADX INFO: renamed from: a */
    public MemoryFile f283a;

    /* JADX INFO: renamed from: b */
    public byte[] f284b;

    /* JADX INFO: renamed from: c */
    public byte[] f285c;

    static {
        C0159a.m309a();
    }

    /* JADX INFO: renamed from: a */
    public boolean m258a(ParcelFileDescriptor parcelFileDescriptor, int i) {
        if (parcelFileDescriptor != null) {
            try {
                try {
                    FileDescriptor fileDescriptor = parcelFileDescriptor.getFileDescriptor();
                    MemoryFile memoryFile = new MemoryFile(null, 1);
                    memoryFile.close();
                    if (Build.VERSION.SDK_INT >= 27) {
                        Class<?> cls = Class.forName("android.os.SharedMemory");
                        Constructor<?> declaredConstructor = cls.getDeclaredConstructor(FileDescriptor.class);
                        declaredConstructor.setAccessible(true);
                        Object objNewInstance = declaredConstructor.newInstance(fileDescriptor);
                        Method declaredMethod = cls.getDeclaredMethod("mapReadWrite", new Class[0]);
                        declaredMethod.setAccessible(true);
                        Object objInvoke = declaredMethod.invoke(objNewInstance, new Object[0]);
                        Field declaredField = MemoryFile.class.getDeclaredField("mSharedMemory");
                        declaredField.setAccessible(true);
                        declaredField.set(memoryFile, objNewInstance);
                        Field declaredField2 = MemoryFile.class.getDeclaredField("mMapping");
                        declaredField2.setAccessible(true);
                        declaredField2.set(memoryFile, objInvoke);
                    } else {
                        Field declaredField3 = MemoryFile.class.getDeclaredField("mFD");
                        declaredField3.setAccessible(true);
                        declaredField3.set(memoryFile, fileDescriptor);
                        Field declaredField4 = MemoryFile.class.getDeclaredField("mLength");
                        declaredField4.setAccessible(true);
                        declaredField4.set(memoryFile, Integer.valueOf(i));
                        Method declaredMethod2 = MemoryFile.class.getDeclaredMethod("native_mmap", FileDescriptor.class, Integer.TYPE, Integer.TYPE);
                        declaredMethod2.setAccessible(true);
                        Object objInvoke2 = declaredMethod2.invoke(memoryFile, fileDescriptor, Integer.valueOf(i), 1);
                        Field declaredField5 = MemoryFile.class.getDeclaredField("mAddress");
                        declaredField5.setAccessible(true);
                        declaredField5.set(memoryFile, objInvoke2);
                    }
                    this.f283a = memoryFile;
                    if (this.f283a != null) {
                        this.f284b = new byte[20];
                        this.f285c = new byte[i - 20];
                    }
                    return true;
                } catch (Exception e) {
                    e.printStackTrace();
                    if (this.f283a != null) {
                        this.f284b = new byte[20];
                        this.f285c = new byte[i - 20];
                    }
                    return false;
                }
            } catch (Throwable th) {
                if (this.f283a != null) {
                    this.f284b = new byte[20];
                    this.f285c = new byte[i - 20];
                }
                throw th;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m257a(MemoryFile memoryFile, int i) {
        this.f283a = memoryFile;
        if (this.f283a != null) {
            this.f284b = new byte[20];
            this.f285c = new byte[i - 20];
        }
    }

    /* JADX INFO: renamed from: a */
    public void m256a() {
        MemoryFile memoryFile = this.f283a;
        if (memoryFile != null) {
            try {
                try {
                    memoryFile.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                this.f283a = null;
            } catch (Throwable th) {
                this.f283a = null;
                throw th;
            }
        }
        this.f284b = null;
        this.f285c = null;
    }

    /* JADX INFO: renamed from: a */
    public static ParcelFileDescriptor m255a(MemoryFile memoryFile) {
        if (memoryFile == null) {
            return null;
        }
        try {
            return ParcelFileDescriptor.dup((FileDescriptor) MemoryFile.class.getDeclaredMethod("getFileDescriptor", new Class[0]).invoke(memoryFile, new Object[0]));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
