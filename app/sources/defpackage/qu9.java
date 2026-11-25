package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qu9 extends gbl {
    public int n = -1;
    public int o = -1;
    public final tb60 p;
    public final tb60 q;

    public qu9(tb60 tb60Var, tb60 tb60Var2) {
        this.p = tb60Var;
        this.q = tb60Var2;
    }

    @Override // defpackage.gbl
    public final et2 j(cx9 cx9Var) {
        Map map = Collections.EMPTY_MAP;
        et2 et2VarJ = super.j(cx9Var);
        this.n = j6e.h();
        this.o = j6e.h();
        return et2VarJ;
    }

    public final void s(long j, Surface surface, ttx ttxVar, SurfaceTexture surfaceTexture, SurfaceTexture surfaceTexture2) {
        j6e.d((AtomicBoolean) this.c, true);
        j6e.c((Thread) this.e);
        HashMap map = (HashMap) this.d;
        oo3.D("The surface is not registered.", map.containsKey(surface));
        gu2 gu2VarB = (gu2) map.get(surface);
        Objects.requireNonNull(gu2VarB);
        if (gu2VarB == j6e.j) {
            gu2VarB = b(surface);
            if (gu2VarB == null) {
                return;
            } else {
                map.put(surface, gu2VarB);
            }
        }
        gu2 gu2Var = gu2VarB;
        EGLSurface eGLSurface = gu2Var.a;
        if (surface != ((Surface) this.j)) {
            k(eGLSurface);
            this.j = surface;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        t(gu2Var, ttxVar, surfaceTexture, this.p, this.n, true);
        t(gu2Var, ttxVar, surfaceTexture2, this.q, this.o, false);
        EGLExt.eglPresentationTimeANDROID((EGLDisplay) this.f, eGLSurface, j);
        if (EGL14.eglSwapBuffers((EGLDisplay) this.f, eGLSurface)) {
            return;
        }
        chj.c0("DualOpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        n(surface, false);
    }

    public final void t(gu2 gu2Var, ttx ttxVar, SurfaceTexture surfaceTexture, tb60 tb60Var, int i, boolean z) {
        p(i);
        int i2 = gu2Var.b;
        int i3 = gu2Var.c;
        GLES20.glViewport(0, 0, i2, i3);
        GLES20.glScissor(0, 0, i2, i3);
        float[] fArr = new float[16];
        surfaceTexture.getTransformMatrix(fArr);
        float[] fArr2 = new float[16];
        Matrix.multiplyMM(fArr2, 0, fArr, 0, z ? ttxVar.f : ttxVar.g, 0);
        h6e h6eVar = (h6e) this.l;
        h6eVar.getClass();
        if (h6eVar instanceof i6e) {
            GLES20.glUniformMatrix4fv(((i6e) h6eVar).f, 1, false, fArr2, 0);
            j6e.b("glUniformMatrix4fv");
        }
        e2p e2pVar = (e2p) tb60Var.d;
        Size size = new Size((int) (((Float) e2pVar.a).floatValue() * i2), (int) (((Float) e2pVar.b).floatValue() * i3));
        Size size2 = new Size(i2, i3);
        float[] fArr3 = new float[16];
        Matrix.setIdentityM(fArr3, 0);
        float[] fArr4 = new float[16];
        Matrix.setIdentityM(fArr4, 0);
        float[] fArr5 = new float[16];
        Matrix.setIdentityM(fArr5, 0);
        Matrix.scaleM(fArr3, 0, size.getWidth() / size2.getWidth(), size.getHeight() / size2.getHeight(), 1.0f);
        e2p e2pVar2 = (e2p) tb60Var.c;
        if (((Float) e2pVar.a).floatValue() != 0.0f || ((Float) e2pVar.b).floatValue() != 0.0f) {
            Matrix.translateM(fArr4, 0, ((Float) e2pVar2.a).floatValue() / ((Float) e2pVar.a).floatValue(), ((Float) e2pVar2.b).floatValue() / ((Float) e2pVar.b).floatValue(), 0.0f);
        }
        Matrix.multiplyMM(fArr5, 0, fArr3, 0, fArr4, 0);
        GLES20.glUniformMatrix4fv(h6eVar.b, 1, false, fArr5, 0);
        j6e.b("glUniformMatrix4fv");
        GLES20.glUniform1f(h6eVar.c, 1.0f);
        j6e.b("glUniform1f");
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        GLES20.glDrawArrays(5, 0, 4);
        j6e.b("glDrawArrays");
        GLES20.glDisable(3042);
    }
}
