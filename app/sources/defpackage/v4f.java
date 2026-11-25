package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v4f implements o4f {
    public static final u4f B = new u4f();
    public df1 A;
    public final ur9 b;
    public final n74 c;
    public final yk20 d;
    public final Resources e;
    public final Rect f;
    public Paint g;
    public int h;
    public int i;
    public long j;
    public boolean k;
    public boolean l;
    public boolean m;
    public byte n;
    public int o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public long v;
    public long w;
    public float x;
    public float y;
    public float z;

    public v4f(ur9 ur9Var) {
        n74 n74Var = new n74();
        m74 m74Var = new m74();
        this.b = ur9Var;
        this.c = n74Var;
        yk20 yk20Var = new yk20(ur9Var, n74Var, m74Var);
        this.d = yk20Var;
        this.e = ur9Var.getResources();
        this.f = new Rect();
        ur9Var.addView(yk20Var);
        yk20Var.setClipBounds(null);
        this.j = 0L;
        View.generateViewId();
        this.n = (byte) 3;
        this.o = 0;
        this.p = 1.0f;
        this.q = 1.0f;
        this.r = 1.0f;
        long j = vz4.b;
        this.v = j;
        this.w = j;
    }

    @Override // defpackage.o4f
    public final void A(float f) {
        this.u = f;
        this.d.setElevation(f);
    }

    @Override // defpackage.o4f
    public final void B(float f) {
        this.z = f;
        this.d.setRotation(f);
    }

    @Override // defpackage.o4f
    public final void C(Outline outline, long j) {
        yk20 yk20Var = this.d;
        yk20Var.f = outline;
        yk20Var.invalidateOutline();
        if ((this.m || yk20Var.getClipToOutline()) && outline != null) {
            yk20Var.setClipToOutline(true);
            if (this.m) {
                this.m = false;
                this.k = true;
            }
        }
        this.l = outline != null;
    }

    @Override // defpackage.o4f
    public final void D(k74 k74Var) {
        Rect rect;
        boolean z = this.k;
        yk20 yk20Var = this.d;
        if (z) {
            if ((this.m || yk20Var.getClipToOutline()) && !this.l) {
                rect = this.f;
                rect.left = 0;
                rect.top = 0;
                rect.right = yk20Var.getWidth();
                rect.bottom = yk20Var.getHeight();
            } else {
                rect = null;
            }
            yk20Var.setClipBounds(rect);
        }
        Canvas canvas = e31.a;
        if (((d31) k74Var).a.isHardwareAccelerated()) {
            this.b.a(k74Var, yk20Var, yk20Var.getDrawingTime());
        }
    }

    @Override // defpackage.o4f
    public final void E(float f) {
        this.r = f;
        this.d.setScaleY(f);
    }

    @Override // defpackage.o4f
    public final void F(long j) {
        long j2 = 9223372034707292159L & j;
        yk20 yk20Var = this.d;
        if (j2 == 9205357640488583168L) {
            yk20Var.resetPivot();
        } else {
            yk20Var.setPivotX(Float.intBitsToFloat((int) (j >> 32)));
            yk20Var.setPivotY(Float.intBitsToFloat((int) (j & 4294967295L)));
        }
    }

    @Override // defpackage.o4f
    public final void G(float f) {
        this.p = f;
        this.d.setAlpha(f);
    }

    @Override // defpackage.o4f
    public final void H(df1 df1Var) {
        this.A = df1Var;
        if (Build.VERSION.SDK_INT >= 31) {
            t41.t(this.d, df1Var);
        }
    }

    @Override // defpackage.o4f
    public final float I() {
        return this.t;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.o4f
    public final void J(j39 j39Var, huh huhVar, m4f m4fVar, gp gpVar) {
        yk20 yk20Var = this.d;
        ViewParent parent = yk20Var.getParent();
        ur9 ur9Var = this.b;
        if (parent == null) {
            ur9Var.addView(yk20Var);
        }
        yk20Var.h = j39Var;
        yk20Var.i = huhVar;
        yk20Var.j = gpVar;
        yk20Var.k = m4fVar;
        if (yk20Var.isAttachedToWindow()) {
            yk20Var.setVisibility(4);
            yk20Var.setVisibility(0);
            try {
                d31 d31Var = this.c.a;
                u4f u4fVar = B;
                Canvas canvas = d31Var.a;
                d31Var.a = u4fVar;
                ur9Var.a(d31Var, yk20Var, yk20Var.getDrawingTime());
                d31Var.a = canvas;
            } catch (ClassCastException unused) {
            }
        }
    }

    @Override // defpackage.o4f
    public final float K() {
        return this.s;
    }

    @Override // defpackage.o4f
    public final float L() {
        return this.x;
    }

    @Override // defpackage.o4f
    public final void M(int i) {
        this.o = i;
        Q();
    }

    @Override // defpackage.o4f
    public final void N(float f) {
        this.s = f;
        this.d.setTranslationX(f);
    }

    @Override // defpackage.o4f
    public final float O() {
        return this.u;
    }

    @Override // defpackage.o4f
    public final float P() {
        return this.r;
    }

    public final void Q() {
        int i = this.o;
        if (i != 1 && this.n == 3) {
            a(i);
        } else {
            a(1);
        }
    }

    public final void a(int i) {
        Paint paint = this.g;
        yk20 yk20Var = this.d;
        boolean z = true;
        if (i == 1) {
            yk20Var.setLayerType(2, paint);
        } else if (i == 2) {
            yk20Var.setLayerType(0, paint);
            z = false;
        } else {
            yk20Var.setLayerType(0, paint);
        }
        yk20Var.setCanUseCompositingLayer$ui_graphics(z);
    }

    @Override // defpackage.o4f
    public final float b() {
        return this.p;
    }

    @Override // defpackage.o4f
    public final df1 c() {
        return this.A;
    }

    @Override // defpackage.o4f
    public final void d(float f) {
        this.t = f;
        this.d.setTranslationY(f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.o4f
    public final void e(int i) {
        this.n = i;
        Paint paint = this.g;
        if (paint == null) {
            paint = new Paint();
            this.g = paint;
        }
        paint.setXfermode(new PorterDuffXfermode(c31.l(i)));
        Q();
    }

    @Override // defpackage.o4f
    public final void f() {
        this.b.removeViewInLayout(this.d);
    }

    @Override // defpackage.o4f
    public final int g() {
        return this.o;
    }

    @Override // defpackage.o4f
    public final wz4 h() {
        return null;
    }

    @Override // defpackage.o4f
    public final void i(int i, int i2, long j) {
        boolean zA = uug.a(this.j, j);
        yk20 yk20Var = this.d;
        if (zA) {
            int i3 = this.h;
            if (i3 != i) {
                yk20Var.offsetLeftAndRight(i - i3);
            }
            int i4 = this.i;
            if (i4 != i2) {
                yk20Var.offsetTopAndBottom(i2 - i4);
            }
        } else {
            if (this.m || yk20Var.getClipToOutline()) {
                this.k = true;
            }
            yk20Var.layout(i, i2, ((int) (j >> 32)) + i, ((int) (4294967295L & j)) + i2);
            this.j = j;
        }
        this.h = i;
        this.i = i2;
    }

    @Override // defpackage.o4f
    public final float j() {
        return this.y;
    }

    @Override // defpackage.o4f
    public final float l() {
        return this.z;
    }

    @Override // defpackage.o4f
    public final long m() {
        return this.v;
    }

    @Override // defpackage.o4f
    public final long n() {
        return this.w;
    }

    @Override // defpackage.o4f
    public final void o(long j) {
        this.v = j;
        this.d.setOutlineAmbientShadowColor(uq50.g0(j));
    }

    @Override // defpackage.o4f
    public final void p() {
        Paint paint = this.g;
        if (paint == null) {
            paint = new Paint();
            this.g = paint;
        }
        paint.setColorFilter(null);
        Q();
    }

    @Override // defpackage.o4f
    public final void q(float f) {
        this.q = f;
        this.d.setScaleX(f);
    }

    @Override // defpackage.o4f
    public final float r() {
        return this.d.getCameraDistance() / this.e.getDisplayMetrics().densityDpi;
    }

    @Override // defpackage.o4f
    public final void s(boolean z) {
        boolean z2 = false;
        this.m = z && !this.l;
        this.k = true;
        if (z && this.l) {
            z2 = true;
        }
        this.d.setClipToOutline(z2);
    }

    @Override // defpackage.o4f
    public final void t(long j) {
        this.w = j;
        this.d.setOutlineSpotShadowColor(uq50.g0(j));
    }

    @Override // defpackage.o4f
    public final Matrix u() {
        return this.d.getMatrix();
    }

    @Override // defpackage.o4f
    public final void v(float f) {
        this.d.setCameraDistance(f * this.e.getDisplayMetrics().densityDpi);
    }

    @Override // defpackage.o4f
    public final void w(float f) {
        this.x = f;
        this.d.setRotationX(f);
    }

    @Override // defpackage.o4f
    public final int x() {
        return this.n;
    }

    @Override // defpackage.o4f
    public final void y(float f) {
        this.y = f;
        this.d.setRotationY(f);
    }

    @Override // defpackage.o4f
    public final float z() {
        return this.q;
    }
}
