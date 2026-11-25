package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import android.widget.EdgeEffect;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class scx extends du8 implements xr9 {
    public final t51 r;
    public final ay9 s;
    public RenderNode t;

    public scx(uwx uwxVar, t51 t51Var, ay9 ay9Var) {
        this.r = t51Var;
        this.s = ay9Var;
        c1(uwxVar);
    }

    public static boolean f1(float f, EdgeEffect edgeEffect, Canvas canvas) {
        if (f == 0.0f) {
            return edgeEffect.draw(canvas);
        }
        int iSave = canvas.save();
        canvas.rotate(f);
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x01ea A[PHI: r19
  0x01ea: PHI (r19v2 boolean) = (r19v1 boolean), (r19v11 boolean) binds: [B:92:0x01a1, B:100:0x01bb] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.xr9
    public final void f(dvh dvhVar) {
        float f;
        boolean zF1;
        char c;
        m74 m74Var = dvhVar.b;
        long jE = m74Var.e();
        t51 t51Var = this.r;
        t51Var.i(jE);
        Canvas canvasB = e31.b(m74Var.c.k());
        ((nqw) t51Var.d).getValue();
        if (bhw.f(m74Var.e())) {
            dvhVar.a();
            return;
        }
        boolean zIsHardwareAccelerated = canvasB.isHardwareAccelerated();
        ay9 ay9Var = this.s;
        if (!zIsHardwareAccelerated) {
            EdgeEffect edgeEffect = ay9Var.d;
            if (edgeEffect != null) {
                edgeEffect.finish();
            }
            EdgeEffect edgeEffect2 = ay9Var.e;
            if (edgeEffect2 != null) {
                edgeEffect2.finish();
            }
            EdgeEffect edgeEffect3 = ay9Var.f;
            if (edgeEffect3 != null) {
                edgeEffect3.finish();
            }
            EdgeEffect edgeEffect4 = ay9Var.g;
            if (edgeEffect4 != null) {
                edgeEffect4.finish();
            }
            EdgeEffect edgeEffect5 = ay9Var.h;
            if (edgeEffect5 != null) {
                edgeEffect5.finish();
            }
            EdgeEffect edgeEffect6 = ay9Var.i;
            if (edgeEffect6 != null) {
                edgeEffect6.finish();
            }
            EdgeEffect edgeEffect7 = ay9Var.j;
            if (edgeEffect7 != null) {
                edgeEffect7.finish();
            }
            EdgeEffect edgeEffect8 = ay9Var.k;
            if (edgeEffect8 != null) {
                edgeEffect8.finish();
            }
            dvhVar.a();
            return;
        }
        float fX0 = dvhVar.x0(30.0f);
        boolean z = ay9.j(ay9Var.d) || ay9.q(ay9Var.h) || ay9.j(ay9Var.e) || ay9.q(ay9Var.i);
        boolean z2 = ay9.j(ay9Var.f) || ay9.q(ay9Var.j) || ay9.j(ay9Var.g) || ay9.q(ay9Var.k);
        if (z && z2) {
            g1().setPosition(0, 0, canvasB.getWidth(), canvasB.getHeight());
        } else if (z) {
            g1().setPosition(0, 0, (gmk.b(fX0) * 2) + canvasB.getWidth(), canvasB.getHeight());
        } else {
            if (!z2) {
                dvhVar.a();
                return;
            }
            g1().setPosition(0, 0, canvasB.getWidth(), (gmk.b(fX0) * 2) + canvasB.getHeight());
        }
        RecordingCanvas recordingCanvasBeginRecording = g1().beginRecording();
        if (ay9.q(ay9Var.j)) {
            EdgeEffect edgeEffectE = ay9Var.j;
            if (edgeEffectE == null) {
                edgeEffectE = ay9Var.e(lbo.Horizontal);
                ay9Var.j = edgeEffectE;
            }
            f1(90.0f, edgeEffectE, recordingCanvasBeginRecording);
            edgeEffectE.finish();
        }
        if (ay9.j(ay9Var.f)) {
            EdgeEffect edgeEffectG = ay9Var.g();
            zF1 = f1(270.0f, edgeEffectG, recordingCanvasBeginRecording);
            f = 1.0f;
            if (ay9.q(ay9Var.f)) {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (t51Var.c() & 4294967295L));
                EdgeEffect edgeEffectE2 = ay9Var.j;
                if (edgeEffectE2 == null) {
                    edgeEffectE2 = ay9Var.e(lbo.Horizontal);
                    ay9Var.j = edgeEffectE2;
                }
                int i = Build.VERSION.SDK_INT;
                float fB = i >= 31 ? ai1.b(edgeEffectG) : 0.0f;
                float f2 = 1.0f - fIntBitsToFloat;
                if (i >= 31) {
                    ai1.c(edgeEffectE2, fB, f2);
                } else {
                    edgeEffectE2.onPull(fB, f2);
                }
            }
        } else {
            f = 1.0f;
            zF1 = false;
        }
        if (ay9.q(ay9Var.h)) {
            EdgeEffect edgeEffectE3 = ay9Var.h;
            if (edgeEffectE3 == null) {
                edgeEffectE3 = ay9Var.e(lbo.Vertical);
                ay9Var.h = edgeEffectE3;
            }
            f1(180.0f, edgeEffectE3, recordingCanvasBeginRecording);
            edgeEffectE3.finish();
        }
        if (ay9.j(ay9Var.d)) {
            EdgeEffect edgeEffectI = ay9Var.i();
            zF1 = f1(0.0f, edgeEffectI, recordingCanvasBeginRecording) || zF1;
            if (ay9.q(ay9Var.d)) {
                c = ' ';
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (t51Var.c() >> 32));
                EdgeEffect edgeEffectE4 = ay9Var.h;
                if (edgeEffectE4 == null) {
                    edgeEffectE4 = ay9Var.e(lbo.Vertical);
                    ay9Var.h = edgeEffectE4;
                }
                int i2 = Build.VERSION.SDK_INT;
                float fB2 = i2 >= 31 ? ai1.b(edgeEffectI) : 0.0f;
                if (i2 >= 31) {
                    ai1.c(edgeEffectE4, fB2, fIntBitsToFloat2);
                } else {
                    edgeEffectE4.onPull(fB2, fIntBitsToFloat2);
                }
            } else {
                c = ' ';
            }
        } else {
            c = ' ';
        }
        if (ay9.q(ay9Var.k)) {
            EdgeEffect edgeEffectE5 = ay9Var.k;
            if (edgeEffectE5 == null) {
                edgeEffectE5 = ay9Var.e(lbo.Horizontal);
                ay9Var.k = edgeEffectE5;
            }
            f1(270.0f, edgeEffectE5, recordingCanvasBeginRecording);
            edgeEffectE5.finish();
        }
        if (ay9.j(ay9Var.g)) {
            EdgeEffect edgeEffectH = ay9Var.h();
            zF1 = f1(90.0f, edgeEffectH, recordingCanvasBeginRecording) || zF1;
            if (ay9.q(ay9Var.g)) {
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (t51Var.c() & 4294967295L));
                EdgeEffect edgeEffectE6 = ay9Var.k;
                if (edgeEffectE6 == null) {
                    edgeEffectE6 = ay9Var.e(lbo.Horizontal);
                    ay9Var.k = edgeEffectE6;
                }
                int i3 = Build.VERSION.SDK_INT;
                float fB3 = i3 >= 31 ? ai1.b(edgeEffectH) : 0.0f;
                if (i3 >= 31) {
                    ai1.c(edgeEffectE6, fB3, fIntBitsToFloat3);
                } else {
                    edgeEffectE6.onPull(fB3, fIntBitsToFloat3);
                }
            }
        }
        if (ay9.q(ay9Var.i)) {
            EdgeEffect edgeEffectE7 = ay9Var.i;
            if (edgeEffectE7 == null) {
                edgeEffectE7 = ay9Var.e(lbo.Vertical);
                ay9Var.i = edgeEffectE7;
            }
            f1(0.0f, edgeEffectE7, recordingCanvasBeginRecording);
            edgeEffectE7.finish();
        }
        if (ay9.j(ay9Var.e)) {
            EdgeEffect edgeEffectF = ay9Var.f();
            boolean z3 = f1(180.0f, edgeEffectF, recordingCanvasBeginRecording) || zF1;
            if (ay9.q(ay9Var.e)) {
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (t51Var.c() >> c));
                EdgeEffect edgeEffectE8 = ay9Var.i;
                if (edgeEffectE8 == null) {
                    edgeEffectE8 = ay9Var.e(lbo.Vertical);
                    ay9Var.i = edgeEffectE8;
                }
                int i4 = Build.VERSION.SDK_INT;
                float fB4 = i4 >= 31 ? ai1.b(edgeEffectF) : 0.0f;
                float f3 = f - fIntBitsToFloat4;
                if (i4 >= 31) {
                    ai1.c(edgeEffectE8, fB4, f3);
                } else {
                    edgeEffectE8.onPull(fB4, f3);
                }
            }
            zF1 = z3;
        }
        if (zF1) {
            t51Var.d();
        }
        float f4 = z2 ? 0.0f : fX0;
        if (z) {
            fX0 = 0.0f;
        }
        huh layoutDirection = dvhVar.getLayoutDirection();
        d31 d31Var = new d31();
        d31Var.a = recordingCanvasBeginRecording;
        long jE2 = m74Var.e();
        j39 j39VarM = m74Var.c.m();
        huh huhVarN = m74Var.c.n();
        k74 k74VarK = m74Var.c.k();
        long jO = m74Var.c.o();
        rt60 rt60Var = m74Var.c;
        m4f m4fVar = (m4f) rt60Var.c;
        rt60Var.I(dvhVar);
        rt60Var.J(layoutDirection);
        rt60Var.G(d31Var);
        rt60Var.K(jE2);
        rt60Var.c = null;
        d31Var.q();
        try {
            ((s0f) m74Var.c.b).C(f4, fX0);
            try {
                dvhVar.a();
                float f5 = -f4;
                float f6 = -fX0;
                ((s0f) m74Var.c.b).C(f5, f6);
                d31Var.i();
                rt60 rt60Var2 = m74Var.c;
                rt60Var2.I(j39VarM);
                rt60Var2.J(huhVarN);
                rt60Var2.G(k74VarK);
                rt60Var2.K(jO);
                rt60Var2.c = m4fVar;
                g1().endRecording();
                int iSave = canvasB.save();
                canvasB.translate(f5, f6);
                canvasB.drawRenderNode(g1());
                canvasB.restoreToCount(iSave);
            } catch (Throwable th) {
                ((s0f) m74Var.c.b).C(-f4, -fX0);
                throw th;
            }
        } catch (Throwable th2) {
            d31Var.i();
            rt60 rt60Var3 = m74Var.c;
            rt60Var3.I(j39VarM);
            rt60Var3.J(huhVarN);
            rt60Var3.G(k74VarK);
            rt60Var3.K(jO);
            rt60Var3.c = m4fVar;
            throw th2;
        }
    }

    public final RenderNode g1() {
        RenderNode renderNode = this.t;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode renderNodeA = lpk.a();
        this.t = renderNodeA;
        return renderNodeA;
    }
}
