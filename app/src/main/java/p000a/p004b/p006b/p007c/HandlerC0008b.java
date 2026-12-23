package p000a.p004b.p006b.p007c;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

/* JADX INFO: renamed from: a.b.b.c.b */
/* JADX INFO: compiled from: HandlerThreadHandler.java */
/* JADX INFO: loaded from: classes.dex */
public class HandlerC0008b extends Handler {
    public HandlerC0008b(Looper looper) {
        super(looper);
    }

    /* JADX INFO: renamed from: a */
    public static final HandlerC0008b m94a(String str) {
        HandlerThread handlerThread = new HandlerThread(str);
        handlerThread.start();
        return new HandlerC0008b(handlerThread.getLooper());
    }
}
