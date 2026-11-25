package defpackage;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class joi implements View.OnTouchListener {
    public static final int r = ViewConfiguration.getTapTimeout();
    public final cq2 b;
    public final AccelerateInterpolator c;
    public final ut9 d;
    public vd e;
    public final float[] f;
    public final float[] g;
    public final int h;
    public final float[] i;
    public final float[] j;
    public final float[] k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public final ut9 q;

    public joi(ut9 ut9Var) {
        cq2 cq2Var = new cq2();
        cq2Var.e = Long.MIN_VALUE;
        cq2Var.g = -1L;
        cq2Var.f = 0L;
        this.b = cq2Var;
        this.c = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.g = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.i = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.j = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.k = fArr5;
        this.d = ut9Var;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float f2 = ((int) ((1575.0f * f) + 0.5f)) / 1000.0f;
        fArr5[0] = f2;
        fArr5[1] = f2;
        float f3 = ((int) ((f * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f3;
        fArr4[1] = f3;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.h = r;
        cq2Var.a = (short) 500;
        cq2Var.b = (short) 500;
        this.q = ut9Var;
    }

    public static float c(float f, float f2, float f3) {
        if (f > f3) {
            return f3;
        }
        return f < f2 ? f2 : f;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    public final float b(int i, float f, float f2, float f3) {
        float fC;
        float interpolation;
        float fC2 = c(this.f[i] * f2, 0.0f, this.g[i]);
        float f4 = f(f2 - f, fC2) - f(f, fC2);
        AccelerateInterpolator accelerateInterpolator = this.c;
        if (f4 >= 0.0f) {
            if (f4 > 0.0f) {
                interpolation = accelerateInterpolator.getInterpolation(f4);
            } else {
                fC = 0.0f;
            }
            if (fC == 0.0f) {
                return 0.0f;
            }
            float f5 = this.i[i];
            float f6 = this.j[i];
            float f7 = this.k[i];
            float f8 = f5 * f3;
            return fC > 0.0f ? c(fC * f8, f6, f7) : -c((-fC) * f8, f6, f7);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-f4);
        fC = c(interpolation, -1.0f, 1.0f);
        if (fC == 0.0f) {
            return 0.0f;
        }
        float f9 = this.i[i];
        float f10 = this.j[i];
        float f11 = this.k[i];
        float f12 = f9 * f3;
        if (fC > 0.0f) {
        }
    }

    public final float f(float f, float f2) {
        if (f2 != 0.0f && f < f2) {
            if (f >= 0.0f) {
                return 1.0f - (f / f2);
            }
            if (this.o) {
                return 1.0f;
            }
        }
        return 0.0f;
    }

    public final void g() {
        int i = 0;
        if (this.m) {
            this.o = false;
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        cq2 cq2Var = this.b;
        int i2 = (int) (jCurrentAnimationTimeMillis - cq2Var.e);
        short s = cq2Var.b;
        if (i2 > s) {
            i = s;
        } else if (i2 >= 0) {
            i = i2;
        }
        cq2Var.i = i;
        cq2Var.h = cq2Var.a(jCurrentAnimationTimeMillis);
        cq2Var.g = jCurrentAnimationTimeMillis;
    }

    public final boolean i() {
        ut9 ut9Var;
        int count;
        cq2 cq2Var = this.b;
        float f = cq2Var.d;
        int iAbs = (int) (f / Math.abs(f));
        Math.abs(cq2Var.c);
        if (iAbs != 0 && (count = (ut9Var = this.q).getCount()) != 0) {
            int childCount = ut9Var.getChildCount();
            int firstVisiblePosition = ut9Var.getFirstVisiblePosition();
            int i = firstVisiblePosition + childCount;
            if (iAbs <= 0 ? !(iAbs >= 0 || (firstVisiblePosition <= 0 && ut9Var.getChildAt(0).getTop() >= 0)) : !(i >= count && ut9Var.getChildAt(childCount - 1).getBottom() <= ut9Var.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0014, code lost:
    
        if (r0 != 3) goto L29;
     */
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
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r9, android.view.MotionEvent r10) {
        /*
            r8 = this;
            boolean r0 = r8.p
            r1 = 0
            if (r0 != 0) goto L7
            goto L78
        L7:
            int r0 = r10.getActionMasked()
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L1b
            if (r0 == r3) goto L17
            if (r0 == r2) goto L1f
            r9 = 3
            if (r0 == r9) goto L17
            goto L78
        L17:
            r8.g()
            return r1
        L1b:
            r8.n = r3
            r8.l = r1
        L1f:
            float r0 = r10.getX()
            int r4 = r9.getWidth()
            float r4 = (float) r4
            ut9 r5 = r8.d
            int r6 = r5.getWidth()
            float r6 = (float) r6
            float r0 = r8.b(r1, r0, r4, r6)
            float r10 = r10.getY()
            int r9 = r9.getHeight()
            float r9 = (float) r9
            int r4 = r5.getHeight()
            float r4 = (float) r4
            float r9 = r8.b(r3, r10, r9, r4)
            cq2 r10 = r8.b
            r10.c = r0
            r10.d = r9
            boolean r9 = r8.o
            if (r9 != 0) goto L78
            boolean r9 = r8.i()
            if (r9 == 0) goto L78
            vd r9 = r8.e
            if (r9 != 0) goto L60
            vd r9 = new vd
            r9.<init>(r8, r2)
            r8.e = r9
        L60:
            r8.o = r3
            r8.m = r3
            boolean r10 = r8.l
            if (r10 != 0) goto L73
            int r10 = r8.h
            if (r10 <= 0) goto L73
            long r6 = (long) r10
            java.util.WeakHashMap r10 = defpackage.tj20.a
            r5.postOnAnimationDelayed(r9, r6)
            goto L76
        L73:
            r9.run()
        L76:
            r8.l = r3
        L78:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.joi.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
