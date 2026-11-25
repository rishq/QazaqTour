package defpackage;

import android.graphics.RectF;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ttx implements Closeable {
    public final Surface c;
    public final int d;
    public final Size e;
    public final float[] f;
    public final float[] g;
    public s96 h;
    public Executor i;
    public final ww3 l;
    public final tw3 m;
    public final Object b = new Object();
    public boolean j = false;
    public boolean k = false;

    public ttx(Surface surface, int i, Size size, hv2 hv2Var, hv2 hv2Var2) {
        float[] fArr = new float[16];
        this.f = fArr;
        float[] fArr2 = new float[16];
        this.g = fArr2;
        this.c = surface;
        this.d = i;
        this.e = size;
        a(fArr, new float[16], hv2Var);
        a(fArr2, new float[16], hv2Var2);
        tw3 tw3Var = new tw3();
        tw3Var.c = new k8t();
        ww3 ww3Var = new ww3(tw3Var);
        tw3Var.b = ww3Var;
        try {
            this.m = tw3Var;
            tw3Var.a = "SurfaceOutputImpl close future complete";
        } catch (Exception e) {
            ww3Var.a(e);
        }
        this.l = ww3Var;
    }

    public static void a(float[] fArr, float[] fArr2, hv2 hv2Var) {
        Matrix.setIdentityM(fArr, 0);
        if (hv2Var == null) {
            return;
        }
        Size size = hv2Var.a;
        boolean z = hv2Var.e;
        int i = hv2Var.d;
        d3j.R(fArr);
        d3j.Q(i, fArr);
        if (z) {
            Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
            Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        }
        Size sizeG = io00.g(size, i);
        android.graphics.Matrix matrixA = io00.a(io00.h(size), io00.h(sizeG), i, z);
        RectF rectF = new RectF(hv2Var.b);
        matrixA.mapRect(rectF);
        float width = rectF.left / sizeG.getWidth();
        float height = ((sizeG.getHeight() - rectF.height()) - rectF.top) / sizeG.getHeight();
        float fWidth = rectF.width() / sizeG.getWidth();
        float fHeight = rectF.height() / sizeG.getHeight();
        Matrix.translateM(fArr, 0, width, height, 0.0f);
        Matrix.scaleM(fArr, 0, fWidth, fHeight, 1.0f);
        k34 k34Var = hv2Var.c;
        Matrix.setIdentityM(fArr2, 0);
        d3j.R(fArr2);
        if (k34Var != null) {
            oo3.D("Camera has no transform.", k34Var.n());
            d3j.Q(k34Var.a().b(), fArr2);
            if (k34Var.h()) {
                Matrix.translateM(fArr2, 0, 1.0f, 0.0f, 0.0f);
                Matrix.scaleM(fArr2, 0, -1.0f, 1.0f, 1.0f);
            }
        }
        Matrix.invertM(fArr2, 0, fArr2, 0);
        Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr, 0);
    }

    public final Surface b(dif difVar, s96 s96Var) {
        boolean z;
        synchronized (this.b) {
            this.i = difVar;
            this.h = s96Var;
            z = this.j;
        }
        if (z) {
            c();
        }
        return this.c;
    }

    public final void c() {
        Executor executor;
        s96 s96Var;
        AtomicReference atomicReference = new AtomicReference();
        synchronized (this.b) {
            try {
                if (this.i == null || (s96Var = this.h) == null) {
                    this.j = true;
                } else if (!this.k) {
                    atomicReference.set(s96Var);
                    executor = this.i;
                    this.j = false;
                }
                executor = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (executor != null) {
            try {
                executor.execute(new w0v(this, atomicReference, (byte) 4));
            } catch (RejectedExecutionException e) {
                chj.E("SurfaceOutputImpl", "Processor executor closed. Close request not posted.", e);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.b) {
            try {
                if (!this.k) {
                    this.k = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.m.a(null);
    }
}
