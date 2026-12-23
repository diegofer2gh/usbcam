package com.ankai.util;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class XFileProvider extends ContentProvider {

    /* JADX INFO: renamed from: b */
    public static final String[] f678b = {"_display_name", "_size"};

    /* JADX INFO: renamed from: c */
    public static final File f679c = new File("/");

    /* JADX INFO: renamed from: d */
    public static HashMap<String, InterfaceC0222a> f680d = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public InterfaceC0222a f681a;

    /* JADX INFO: renamed from: com.ankai.util.XFileProvider$a */
    public interface InterfaceC0222a {
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC0222a m697a(Context context, String str) {
        InterfaceC0222a interfaceC0222aM698b;
        synchronized (f680d) {
            interfaceC0222aM698b = f680d.get(str);
            if (interfaceC0222aM698b == null) {
                interfaceC0222aM698b = m698b(context, str);
                f680d.put(str, interfaceC0222aM698b);
            }
        }
        return interfaceC0222aM698b;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC0222a m698b(Context context, String str) {
        C0223b c0223b = new C0223b(str);
        ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(str, 128);
        if (providerInfoResolveContentProvider == null) {
            throw new IllegalArgumentException("Couldn't find meta-data for provider with authority " + str);
        }
        XmlResourceParser xmlResourceParserLoadXmlMetaData = providerInfoResolveContentProvider.loadXmlMetaData(context.getPackageManager(), "android.support.FILE_PROVIDER_PATHS");
        if (xmlResourceParserLoadXmlMetaData == null) {
            throw new IllegalArgumentException("Missing android.support.FILE_PROVIDER_PATHS meta-data");
        }
        while (true) {
            int next;
            try {
                next = xmlResourceParserLoadXmlMetaData.next();
            } catch (IOException | XmlPullParserException e) {
                throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e);
            }
            if (next == 1) {
                return c0223b;
            }
            if (next == 2) {
                String name = xmlResourceParserLoadXmlMetaData.getName();
                File externalCacheDir = null;
                String attributeValue = xmlResourceParserLoadXmlMetaData.getAttributeValue(null, "name");
                String attributeValue2 = xmlResourceParserLoadXmlMetaData.getAttributeValue(null, "path");
                if ("root-path".equals(name)) {
                    externalCacheDir = f679c;
                } else if ("files-path".equals(name)) {
                    externalCacheDir = context.getFilesDir();
                } else if ("cache-path".equals(name)) {
                    externalCacheDir = context.getCacheDir();
                } else if ("external-path".equals(name)) {
                    externalCacheDir = Environment.getExternalStorageDirectory();
                } else if ("external-files-path".equals(name)) {
                    externalCacheDir = context.getExternalFilesDir(null);
                } else if ("external-cache-path".equals(name)) {
                    externalCacheDir = context.getExternalCacheDir();
                } else if (Build.VERSION.SDK_INT >= 21 && "external-media-path".equals(name)) {
                    File[] externalMediaDirs = context.getExternalMediaDirs();
                    if (externalMediaDirs.length > 0) {
                        externalCacheDir = externalMediaDirs[0];
                    }
                }
                if (externalCacheDir != null) {
                    for (String str2 : new String[]{attributeValue2}) {
                        if (str2 != null) {
                            externalCacheDir = new File(externalCacheDir, str2);
                        }
                    }
                    if (TextUtils.isEmpty(attributeValue)) {
                        throw new IllegalArgumentException("Name must not be empty");
                    }
                    try {
                        c0223b.f683b.put(attributeValue, externalCacheDir.getCanonicalFile());
                    } catch (IOException e) {
                        throw new IllegalArgumentException("Failed to resolve canonical path for " + externalCacheDir, e);
                    }
                } else {
                    continue;
                }
            }
        }
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        if (providerInfo.exported) {
            throw new SecurityException("Provider must not be exported");
        }
        if (!providerInfo.grantUriPermissions) {
            throw new SecurityException("Provider must grant uri permissions");
        }
        this.f681a = m697a(context, providerInfo.authority);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return ((C0223b) this.f681a).m700a(uri).delete() ? 1 : 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        File fileM700a = ((C0223b) this.f681a).m700a(uri);
        int iLastIndexOf = fileM700a.getName().lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return "application/octet-stream";
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileM700a.getName().substring(iLastIndexOf + 1));
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("No external inserts");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) throws java.io.FileNotFoundException {
        int i;
        File fileM700a = ((C0223b) this.f681a).m700a(uri);
        if ("r".equals(str)) {
            i = 268435456;
        } else if ("w".equals(str) || "wt".equals(str)) {
            i = 738197504;
        } else if ("wa".equals(str)) {
            i = 704643072;
        } else if ("rw".equals(str)) {
            i = 939524096;
        } else {
            if (!"rwt".equals(str)) {
                throw new IllegalArgumentException("Invalid mode: " + str);
            }
            i = 1006632960;
        }
        return ParcelFileDescriptor.open(fileM700a, i);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i;
        File fileM700a = ((C0223b) this.f681a).m700a(uri);
        if (strArr == null) {
            strArr = f678b;
        }
        String[] strArr3 = new String[strArr.length];
        Object[] objArr = new Object[strArr.length];
        int i2 = 0;
        for (String str3 : strArr) {
            if ("_display_name".equals(str3)) {
                strArr3[i2] = "_display_name";
                objArr[i2] = fileM700a.getName();
                i2++;
            } else if ("_size".equals(str3)) {
                strArr3[i2] = "_size";
                objArr[i2] = Long.valueOf(fileM700a.length());
                i2++;
            }
        }
        String[] strArr4 = new String[i2];
        System.arraycopy(strArr3, 0, strArr4, 0, i2);
        Object[] objArr2 = new Object[i2];
        System.arraycopy(objArr, 0, objArr2, 0, i2);
        MatrixCursor matrixCursor = new MatrixCursor(strArr4, 1);
        matrixCursor.addRow(objArr2);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("No external updates");
    }

    /* JADX INFO: renamed from: com.ankai.util.XFileProvider$b */
    public static class C0223b implements InterfaceC0222a {

        /* JADX INFO: renamed from: a */
        public final String f682a;

        /* JADX INFO: renamed from: b */
        public final HashMap<String, File> f683b = new HashMap<>();

        public C0223b(String str) {
            this.f682a = str;
        }

        /* JADX INFO: renamed from: a */
        public Uri m699a(File file) {
            try {
                String canonicalPath = file.getCanonicalPath();
                Map.Entry<String, File> entry = null;
                for (Map.Entry<String, File> entry2 : this.f683b.entrySet()) {
                    String path = entry2.getValue().getPath();
                    if (canonicalPath.startsWith(path) && (entry == null || path.length() > entry.getValue().getPath().length())) {
                        entry = entry2;
                    }
                }
                if (entry == null) {
                    throw new IllegalArgumentException("Failed to find configured root that contains " + canonicalPath);
                }
                String path2 = entry.getValue().getPath();
                return new Uri.Builder().scheme("content").authority(this.f682a).encodedPath(Uri.encode(entry.getKey()) + '/' + Uri.encode(path2.endsWith("/") ? canonicalPath.substring(path2.length()) : canonicalPath.substring(path2.length() + 1), "/")).build();
            } catch (IOException unused) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file);
            }
        }

        /* JADX INFO: renamed from: a */
        public File m700a(Uri uri) {
            String encodedPath = uri.getEncodedPath();
            int iIndexOf = encodedPath.indexOf(47, 1);
            String strDecode = Uri.decode(encodedPath.substring(1, iIndexOf));
            String strDecode2 = Uri.decode(encodedPath.substring(iIndexOf + 1));
            File file = this.f683b.get(strDecode);
            if (file != null) {
                File file2 = new File(file, strDecode2);
                try {
                    File canonicalFile = file2.getCanonicalFile();
                    if (canonicalFile.getPath().startsWith(file.getPath())) {
                        return canonicalFile;
                    }
                    throw new SecurityException("Resolved path jumped beyond configured root");
                } catch (IOException unused) {
                    throw new IllegalArgumentException("Failed to resolve canonical path for " + file2);
                }
            }
            throw new IllegalArgumentException("Unable to find configured root for " + uri);
        }
    }
}
