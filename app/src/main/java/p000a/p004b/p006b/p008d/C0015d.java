package p000a.p004b.p006b.p008d;

import com.ankai.coredvr.MediaItem;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p000a.p004b.p006b.p007c.C0010d;
import p000a.p004b.p006b.p007c.EnumC0011e;

/* JADX INFO: renamed from: a.b.b.d.d */
/* JADX INFO: compiled from: PlaybackManager.java */
/* JADX INFO: loaded from: classes.dex */
public class C0015d {

    /* JADX INFO: renamed from: c */
    public static final Object f86c = C0015d.class;

    /* JADX INFO: renamed from: d */
    public static C0015d f87d;

    /* JADX INFO: renamed from: a */
    public HashMap<String, List<MediaItem>> f88a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    public HashMap<String, Boolean> f89b = new HashMap<>();

    /* JADX INFO: renamed from: b */
    public static C0015d m122b() {
        if (f87d == null) {
            synchronized (f86c) {
                if (f87d == null) {
                    f87d = new C0015d();
                }
            }
        }
        return f87d;
    }

    /* JADX INFO: renamed from: a */
    public void m127a(int i, List<MediaItem> list) {
        if (list != null) {
            for (MediaItem mediaItem : list) {
                if (mediaItem.m655i()) {
                    m129b(i, EnumC0011e.IMAGE).add(mediaItem);
                } else if (mediaItem.m654h()) {
                    m129b(i, EnumC0011e.LOCK).add(mediaItem);
                } else {
                    m129b(i, EnumC0011e.UNLOCK).add(mediaItem);
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m130c(int i, EnumC0011e enumC0011e) {
        String strM124a = m124a(i, enumC0011e);
        if (this.f89b.get(strM124a) == null) {
            this.f89b.put(strM124a, true);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m126a(int i) {
        String str = "_" + i;
        for (Map.Entry<String, List<MediaItem>> entry : this.f88a.entrySet()) {
            if (entry.getKey().endsWith(str)) {
                entry.getValue().clear();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public List<MediaItem> m129b(int i, EnumC0011e enumC0011e) {
        String strM124a = m124a(i, enumC0011e);
        List<MediaItem> list = this.f88a.get(strM124a);
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        this.f88a.put(strM124a, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public void m125a() {
        File[] fileArrListFiles = C0010d.m99a(C0010d.m112c(), "tmp").listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            return;
        }
        for (File file : fileArrListFiles) {
            file.delete();
        }
    }

    /* JADX INFO: renamed from: a */
    public String m124a(int i, EnumC0011e enumC0011e) {
        return enumC0011e.name() + "_" + i;
    }

    /* JADX INFO: renamed from: a */
    public void m128a(List<MediaItem> list, MediaItem mediaItem) {
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                if (mediaItem.m645b() > list.get(i).m645b()) {
                    list.add(i, mediaItem);
                    mediaItem = null;
                    break;
                }
            }
            if (mediaItem != null) {
                list.add(mediaItem);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public int m123a(List<MediaItem> list, int i) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (list.get(i2).m645b() == i) {
                return i2;
            }
        }
        return 0;
    }
}
