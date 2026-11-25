package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import androidx.media3.common.util.GlUtil$GlException;
import java.nio.Buffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zww implements GLSurfaceView.Renderer, obo {
    public final avu b;
    public final float[] e;
    public final float[] f;
    public final float[] g;
    public float h;
    public float i;
    public final /* synthetic */ axw l;
    public final float[] c = new float[16];
    public final float[] d = new float[16];
    public final float[] j = new float[16];
    public final float[] k = new float[16];

    public zww(axw axwVar, avu avuVar) {
        this.l = axwVar;
        float[] fArr = new float[16];
        this.e = fArr;
        float[] fArr2 = new float[16];
        this.f = fArr2;
        float[] fArr3 = new float[16];
        this.g = fArr3;
        this.b = avuVar;
        Matrix.setIdentityM(fArr, 0);
        Matrix.setIdentityM(fArr2, 0);
        Matrix.setIdentityM(fArr3, 0);
        this.i = 3.1415927f;
    }

    @Override // defpackage.obo
    public final synchronized void b(float f, float[] fArr) {
        float[] fArr2 = this.e;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        float f2 = -f;
        this.i = f2;
        Matrix.setRotateM(this.f, 0, -this.h, (float) Math.cos(f2), (float) Math.sin(this.i), 0.0f);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl10) {
        float[] fArr;
        Object objD;
        synchronized (this) {
            Matrix.multiplyMM(this.k, 0, this.e, 0, this.g, 0);
            Matrix.multiplyMM(this.j, 0, this.f, 0, this.k, 0);
        }
        Matrix.multiplyMM(this.d, 0, this.c, 0, this.j, 0);
        avu avuVar = this.b;
        float[] fArr2 = this.d;
        GLES20.glClear(16384);
        try {
            j62.C();
        } catch (GlUtil$GlException e) {
            sm30.u("SceneRenderer", "Failed to draw a frame", e);
        }
        if (avuVar.b.compareAndSet(true, false)) {
            SurfaceTexture surfaceTexture = avuVar.k;
            surfaceTexture.getClass();
            surfaceTexture.updateTexImage();
            try {
                j62.C();
            } catch (GlUtil$GlException e2) {
                sm30.u("SceneRenderer", "Failed to draw a frame", e2);
            }
            if (avuVar.c.compareAndSet(true, false)) {
                Matrix.setIdentityM(avuVar.h, 0);
            }
            long timestamp = avuVar.k.getTimestamp();
            quy quyVar = avuVar.f;
            synchronized (quyVar) {
                objD = quyVar.d(timestamp, false);
            }
            Long l = (Long) objD;
            if (l != null) {
                rc2 rc2Var = avuVar.e;
                float[] fArr3 = avuVar.h;
                float[] fArr4 = (float[]) ((quy) rc2Var.e).f(l.longValue());
                if (fArr4 != null) {
                    float[] fArr5 = (float[]) rc2Var.d;
                    float f = fArr4[0];
                    float f2 = -fArr4[1];
                    float f3 = -fArr4[2];
                    float length = Matrix.length(f, f2, f3);
                    if (length != 0.0f) {
                        Matrix.setRotateM(fArr5, 0, (float) Math.toDegrees(length), f / length, f2 / length, f3 / length);
                    } else {
                        Matrix.setIdentityM(fArr5, 0);
                    }
                    if (!rc2Var.b) {
                        rc2.f((float[]) rc2Var.c, (float[]) rc2Var.d);
                        rc2Var.b = true;
                    }
                    Matrix.multiplyMM(fArr3, 0, (float[]) rc2Var.c, 0, (float[]) rc2Var.d, 0);
                }
            }
            zir zirVar = (zir) avuVar.g.f(timestamp);
            if (zirVar != null) {
                djr djrVar = avuVar.d;
                if (djr.b(zirVar)) {
                    djrVar.a = zirVar.c;
                    djrVar.b = new cjr(zirVar.a.a[0]);
                    if (!zirVar.d) {
                        bq8 bq8Var = zirVar.b.a[0];
                        j62.H((float[]) bq8Var.c);
                        j62.H((float[]) bq8Var.d);
                    }
                }
            }
        }
        Matrix.multiplyMM(avuVar.i, 0, fArr2, 0, avuVar.h, 0);
        djr djrVar2 = avuVar.d;
        int i = avuVar.j;
        float[] fArr6 = avuVar.i;
        cjr cjrVar = djrVar2.b;
        if (cjrVar == null) {
            return;
        }
        int i2 = djrVar2.a;
        if (i2 == 1) {
            fArr = djr.j;
        } else {
            fArr = i2 == 2 ? djr.k : djr.i;
        }
        GLES20.glUniformMatrix3fv(djrVar2.e, 1, false, fArr, 0);
        GLES20.glUniformMatrix4fv(djrVar2.d, 1, false, fArr6, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i);
        GLES20.glUniform1i(djrVar2.h, 0);
        try {
            j62.C();
        } catch (GlUtil$GlException e3) {
            sm30.u("ProjectionRenderer", "Failed to bind uniforms", e3);
        }
        GLES20.glVertexAttribPointer(djrVar2.f, 3, 5126, false, 12, (Buffer) cjrVar.b);
        try {
            j62.C();
        } catch (GlUtil$GlException e4) {
            sm30.u("ProjectionRenderer", "Failed to load position data", e4);
        }
        GLES20.glVertexAttribPointer(djrVar2.g, 2, 5126, false, 8, (Buffer) cjrVar.c);
        try {
            j62.C();
        } catch (GlUtil$GlException e5) {
            sm30.u("ProjectionRenderer", "Failed to load texture data", e5);
        }
        GLES20.glDrawArrays(cjrVar.d, 0, cjrVar.a);
        try {
            j62.C();
        } catch (GlUtil$GlException e6) {
            sm30.u("ProjectionRenderer", "Failed to render", e6);
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i, int i2) {
        GLES20.glViewport(0, 0, i, i2);
        float f = i / i2;
        Matrix.perspectiveM(this.c, 0, f > 1.0f ? (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f))) * 2.0d) : 90.0f, f, 0.1f, 100.0f);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        axw axwVar = this.l;
        SurfaceTexture surfaceTextureA = this.b.a();
        int i = axw.m;
        axwVar.f.post(new w0v(axwVar, surfaceTextureA, (byte) 2));
    }
}
