package defpackage;

import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class spy implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ tpy b;

    public spy(tpy tpyVar) {
        this.b = tpyVar;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        chj.D("TextureViewImpl", "SurfaceTexture available. Size: " + i + "x" + i2);
        tpy tpyVar = this.b;
        tpyVar.f = surfaceTexture;
        if (tpyVar.g == null) {
            tpyVar.h();
            return;
        }
        tpyVar.h.getClass();
        chj.D("TextureViewImpl", "Surface invalidated " + tpyVar.h);
        tpyVar.h.k.a();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        tpy tpyVar = this.b;
        tpyVar.f = null;
        ww3 ww3Var = tpyVar.g;
        if (ww3Var == null) {
            chj.D("TextureViewImpl", "SurfaceTexture about to be destroyed");
            return true;
        }
        phm phmVar = new phm(this, surfaceTexture, false, (byte) 28);
        ww3Var.k(new b6e(ww3Var, phmVar, (byte) 0), tpyVar.e.getContext().getMainExecutor());
        tpyVar.j = surfaceTexture;
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        chj.D("TextureViewImpl", "SurfaceTexture size changed: " + i + "x" + i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        tw3 tw3Var = (tw3) this.b.k.getAndSet(null);
        if (tw3Var != null) {
            tw3Var.a(null);
        }
    }
}
