package p000a.p004b.p017d;

import android.content.Context;
import android.os.Environment;
import android.os.storage.StorageManager;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p000a.p001a.p002a.p003a.C0000a;
import p000a.p004b.p023f.C0159a;

/* JADX INFO: renamed from: a.b.d.a */
/* JADX INFO: compiled from: DvrFilenameUtils.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0102a {

    /* JADX INFO: renamed from: a */
    public static Map<String, Integer> f272a;

    /* JADX INFO: renamed from: b */
    public static Map<String, Integer> f273b;

    static {
        C0159a.m309a();
        f272a = new HashMap();
        m242b("{\"akfile\":0,\"yzfile\":1,\"jrfile\":2}");
    }

    /* JADX INFO: renamed from: a */
    public static String m240a(String str) {
        if (str == null) {
            return null;
        }
        if (f273b == null) {
            return str;
        }
        Integer num = f272a.get(str.substring(str.lastIndexOf("/") + 1).toLowerCase());
        if (num == null) {
            return str;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("dvr", str);
            jSONObject.put("week", num);
            return jSONObject.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "{\"week\":" + num + ",\"dvr\":\"" + str + "\"}";
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m242b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    map.put(next, Integer.valueOf(jSONObject.getInt(next)));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
            if (f273b != null) {
                f273b.clear();
            }
            f273b = f272a;
            f272a = map;
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m239a(File file, String str) {
        File[] fileArrListFiles;
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length <= 8) {
            for (File file2 : fileArrListFiles) {
                if (file2.isFile() && file2.length() > 0 && file2.getName().equalsIgnoreCase(str)) {
                    return file2.getAbsolutePath();
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static String m238a(Context context, String str) {
        File file = new File(str);
        String str2 = null;
        if (!file.exists() || !file.isDirectory()) {
            return null;
        }
        Iterator<Map.Entry<String, Integer>> it = f272a.entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            StringBuilder sbM0a = C0000a.m0a("Android/data/");
            sbM0a.append(context.getPackageName());
            String strM239a = m239a(new File(file, sbM0a.toString()), key);
            if (strM239a != null || (strM239a = m239a(file, key)) != null) {
                return strM239a;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length > 8) {
                str2 = strM239a;
            } else {
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        StringBuilder sbM0a2 = C0000a.m0a("Android/data/");
                        sbM0a2.append(context.getPackageName());
                        strM239a = m239a(new File(file2, sbM0a2.toString()), key);
                        if (strM239a != null || (strM239a = m239a(file2, key)) != null) {
                            break;
                        }
                    }
                }
                str2 = strM239a;
                if (str2 != null) {
                    return str2;
                }
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList<String> m241a(Context context) {
        String[] strArr;
        boolean z;
        String str;
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList arrayList2 = new ArrayList();
        ArrayList<String> arrayList3 = new ArrayList();
        StorageManager storageManager = (StorageManager) context.getSystemService("storage");
        try {
            strArr = (String[]) storageManager.getClass().getMethod("getVolumePaths", new Class[0]).invoke(storageManager, new Object[0]);
        } catch (Exception e) {
            e.printStackTrace();
            strArr = null;
        }
        if (strArr != null) {
            String absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
            for (String str2 : strArr) {
                StorageManager storageManager2 = (StorageManager) context.getSystemService("storage");
                try {
                    str = (String) storageManager2.getClass().getMethod("getVolumeState", String.class).invoke(storageManager2, str2);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    str = null;
                }
                if ("mounted".equals(str) && !str2.equals(absolutePath)) {
                    arrayList3.add(str2);
                }
            }
        }
        for (String str3 : arrayList3) {
            File file = new File(str3 + "/LOST.DIR");
            if (!file.exists() || !file.isDirectory()) {
                z = false;
                break;
            }
            int i = 0;
            while (true) {
                if (i >= arrayList2.size()) {
                    z = false;
                    break;
                }
                File file2 = new File(((String) arrayList2.get(i)) + "/LOST.DIR");
                if (file2.exists() && file2.isDirectory() && file.lastModified() > file2.lastModified()) {
                    arrayList2.add(i, str3);
                    z = true;
                    break;
                }
                i++;
            }
            if (!z) {
                arrayList2.add(str3);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            String strM238a = m238a(context, (String) it.next());
            if (strM238a != null) {
                arrayList.add(strM238a);
            }
        }
        return arrayList;
    }
}
