package p000a.p004b.p019e.p022c;

import android.content.Context;
import android.media.AudioManager;

/* JADX INFO: renamed from: a.b.e.c.f */
/* JADX INFO: compiled from: AudioFocus.java */
/* JADX INFO: loaded from: classes.dex */
public class C0155f {

    /* JADX INFO: renamed from: a */
    public static AudioManager.OnAudioFocusChangeListener f296a = new AudioManager.OnAudioFocusChangeListener() { // from class: a.b.e.c.a
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public final void onAudioFocusChange(int i) {
            C0155f.m299a(i);
        }
    };

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m299a(int i) {
        if (i == -3 || i != -2) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m300a(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        return audioManager != null && 1 == audioManager.abandonAudioFocus(f296a);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m301b(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        return audioManager != null && 1 == audioManager.requestAudioFocus(f296a, 3, 1);
    }
}
