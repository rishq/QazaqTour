package defpackage;

import android.util.Size;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qvx implements SurfaceHolder.Callback {
    public Size b;
    public cux c;
    public cux d;
    public v90 e;
    public Size f;
    public boolean g = false;
    public boolean h = false;
    public final /* synthetic */ rvx i;

    public qvx(rvx rvxVar) {
        this.i = rvxVar;
    }

    public final void a() {
        v90 v90Var;
        if (this.c != null) {
            chj.D("SurfaceViewImpl", "Request canceled: " + this.c);
            if (!this.c.c() || (v90Var = this.e) == null) {
                return;
            }
            v90Var.h();
        }
    }

    public final boolean b() {
        rvx rvxVar = this.i;
        Surface surface = rvxVar.e.getHolder().getSurface();
        if (this.g || this.c == null || !Objects.equals(this.b, this.f)) {
            return false;
        }
        chj.D("SurfaceViewImpl", "Surface set on Preview.");
        v90 v90Var = this.e;
        cux cuxVar = this.c;
        Objects.requireNonNull(cuxVar);
        cuxVar.a(surface, rvxVar.e.getContext().getMainExecutor(), new wtx(v90Var, (byte) 1));
        this.g = true;
        rvxVar.d = true;
        rvxVar.f();
        return true;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        chj.D("SurfaceViewImpl", "Surface changed. Size: " + i2 + "x" + i3);
        this.f = new Size(i2, i3);
        b();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        cux cuxVar;
        chj.D("SurfaceViewImpl", "Surface created.");
        if (!this.h || (cuxVar = this.d) == null) {
            return;
        }
        cuxVar.c();
        cuxVar.i.a(null);
        this.d = null;
        this.h = false;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        chj.D("SurfaceViewImpl", "Surface destroyed.");
        if (!this.g) {
            a();
        } else if (this.c != null) {
            chj.D("SurfaceViewImpl", "Surface closed " + this.c);
            this.c.k.a();
        }
        this.h = true;
        cux cuxVar = this.c;
        if (cuxVar != null) {
            this.d = cuxVar;
        }
        this.g = false;
        this.c = null;
        this.e = null;
        this.f = null;
        this.b = null;
    }
}
