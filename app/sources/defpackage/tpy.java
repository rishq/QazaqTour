package defpackage;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tpy extends v4r {
    public TextureView e;
    public SurfaceTexture f;
    public ww3 g;
    public cux h;
    public boolean i;
    public SurfaceTexture j;
    public AtomicReference k;
    public v90 l;

    @Override // defpackage.v4r
    public final View a() {
        return this.e;
    }

    @Override // defpackage.v4r
    public final Bitmap b() {
        TextureView textureView = this.e;
        if (textureView == null || !textureView.isAvailable()) {
            return null;
        }
        return this.e.getBitmap();
    }

    @Override // defpackage.v4r
    public final void c() {
        if (!this.i || this.j == null) {
            return;
        }
        SurfaceTexture surfaceTexture = this.e.getSurfaceTexture();
        SurfaceTexture surfaceTexture2 = this.j;
        if (surfaceTexture != surfaceTexture2) {
            this.e.setSurfaceTexture(surfaceTexture2);
            this.j = null;
            this.i = false;
        }
    }

    @Override // defpackage.v4r
    public final void d() {
        this.i = true;
    }

    @Override // defpackage.v4r
    public final void e(cux cuxVar, v90 v90Var) {
        v90 v90Var2;
        Size size = cuxVar.b;
        this.a = size;
        size.getClass();
        FrameLayout frameLayout = this.b;
        TextureView textureView = new TextureView(frameLayout.getContext());
        this.e = textureView;
        textureView.setLayoutParams(new FrameLayout.LayoutParams(this.a.getWidth(), this.a.getHeight()));
        this.e.setSurfaceTextureListener(new spy(this));
        frameLayout.removeAllViews();
        frameLayout.addView(this.e);
        cux cuxVar2 = this.h;
        if (cuxVar2 != null && cuxVar2.c() && (v90Var2 = this.l) != null) {
            v90Var2.h();
            this.l = null;
        }
        this.h = cuxVar;
        this.l = v90Var;
        Executor mainExecutor = this.e.getContext().getMainExecutor();
        w0v w0vVar = new w0v(this, cuxVar, (byte) 10);
        k8t k8tVar = cuxVar.j.c;
        if (k8tVar != null) {
            k8tVar.k(w0vVar, mainExecutor);
        }
        h();
    }

    @Override // defpackage.v4r
    public final lpi g() {
        tw3 tw3Var = new tw3();
        tw3Var.c = new k8t();
        ww3 ww3Var = new ww3(tw3Var);
        tw3Var.b = ww3Var;
        tw3Var.a = cy3.class;
        try {
            this.k.set(tw3Var);
            tw3Var.a = "textureViewImpl_waitForNextFrame";
            return ww3Var;
        } catch (Exception e) {
            ww3Var.a(e);
            return ww3Var;
        }
    }

    public final void h() {
        SurfaceTexture surfaceTexture;
        Size size = this.a;
        if (size == null || (surfaceTexture = this.f) == null || this.h == null) {
            return;
        }
        surfaceTexture.setDefaultBufferSize(size.getWidth(), this.a.getHeight());
        Surface surface = new Surface(this.f);
        cux cuxVar = this.h;
        ww3 ww3VarG = dl5.G(new qoi(this, surface, (byte) 29));
        this.g = ww3VarG;
        ww3VarG.c.k(new fr8(this, surface, ww3VarG, cuxVar, (byte) 7), this.e.getContext().getMainExecutor());
        this.d = true;
        f();
    }
}
