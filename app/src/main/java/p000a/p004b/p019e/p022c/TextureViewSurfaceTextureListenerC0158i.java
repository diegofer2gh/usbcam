package p000a.p004b.p019e.p022c;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.TextureView;
import com.ankai.dvr.service.ProxyService;
import p000a.p004b.p006b.p011f.C0080m;

/* JADX INFO: renamed from: a.b.e.c.i */
/* JADX INFO: compiled from: PreviewOne.java */
/* JADX INFO: loaded from: classes.dex */
public final class TextureViewSurfaceTextureListenerC0158i implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0157h.b f299a;

    public TextureViewSurfaceTextureListenerC0158i(C0157h.b bVar) {
        this.f299a = bVar;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(final SurfaceTexture surfaceTexture, int i, int i2) {
        C0157h.b bVar = this.f299a;
        if (bVar != null) {
            ((C0080m) bVar).m209a();
        }
        ((Handler) ProxyService.m695c()).post(new Runnable() { // from class: a.b.e.c.e
            @Override // java.lang.Runnable
            public final void run() {
                ProxyService.m695c().mo50b(surfaceTexture);
            }
        });
        C0157h.b bVar2 = this.f299a;
        if (bVar2 != null) {
            ((C0080m) bVar2).f199a.m517p();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(final SurfaceTexture surfaceTexture) {
        C0157h.b bVar = this.f299a;
        if (bVar != null) {
            ((C0080m) bVar).m209a();
        }
        ((Handler) ProxyService.m695c()).post(new Runnable() { // from class: a.b.e.c.d
            @Override // java.lang.Runnable
            public final void run() {
                ProxyService.m695c().mo43a(surfaceTexture);
            }
        });
        C0157h.b bVar2 = this.f299a;
        if (bVar2 == null) {
            return false;
        }
        ((C0080m) bVar2).f199a.m517p();
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
