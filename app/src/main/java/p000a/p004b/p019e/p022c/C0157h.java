package p000a.p004b.p019e.p022c;

import android.content.Context;
import android.os.Handler;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.ViewGroup;
import com.ankai.dvr.service.ProxyService;
import java.util.HashMap;
import p000a.p004b.p006b.p011f.C0080m;

/* JADX INFO: renamed from: a.b.e.c.h */
/* JADX INFO: compiled from: PreviewOne.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0157h {

    /* JADX INFO: renamed from: a */
    public static HashMap<String, ViewGroup> f297a = new HashMap<>();

    /* JADX INFO: renamed from: a.b.e.c.h$a */
    /* JADX INFO: compiled from: PreviewOne.java */
    public static class a implements SurfaceHolder.Callback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ b f298a;

        public a(b bVar) {
            this.f298a = bVar;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(final SurfaceHolder surfaceHolder) {
            b bVar = this.f298a;
            if (bVar != null) {
                ((C0080m) bVar).m209a();
            }
            ((Handler) ProxyService.m695c()).post(new Runnable() { // from class: a.b.e.c.b
                @Override // java.lang.Runnable
                public final void run() {
                    ProxyService.m695c().mo51b(surfaceHolder);
                }
            });
            b bVar2 = this.f298a;
            if (bVar2 != null) {
                ((C0080m) bVar2).f199a.m517p();
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(final SurfaceHolder surfaceHolder) {
            b bVar = this.f298a;
            if (bVar != null) {
                ((C0080m) bVar).f199a.m519r();
            }
            ((Handler) ProxyService.m695c()).post(new Runnable() { // from class: a.b.e.c.c
                @Override // java.lang.Runnable
                public final void run() {
                    ProxyService.m695c().mo44a(surfaceHolder);
                }
            });
            b bVar2 = this.f298a;
            if (bVar2 != null) {
                ((C0080m) bVar2).m210b();
            }
        }
    }

    /* JADX INFO: renamed from: a.b.e.c.h$b */
    /* JADX INFO: compiled from: PreviewOne.java */
    public interface b {
    }

    /* JADX INFO: renamed from: a */
    public static SurfaceView m302a(Context context, ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams, b bVar) {
        String string = context.toString();
        if (f297a.containsKey(string)) {
            return null;
        }
        f297a.put(string, viewGroup);
        SurfaceView surfaceView = new SurfaceView(context);
        surfaceView.getHolder().addCallback(new a(bVar));
        surfaceView.setLayoutParams(layoutParams);
        viewGroup.addView(surfaceView);
        return surfaceView;
    }

    /* JADX INFO: renamed from: a */
    public static TextureView m303a(Context context, ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams) {
        String string = context.toString();
        if (f297a.containsKey(string)) {
            return null;
        }
        f297a.put(string, viewGroup);
        TextureView textureView = new TextureView(context);
        textureView.setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC0158i(null));
        textureView.setLayoutParams(layoutParams);
        viewGroup.addView(textureView);
        return textureView;
    }

    /* JADX INFO: renamed from: a */
    public static void m304a(Context context) {
        ViewGroup viewGroupRemove = f297a.remove(context.toString());
        if (viewGroupRemove != null) {
            viewGroupRemove.removeAllViews();
        }
    }
}
