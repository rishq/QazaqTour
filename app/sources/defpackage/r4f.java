package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r4f implements o4f {
    public static final AtomicBoolean C = new AtomicBoolean(true);
    public boolean A;
    public df1 B;
    public final n74 b;
    public final m74 c;
    public final RenderNode d;
    public long e;
    public Paint f;
    public Matrix g;
    public boolean h;
    public long i;
    public int j;
    public byte k;
    public float l;
    public boolean m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public long s;
    public long t;
    public float u;
    public float v;
    public float w;
    public float x;
    public boolean y;
    public boolean z;

    public r4f(a41 a41Var, n74 n74Var, m74 m74Var) {
        this.b = n74Var;
        this.c = m74Var;
        RenderNode renderNodeCreate = RenderNode.create("Compose", a41Var);
        this.d = renderNodeCreate;
        this.e = 0L;
        this.i = 0L;
        if (C.getAndSet(false)) {
            renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
            renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
            renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
            renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
            renderNodeCreate.setElevation(renderNodeCreate.getElevation());
            renderNodeCreate.setRotation(renderNodeCreate.getRotation());
            renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
            renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
            renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
            renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
            renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
            renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
            renderNodeCreate.setClipToBounds(false);
            renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
            renderNodeCreate.isValid();
            renderNodeCreate.setLeftTopRightBottom(0, 0, 0, 0);
            renderNodeCreate.offsetLeftAndRight(0);
            renderNodeCreate.offsetTopAndBottom(0);
            u1t.c(renderNodeCreate, u1t.a(renderNodeCreate));
            u1t.d(renderNodeCreate, u1t.b(renderNodeCreate));
            t1t.a(renderNodeCreate);
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
        }
        renderNodeCreate.setClipToBounds(false);
        Q(0);
        this.j = 0;
        this.k = (byte) 3;
        this.l = 1.0f;
        this.n = 1.0f;
        this.o = 1.0f;
        long j = vz4.b;
        this.s = j;
        this.t = j;
        this.x = 8.0f;
    }

    @Override // defpackage.o4f
    public final void A(float f) {
        this.r = f;
        this.d.setElevation(f);
    }

    @Override // defpackage.o4f
    public final void B(float f) {
        this.w = f;
        this.d.setRotation(f);
    }

    @Override // defpackage.o4f
    public final void C(Outline outline, long j) {
        this.i = j;
        this.d.setOutline(outline);
        this.h = outline != null;
        a();
    }

    @Override // defpackage.o4f
    public final void D(k74 k74Var) {
        Canvas canvas = e31.a;
        DisplayListCanvas displayListCanvas = ((d31) k74Var).a;
        displayListCanvas.getClass();
        displayListCanvas.drawRenderNode(this.d);
    }

    @Override // defpackage.o4f
    public final void E(float f) {
        this.o = f;
        this.d.setScaleY(f);
    }

    @Override // defpackage.o4f
    public final void F(long j) {
        if ((9223372034707292159L & j) == 9205357640488583168L) {
            this.m = true;
            this.d.setPivotX(((int) (this.e >> 32)) / 2.0f);
            this.d.setPivotY(((int) (4294967295L & this.e)) / 2.0f);
        } else {
            this.m = false;
            this.d.setPivotX(Float.intBitsToFloat((int) (j >> 32)));
            this.d.setPivotY(Float.intBitsToFloat((int) (j & 4294967295L)));
        }
    }

    @Override // defpackage.o4f
    public final void G(float f) {
        this.l = f;
        this.d.setAlpha(f);
    }

    @Override // defpackage.o4f
    public final void H(df1 df1Var) {
        this.B = df1Var;
    }

    @Override // defpackage.o4f
    public final float I() {
        return this.q;
    }

    @Override // defpackage.o4f
    public final void J(j39 j39Var, huh huhVar, m4f m4fVar, gp gpVar) {
        Canvas canvasStart = this.d.start(Math.max((int) (this.e >> 32), (int) (this.i >> 32)), Math.max((int) (this.e & 4294967295L), (int) (this.i & 4294967295L)));
        try {
            d31 d31Var = this.b.a;
            Canvas canvas = d31Var.a;
            d31Var.a = canvasStart;
            m74 m74Var = this.c;
            rt60 rt60Var = m74Var.c;
            long jK0 = bb20.K0(this.e);
            j39 j39VarM = rt60Var.m();
            huh huhVarN = rt60Var.n();
            k74 k74VarK = rt60Var.k();
            long jO = rt60Var.o();
            m4f m4fVar2 = (m4f) rt60Var.c;
            rt60Var.I(j39Var);
            rt60Var.J(huhVar);
            rt60Var.G(d31Var);
            rt60Var.K(jK0);
            rt60Var.c = m4fVar;
            d31Var.q();
            try {
                gpVar.invoke(m74Var);
                d31Var.i();
                rt60Var.I(j39VarM);
                rt60Var.J(huhVarN);
                rt60Var.G(k74VarK);
                rt60Var.K(jO);
                rt60Var.c = m4fVar2;
                d31Var.a = canvas;
                this.d.end(canvasStart);
            } catch (Throwable th) {
                d31Var.i();
                rt60 rt60Var2 = m74Var.c;
                rt60Var2.I(j39VarM);
                rt60Var2.J(huhVarN);
                rt60Var2.G(k74VarK);
                rt60Var2.K(jO);
                rt60Var2.c = m4fVar2;
                throw th;
            }
        } catch (Throwable th2) {
            this.d.end(canvasStart);
            throw th2;
        }
    }

    @Override // defpackage.o4f
    public final float K() {
        return this.p;
    }

    @Override // defpackage.o4f
    public final float L() {
        return this.u;
    }

    @Override // defpackage.o4f
    public final void M(int i) {
        this.j = i;
        R();
    }

    @Override // defpackage.o4f
    public final void N(float f) {
        this.p = f;
        this.d.setTranslationX(f);
    }

    @Override // defpackage.o4f
    public final float O() {
        return this.r;
    }

    @Override // defpackage.o4f
    public final float P() {
        return this.o;
    }

    public final void Q(int i) {
        RenderNode renderNode = this.d;
        if (i == 1) {
            renderNode.setLayerType(2);
            renderNode.setLayerPaint(this.f);
            renderNode.setHasOverlappingRendering(true);
        } else if (i == 2) {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.f);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.f);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    public final void R() {
        int i = this.j;
        if (i != 1 && this.k == 3) {
            Q(i);
        } else {
            Q(1);
        }
    }

    public final void a() {
        boolean z = this.y;
        boolean z2 = false;
        boolean z3 = z && !this.h;
        if (z && this.h) {
            z2 = true;
        }
        if (z3 != this.z) {
            this.z = z3;
            this.d.setClipToBounds(z3);
        }
        if (z2 != this.A) {
            this.A = z2;
            this.d.setClipToOutline(z2);
        }
    }

    @Override // defpackage.o4f
    public final float b() {
        return this.l;
    }

    @Override // defpackage.o4f
    public final df1 c() {
        return this.B;
    }

    @Override // defpackage.o4f
    public final void d(float f) {
        this.q = f;
        this.d.setTranslationY(f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.o4f
    public final void e(int i) {
        if (this.k == i) {
            return;
        }
        this.k = i;
        Paint paint = this.f;
        if (paint == null) {
            paint = new Paint();
            this.f = paint;
        }
        paint.setXfermode(new PorterDuffXfermode(c31.l(i)));
        R();
    }

    @Override // defpackage.o4f
    public final void f() {
        t1t.a(this.d);
    }

    @Override // defpackage.o4f
    public final int g() {
        return this.j;
    }

    @Override // defpackage.o4f
    public final wz4 h() {
        return null;
    }

    @Override // defpackage.o4f
    public final void i(int i, int i2, long j) {
        int i3 = (int) (j >> 32);
        int i4 = (int) (4294967295L & j);
        this.d.setLeftTopRightBottom(i, i2, i + i3, i2 + i4);
        if (uug.a(this.e, j)) {
            return;
        }
        if (this.m) {
            this.d.setPivotX(i3 / 2.0f);
            this.d.setPivotY(i4 / 2.0f);
        }
        this.e = j;
    }

    @Override // defpackage.o4f
    public final float j() {
        return this.v;
    }

    @Override // defpackage.o4f
    public final boolean k() {
        return this.d.isValid();
    }

    @Override // defpackage.o4f
    public final float l() {
        return this.w;
    }

    @Override // defpackage.o4f
    public final long m() {
        return this.s;
    }

    @Override // defpackage.o4f
    public final long n() {
        return this.t;
    }

    @Override // defpackage.o4f
    public final void o(long j) {
        this.s = j;
        u1t.c(this.d, uq50.g0(j));
    }

    @Override // defpackage.o4f
    public final void p() {
        R();
    }

    @Override // defpackage.o4f
    public final void q(float f) {
        this.n = f;
        this.d.setScaleX(f);
    }

    @Override // defpackage.o4f
    public final float r() {
        return this.x;
    }

    @Override // defpackage.o4f
    public final void s(boolean z) {
        this.y = z;
        a();
    }

    @Override // defpackage.o4f
    public final void t(long j) {
        this.t = j;
        u1t.d(this.d, uq50.g0(j));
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
        this.x = f;
        this.d.setCameraDistance(-f);
    }

    @Override // defpackage.o4f
    public final void w(float f) {
        this.u = f;
        this.d.setRotationX(f);
    }

    @Override // defpackage.o4f
    public final int x() {
        return this.k;
    }

    @Override // defpackage.o4f
    public final void y(float f) {
        this.v = f;
        this.d.setRotationY(f);
    }

    @Override // defpackage.o4f
    public final float z() {
        return this.n;
    }
}
