package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t4f implements o4f {
    public final n74 b;
    public final m74 c;
    public final RenderNode d;
    public long e;
    public Paint f;
    public Matrix g;
    public boolean h;
    public float i;
    public byte j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public long p;
    public long q;
    public float r;
    public float s;
    public float t;
    public float u;
    public boolean v;
    public boolean w;
    public boolean x;
    public df1 y;
    public int z;

    public t4f() {
        n74 n74Var = new n74();
        m74 m74Var = new m74();
        this.b = n74Var;
        this.c = m74Var;
        RenderNode renderNode = new RenderNode("graphicsLayer");
        this.d = renderNode;
        this.e = 0L;
        renderNode.setClipToBounds(false);
        Q(renderNode, 0);
        this.i = 1.0f;
        this.j = (byte) 3;
        this.k = 1.0f;
        this.l = 1.0f;
        long j = vz4.b;
        this.p = j;
        this.q = j;
        this.u = 8.0f;
        this.z = 0;
    }

    @Override // defpackage.o4f
    public final void A(float f) {
        this.o = f;
        this.d.setElevation(f);
    }

    @Override // defpackage.o4f
    public final void B(float f) {
        this.t = f;
        this.d.setRotationZ(f);
    }

    @Override // defpackage.o4f
    public final void C(Outline outline, long j) {
        this.d.setOutline(outline);
        this.h = outline != null;
        a();
    }

    @Override // defpackage.o4f
    public final void D(k74 k74Var) {
        Canvas canvas = e31.a;
        ((d31) k74Var).a.drawRenderNode(this.d);
    }

    @Override // defpackage.o4f
    public final void E(float f) {
        this.l = f;
        this.d.setScaleY(f);
    }

    @Override // defpackage.o4f
    public final void F(long j) {
        long j2 = 9223372034707292159L & j;
        RenderNode renderNode = this.d;
        if (j2 == 9205357640488583168L) {
            renderNode.resetPivot();
        } else {
            renderNode.setPivotX(Float.intBitsToFloat((int) (j >> 32)));
            this.d.setPivotY(Float.intBitsToFloat((int) (j & 4294967295L)));
        }
    }

    @Override // defpackage.o4f
    public final void G(float f) {
        this.i = f;
        this.d.setAlpha(f);
    }

    @Override // defpackage.o4f
    public final void H(df1 df1Var) {
        this.y = df1Var;
        if (Build.VERSION.SDK_INT >= 31) {
            t41.s(this.d, df1Var);
        }
    }

    @Override // defpackage.o4f
    public final float I() {
        return this.n;
    }

    @Override // defpackage.o4f
    public final void J(j39 j39Var, huh huhVar, m4f m4fVar, gp gpVar) {
        m74 m74Var = this.c;
        RecordingCanvas recordingCanvasBeginRecording = this.d.beginRecording();
        try {
            n74 n74Var = this.b;
            d31 d31Var = n74Var.a;
            Canvas canvas = d31Var.a;
            d31Var.a = recordingCanvasBeginRecording;
            rt60 rt60Var = m74Var.c;
            rt60Var.I(j39Var);
            rt60Var.J(huhVar);
            rt60Var.c = m4fVar;
            rt60Var.K(this.e);
            rt60Var.G(d31Var);
            gpVar.invoke(m74Var);
            n74Var.a.a = canvas;
        } finally {
            this.d.endRecording();
        }
    }

    @Override // defpackage.o4f
    public final float K() {
        return this.m;
    }

    @Override // defpackage.o4f
    public final float L() {
        return this.r;
    }

    @Override // defpackage.o4f
    public final void M(int i) {
        this.z = i;
        R();
    }

    @Override // defpackage.o4f
    public final void N(float f) {
        this.m = f;
        this.d.setTranslationX(f);
    }

    @Override // defpackage.o4f
    public final float O() {
        return this.o;
    }

    @Override // defpackage.o4f
    public final float P() {
        return this.l;
    }

    public final void Q(RenderNode renderNode, int i) {
        if (i == 1) {
            renderNode.setUseCompositingLayer(true, this.f);
            renderNode.setHasOverlappingRendering(true);
            return;
        }
        Paint paint = this.f;
        if (i == 2) {
            renderNode.setUseCompositingLayer(false, paint);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, paint);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    public final void R() {
        int i = this.z;
        if (i != 1 && this.j == 3 && this.y == null) {
            Q(this.d, i);
        } else {
            Q(this.d, 1);
        }
    }

    public final void a() {
        boolean z = this.v;
        boolean z2 = false;
        boolean z3 = z && !this.h;
        if (z && this.h) {
            z2 = true;
        }
        if (z3 != this.w) {
            this.w = z3;
            this.d.setClipToBounds(z3);
        }
        if (z2 != this.x) {
            this.x = z2;
            this.d.setClipToOutline(z2);
        }
    }

    @Override // defpackage.o4f
    public final float b() {
        return this.i;
    }

    @Override // defpackage.o4f
    public final df1 c() {
        return this.y;
    }

    @Override // defpackage.o4f
    public final void d(float f) {
        this.n = f;
        this.d.setTranslationY(f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.o4f
    public final void e(int i) {
        this.j = i;
        Paint paint = this.f;
        if (paint == null) {
            paint = new Paint();
            this.f = paint;
        }
        paint.setBlendMode(c31.k(i));
        R();
    }

    @Override // defpackage.o4f
    public final void f() {
        this.d.discardDisplayList();
    }

    @Override // defpackage.o4f
    public final int g() {
        return this.z;
    }

    @Override // defpackage.o4f
    public final wz4 h() {
        return null;
    }

    @Override // defpackage.o4f
    public final void i(int i, int i2, long j) {
        this.d.setPosition(i, i2, ((int) (j >> 32)) + i, ((int) (4294967295L & j)) + i2);
        this.e = bb20.K0(j);
    }

    @Override // defpackage.o4f
    public final float j() {
        return this.s;
    }

    @Override // defpackage.o4f
    public final boolean k() {
        return this.d.hasDisplayList();
    }

    @Override // defpackage.o4f
    public final float l() {
        return this.t;
    }

    @Override // defpackage.o4f
    public final long m() {
        return this.p;
    }

    @Override // defpackage.o4f
    public final long n() {
        return this.q;
    }

    @Override // defpackage.o4f
    public final void o(long j) {
        this.p = j;
        this.d.setAmbientShadowColor(uq50.g0(j));
    }

    @Override // defpackage.o4f
    public final void p() {
        Paint paint = this.f;
        if (paint == null) {
            paint = new Paint();
            this.f = paint;
        }
        paint.setColorFilter(null);
        R();
    }

    @Override // defpackage.o4f
    public final void q(float f) {
        this.k = f;
        this.d.setScaleX(f);
    }

    @Override // defpackage.o4f
    public final float r() {
        return this.u;
    }

    @Override // defpackage.o4f
    public final void s(boolean z) {
        this.v = z;
        a();
    }

    @Override // defpackage.o4f
    public final void t(long j) {
        this.q = j;
        this.d.setSpotShadowColor(uq50.g0(j));
    }

    @Override // defpackage.o4f
    public final Matrix u() {
        Matrix matrix = this.g;
        if (matrix == null) {
            matrix = new Matrix();
            this.g = matrix;
        }
        this.d.getMatrix(matrix);
        return matrix;
    }

    @Override // defpackage.o4f
    public final void v(float f) {
        this.u = f;
        this.d.setCameraDistance(f);
    }

    @Override // defpackage.o4f
    public final void w(float f) {
        this.r = f;
        this.d.setRotationX(f);
    }

    @Override // defpackage.o4f
    public final int x() {
        return this.j;
    }

    @Override // defpackage.o4f
    public final void y(float f) {
        this.s = f;
        this.d.setRotationY(f);
    }

    @Override // defpackage.o4f
    public final float z() {
        return this.k;
    }
}
