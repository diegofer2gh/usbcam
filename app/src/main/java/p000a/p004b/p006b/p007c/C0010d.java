package p000a.p004b.p006b.p007c;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import p000a.p001a.p002a.p003a.C0000a;
import p000a.p004b.p023f.C0161c;

/* JADX INFO: renamed from: a.b.b.c.d */
/* JADX INFO: compiled from: Stroage.java */
/* JADX INFO: loaded from: classes.dex */
public class C0010d {
    /* JADX INFO: renamed from: a */
    public static File m99a(File file, String str) {
        File file2 = new File(file, str);
        if (!file2.exists()) {
            file2.mkdirs();
        } else if (!file2.isDirectory()) {
            file2.delete();
            file2.mkdirs();
        }
        return file2;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m110b(String str) {
        StringBuilder sbM0a = C0000a.m0a("/system/lib/");
        sbM0a.append(m103a(str));
        return new File(sbM0a.toString()).exists();
    }

    /* JADX INFO: renamed from: c */
    public static File m112c() {
        return m99a(Environment.getExternalStorageDirectory(), "MyDvr");
    }

    /* JADX WARN: Code duplicated, block: B:122:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:95:0x00cf A[EXC_TOP_SPLITTER, PHI: r14
      0x00cf: PHI (r14v2 java.util.zip.ZipFile) = 
      (r14v4 java.util.zip.ZipFile)
      (r14v5 java.util.zip.ZipFile)
      (r14v5 java.util.zip.ZipFile)
      (r14v5 java.util.zip.ZipFile)
     binds: [B:60:0x00cd, B:20:0x006d, B:22:0x0073, B:24:0x007d] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public static void m115d(String str) {
        try {
            Log.d("app", "load: " + str);
            System.loadLibrary(str);
        } catch (UnsatisfiedLinkError e) {
            e.printStackTrace();
            Application application = C0161c.m310a();
            if (application == null) {
                return;
            }
            String packageCodePath = application.getPackageCodePath();
            String[] abis = Build.VERSION.SDK_INT >= 21
                    ? Build.SUPPORTED_ABIS
                    : new String[]{Build.CPU_ABI, Build.CPU_ABI2};
            File dir = application.getDir("libs", 0);
            for (String abi : abis) {
                File file = new File(dir, m103a(str));
                if (file.exists()) {
                    file.delete();
                }
                if (!extractLibrary(packageCodePath, m104a(str, abi), file)) {
                    continue;
                }
                String absolutePath = file.getAbsolutePath();
                try {
                    Log.d("app", "load " + abi + ": " + absolutePath);
                    System.load(absolutePath);
                    return;
                } catch (UnsatisfiedLinkError e3) {
                    e3.printStackTrace();
                }
            }
        }
    }

    /** Copies one entry of the APK to [target]; false when it is missing or empty. */
    private static boolean extractLibrary(String packageCodePath, String entryName, File target) {
        ZipFile zipFile = null;
        InputStream inputStream = null;
        FileOutputStream outputStream = null;
        try {
            zipFile = new ZipFile(packageCodePath);
            ZipEntry entry = zipFile.getEntry(entryName);
            if (entry == null || entry.isDirectory() || entry.getSize() <= 0) {
                return false;
            }
            inputStream = zipFile.getInputStream(entry);
            outputStream = new FileOutputStream(target);
            byte[] buffer = new byte[1024];
            int count;
            while ((count = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, count);
            }
            outputStream.flush();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        } finally {
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (IOException unused) {
                }
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
            }
            if (zipFile != null) {
                try {
                    zipFile.close();
                } catch (IOException unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m114c(String str) {
        StringBuilder sbM0a = C0000a.m0a("/system/lib64/");
        sbM0a.append(m103a(str));
        return new File(sbM0a.toString()).exists();
    }

    /* JADX INFO: renamed from: b */
    public static File m107b() {
        return m99a(m112c(), "crash");
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m111b(File file) {
        FileInputStream fileInputStream = null;
        try {
            fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[(int) file.length()];
            int offset = 0;
            while (offset < bArr.length) {
                int count = fileInputStream.read(bArr, offset, bArr.length - offset);
                if (count == -1) {
                    break;
                }
                offset += count;
            }
            return bArr;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        } finally {
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m106a(File file, byte[] bArr) {
        FileOutputStream fileOutputStream = null;
        try {
            fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(bArr);
            fileOutputStream.flush();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m113c(Context context, String str) {
        ZipFile zipFile = null;
        try {
            zipFile = new ZipFile(context.getPackageCodePath());
            String[] abis = Build.VERSION.SDK_INT >= 21
                    ? Build.SUPPORTED_ABIS
                    : new String[]{Build.CPU_ABI, Build.CPU_ABI2};
            for (String abi : abis) {
                ZipEntry entry = zipFile.getEntry(m104a(str, abi));
                if (entry != null && !entry.isDirectory() && entry.getSize() > 0) {
                    return true;
                }
            }
            return false;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        } finally {
            if (zipFile != null) {
                try {
                    zipFile.close();
                } catch (IOException unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m103a(String str) {
        return "lib" + str + ".so";
    }

    /* JADX INFO: renamed from: a */
    public static File m98a() {
        return m99a(m112c(), "apk");
    }

    /* JADX INFO: renamed from: a */
    public static String m104a(String str, String str2) {
        return "lib/" + str2 + "/" + m103a(str);
    }

    /* JADX INFO: renamed from: b */
    public static String m109b(Context context) {
        String packageName = context.getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            return "";
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            return packageInfo == null ? "" : packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m97a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
            if (packageInfo == null) {
                return 0;
            }
            return packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public static <T> T m108b(Context context, String str) {
        try {
            return (T) context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.get(str);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m96a(Context context) {
        return m97a(context, context.getPackageName());
    }

    /* JADX INFO: renamed from: a */
    public static String m100a(long j) {
        if (j < 0) {
            return String.valueOf(j);
        }
        if (j < 1024) {
            return String.format(Locale.getDefault(), "%.2fB", Double.valueOf(j));
        }
        if (j < 1048576) {
            Locale locale = Locale.getDefault();
            double d = j;
            Double.isNaN(d);
            return String.format(locale, "%.2fKB", Double.valueOf(d / 1024.0d));
        }
        if (j < 1073741824) {
            Locale locale2 = Locale.getDefault();
            double d2 = j;
            Double.isNaN(d2);
            return String.format(locale2, "%.2fMB", Double.valueOf(d2 / 1048576.0d));
        }
        Locale locale3 = Locale.getDefault();
        double d3 = j;
        Double.isNaN(d3);
        return String.format(locale3, "%.2fGB", Double.valueOf(d3 / 1.073741824E9d));
    }

    /* JADX INFO: renamed from: a */
    public static String m105a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() < 2) {
                sb.append(0);
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m102a(File file) {
        FileInputStream fileInputStream = null;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[8192];
            int count;
            while ((count = fileInputStream.read(bArr)) != -1) {
                messageDigest.update(bArr, 0, count);
            }
            return m105a(messageDigest.digest());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m116d(Context context, String str) {
        InputStream inputStream = null;
        try {
            inputStream = context.getResources().getAssets().open(str);
            byte[] bArr = new byte[inputStream.available()];
            int offset = 0;
            while (offset < bArr.length) {
                int count = inputStream.read(bArr, offset, bArr.length - offset);
                if (count == -1) {
                    break;
                }
                offset += count;
            }
            return bArr;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        } finally {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m101a(Context context, String str, String str2) {
        byte[] bArrM116d = m116d(context, str);
        if (bArrM116d == null) {
            return null;
        }
        try {
            return new String(bArrM116d, str2);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return null;
        }
    }
}
