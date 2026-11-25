package defpackage;

import android.graphics.Matrix;
import android.graphics.PointF;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class eo00 {
    public final Matrix b;
    public final Matrix c;
    public final Matrix d;
    public final float[] e;
    public t33 l;
    public t33 m;
    public t33 n;
    public t33 o;
    public t33 p;
    public ecd q;
    public ecd r;
    public ecd s;
    public ecd t;
    public ecd u;
    public t33 v;
    public t33 w;
    public final boolean x;
    public final Matrix a = new Matrix();
    public float f = Float.NaN;
    public float g = Float.NaN;
    public float h = Float.NaN;
    public float i = 1.0f;
    public float j = 1.0f;
    public boolean k = true;

    public eo00(pb1 pb1Var) {
        lb1 lb1Var = pb1Var.a;
        this.l = lb1Var == null ? null : lb1Var.a0();
        rb1 rb1Var = pb1Var.b;
        this.m = rb1Var == null ? null : rb1Var.a0();
        ib1 ib1Var = pb1Var.c;
        this.n = ib1Var == null ? null : ib1Var.a0();
        jb1 jb1Var = pb1Var.d;
        this.o = jb1Var == null ? null : jb1Var.a0();
        jb1 jb1Var2 = pb1Var.f;
        this.q = jb1Var2 == null ? null : jb1Var2.a0();
        this.x = pb1Var.m;
        jb1 jb1Var3 = pb1Var.h;
        this.s = jb1Var3 == null ? null : jb1Var3.a0();
        jb1 jb1Var4 = pb1Var.i;
        this.t = jb1Var4 == null ? null : jb1Var4.a0();
        jb1 jb1Var5 = pb1Var.j;
        this.u = jb1Var5 == null ? null : jb1Var5.a0();
        if (this.q != null) {
            this.b = new Matrix();
            this.c = new Matrix();
            this.d = new Matrix();
            this.e = new float[9];
        } else {
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
        }
        jb1 jb1Var6 = pb1Var.g;
        this.r = jb1Var6 == null ? null : jb1Var6.a0();
        ib1 ib1Var2 = pb1Var.e;
        if (ib1Var2 != null) {
            this.p = ib1Var2.a0();
        }
        jb1 jb1Var7 = pb1Var.k;
        if (jb1Var7 != null) {
            this.v = jb1Var7.a0();
        } else {
            this.v = null;
        }
        jb1 jb1Var8 = pb1Var.l;
        if (jb1Var8 != null) {
            this.w = jb1Var8.a0();
        } else {
            this.w = null;
        }
    }

    public final void a(v33 v33Var) {
        v33Var.f(this.p);
        v33Var.f(this.v);
        v33Var.f(this.w);
        v33Var.f(this.l);
        v33Var.f(this.m);
        v33Var.f(this.n);
        v33Var.f(this.o);
        v33Var.f(this.q);
        v33Var.f(this.r);
        v33Var.f(this.s);
        v33Var.f(this.t);
        v33Var.f(this.u);
    }

    public final void b(p33 p33Var) {
        t33 t33Var = this.p;
        if (t33Var != null) {
            t33Var.a(p33Var);
        }
        t33 t33Var2 = this.v;
        if (t33Var2 != null) {
            t33Var2.a(p33Var);
        }
        t33 t33Var3 = this.w;
        if (t33Var3 != null) {
            t33Var3.a(p33Var);
        }
        t33 t33Var4 = this.l;
        if (t33Var4 != null) {
            t33Var4.a(p33Var);
        }
        t33 t33Var5 = this.m;
        if (t33Var5 != null) {
            t33Var5.a(p33Var);
        }
        t33 t33Var6 = this.n;
        if (t33Var6 != null) {
            t33Var6.a(p33Var);
        }
        t33 t33Var7 = this.o;
        if (t33Var7 != null) {
            t33Var7.a(p33Var);
        }
        ecd ecdVar = this.q;
        if (ecdVar != null) {
            ecdVar.a(p33Var);
        }
        ecd ecdVar2 = this.r;
        if (ecdVar2 != null) {
            ecdVar2.a(p33Var);
        }
        ecd ecdVar3 = this.s;
        if (ecdVar3 != null) {
            ecdVar3.a(p33Var);
            this.s.a(new do00(this, (byte) 0));
        }
        ecd ecdVar4 = this.t;
        if (ecdVar4 != null) {
            ecdVar4.a(p33Var);
            this.t.a(new do00(this, (byte) 1));
        }
        ecd ecdVar5 = this.u;
        if (ecdVar5 != null) {
            ecdVar5.a(p33Var);
            this.u.a(new do00(this, (byte) 2));
        }
    }

    public final boolean c(s39 s39Var, Object obj) {
        Float fValueOf = Float.valueOf(100.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        if (obj == gmj.a) {
            t33 t33Var = this.l;
            if (t33Var == null) {
                this.l = new xb20(s39Var, new PointF());
                return true;
            }
            t33Var.k(s39Var);
            return true;
        }
        if (obj == gmj.b) {
            t33 t33Var2 = this.m;
            if (t33Var2 == null) {
                this.m = new xb20(s39Var, new PointF());
                return true;
            }
            t33Var2.k(s39Var);
            return true;
        }
        if (obj == gmj.c) {
            t33 t33Var3 = this.m;
            if (t33Var3 instanceof ixw) {
                ((ixw) t33Var3).m = s39Var;
                return true;
            }
        }
        if (obj == gmj.d) {
            t33 t33Var4 = this.m;
            if (t33Var4 instanceof ixw) {
                ((ixw) t33Var4).n = s39Var;
                return true;
            }
        }
        if (obj == gmj.j) {
            t33 t33Var5 = this.n;
            if (t33Var5 == null) {
                this.n = new xb20(s39Var, new huu());
                return true;
            }
            t33Var5.k(s39Var);
            return true;
        }
        if (obj == gmj.k) {
            t33 t33Var6 = this.o;
            if (t33Var6 == null) {
                this.o = new xb20(s39Var, fValueOf2);
                return true;
            }
            t33Var6.k(s39Var);
            return true;
        }
        if (obj == 3) {
            t33 t33Var7 = this.p;
            if (t33Var7 == null) {
                this.p = new xb20(s39Var, 100);
                return true;
            }
            t33Var7.k(s39Var);
            return true;
        }
        if (obj == gmj.A) {
            t33 t33Var8 = this.v;
            if (t33Var8 == null) {
                this.v = new xb20(s39Var, fValueOf);
                return true;
            }
            t33Var8.k(s39Var);
            return true;
        }
        if (obj == gmj.B) {
            t33 t33Var9 = this.w;
            if (t33Var9 == null) {
                this.w = new xb20(s39Var, fValueOf);
                return true;
            }
            t33Var9.k(s39Var);
            return true;
        }
        if (obj == gmj.o) {
            ecd ecdVar = this.q;
            if (ecdVar == null) {
                ecdVar = new ecd(Collections.singletonList(new iih(fValueOf2)));
                this.q = ecdVar;
            }
            ecdVar.k(s39Var);
            return true;
        }
        if (obj == gmj.p) {
            ecd ecdVar2 = this.r;
            if (ecdVar2 == null) {
                ecdVar2 = new ecd(Collections.singletonList(new iih(fValueOf2)));
                this.r = ecdVar2;
            }
            ecdVar2.k(s39Var);
            return true;
        }
        if (obj == gmj.l) {
            ecd ecdVar3 = this.s;
            if (ecdVar3 == null) {
                ecdVar3 = new ecd(Collections.singletonList(new iih(fValueOf2)));
                this.s = ecdVar3;
            }
            ecdVar3.k(s39Var);
            return true;
        }
        if (obj == gmj.m) {
            ecd ecdVar4 = this.t;
            if (ecdVar4 == null) {
                ecdVar4 = new ecd(Collections.singletonList(new iih(fValueOf2)));
                this.t = ecdVar4;
            }
            ecdVar4.k(s39Var);
            return true;
        }
        if (obj != gmj.n) {
            return false;
        }
        ecd ecdVar5 = this.u;
        if (ecdVar5 == null) {
            ecdVar5 = new ecd(Collections.singletonList(new iih(fValueOf2)));
            this.u = ecdVar5;
        }
        ecdVar5.k(s39Var);
        return true;
    }

    public final void d() {
        for (int i = 0; i < 9; i++) {
            this.e[i] = 0.0f;
        }
    }

    public final Matrix e() {
        ecd ecdVar;
        ecd ecdVar2;
        PointF pointF;
        huu huuVar;
        PointF pointF2;
        Matrix matrix = this.a;
        matrix.reset();
        ecd ecdVar3 = this.s;
        if ((ecdVar3 != null && ecdVar3.m() != 0.0f) || (((ecdVar = this.t) != null && ecdVar.m() != 0.0f) || ((ecdVar2 = this.u) != null && ecdVar2.m() != 0.0f))) {
            ecd ecdVar4 = this.s;
            float fM = ecdVar4 != null ? ecdVar4.m() : 0.0f;
            ecd ecdVar5 = this.t;
            float fM2 = ecdVar5 != null ? ecdVar5.m() : 0.0f;
            ecd ecdVar6 = this.u;
            float fM3 = ecdVar6 != null ? ecdVar6.m() : 0.0f;
            if (this.k || fM != this.f || fM2 != this.g || fM3 != this.h) {
                this.f = fM;
                this.g = fM2;
                this.h = fM3;
                if (fM != 0.0f) {
                    this.i = (float) Math.cos(Math.toRadians(fM));
                } else {
                    this.i = 1.0f;
                }
                if (fM2 != 0.0f) {
                    this.j = (float) Math.cos(Math.toRadians(fM2));
                } else {
                    this.j = 1.0f;
                }
                this.k = false;
            }
            t33 t33Var = this.l;
            PointF pointF3 = t33Var == null ? null : (PointF) t33Var.f();
            t33 t33Var2 = this.m;
            PointF pointF4 = t33Var2 == null ? null : (PointF) t33Var2.f();
            t33 t33Var3 = this.n;
            huu huuVar2 = t33Var3 != null ? (huu) t33Var3.f() : null;
            x2j.K(matrix, pointF3, pointF4, huuVar2 != null ? huuVar2.a : 1.0f, huuVar2 != null ? huuVar2.b : 1.0f, fM, fM2, fM3, this.i, this.j);
            return matrix;
        }
        t33 t33Var4 = this.m;
        if (t33Var4 != null && (pointF2 = (PointF) t33Var4.f()) != null) {
            float f = pointF2.x;
            if (f != 0.0f || pointF2.y != 0.0f) {
                matrix.preTranslate(f, pointF2.y);
            }
        }
        if (!this.x) {
            t33 t33Var5 = this.o;
            if (t33Var5 != null) {
                float fFloatValue = t33Var5 instanceof xb20 ? ((Float) t33Var5.f()).floatValue() : ((ecd) t33Var5).m();
                if (fFloatValue != 0.0f) {
                    matrix.preRotate(fFloatValue);
                }
            }
        } else if (t33Var4 != null) {
            float f2 = t33Var4.d;
            PointF pointF5 = (PointF) t33Var4.f();
            float f3 = pointF5.x;
            float f4 = pointF5.y;
            t33Var4.j(1.0E-4f + f2);
            PointF pointF6 = (PointF) t33Var4.f();
            t33Var4.j(f2);
            matrix.preRotate((float) Math.toDegrees(Math.atan2(pointF6.y - f4, pointF6.x - f3)));
        }
        ecd ecdVar7 = this.q;
        if (ecdVar7 != null) {
            ecd ecdVar8 = this.r;
            float fCos = ecdVar8 == null ? 0.0f : (float) Math.cos(Math.toRadians((-ecdVar8.m()) + 90.0f));
            ecd ecdVar9 = this.r;
            float fSin = ecdVar9 == null ? 1.0f : (float) Math.sin(Math.toRadians((-ecdVar9.m()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(ecdVar7.m()));
            d();
            float[] fArr = this.e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f5 = -fSin;
            fArr[3] = f5;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            Matrix matrix2 = this.b;
            matrix2.setValues(fArr);
            d();
            fArr[0] = 1.0f;
            fArr[3] = fTan;
            fArr[4] = 1.0f;
            fArr[8] = 1.0f;
            Matrix matrix3 = this.c;
            matrix3.setValues(fArr);
            d();
            fArr[0] = fCos;
            fArr[1] = f5;
            fArr[3] = fSin;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            Matrix matrix4 = this.d;
            matrix4.setValues(fArr);
            matrix3.preConcat(matrix2);
            matrix4.preConcat(matrix3);
            matrix.preConcat(matrix4);
        }
        t33 t33Var6 = this.n;
        if (t33Var6 != null && (huuVar = (huu) t33Var6.f()) != null) {
            float f6 = huuVar.a;
            if (f6 != 1.0f || huuVar.b != 1.0f) {
                matrix.preScale(f6, huuVar.b);
            }
        }
        t33 t33Var7 = this.l;
        if (t33Var7 != null && (pointF = (PointF) t33Var7.f()) != null) {
            float f7 = pointF.x;
            if (f7 != 0.0f || pointF.y != 0.0f) {
                matrix.preTranslate(-f7, -pointF.y);
            }
        }
        return matrix;
    }

    public final Matrix f(float f) {
        t33 t33Var = this.m;
        PointF pointF = t33Var == null ? null : (PointF) t33Var.f();
        t33 t33Var2 = this.n;
        huu huuVar = t33Var2 == null ? null : (huu) t33Var2.f();
        t33 t33Var3 = this.l;
        PointF pointF2 = t33Var3 != null ? (PointF) t33Var3.f() : null;
        Matrix matrix = this.a;
        matrix.reset();
        if (pointF != null) {
            matrix.preTranslate(pointF.x * f, pointF.y * f);
        }
        ecd ecdVar = this.s;
        float fM = ecdVar != null ? ecdVar.m() * f : 0.0f;
        ecd ecdVar2 = this.t;
        float fM2 = ecdVar2 != null ? ecdVar2.m() * f : 0.0f;
        ecd ecdVar3 = this.u;
        float fM3 = ecdVar3 != null ? ecdVar3.m() * f : 0.0f;
        if (fM == 0.0f && fM2 == 0.0f && fM3 == 0.0f) {
            t33 t33Var4 = this.o;
            if (t33Var4 != null) {
                matrix.preRotate(((Float) t33Var4.f()).floatValue() * f, pointF2 == null ? 0.0f : pointF2.x, pointF2 != null ? pointF2.y : 0.0f);
            }
        } else {
            float fCos = fM != 0.0f ? (float) Math.cos(Math.toRadians(fM)) : 1.0f;
            float fCos2 = fM2 != 0.0f ? (float) Math.cos(Math.toRadians(fM2)) : 1.0f;
            if (fM3 != 0.0f) {
                matrix.preRotate(fM3, pointF2 == null ? 0.0f : pointF2.x, pointF2 != null ? pointF2.y : 0.0f);
            }
            x2j.J(matrix, fM, fM2, fCos, fCos2);
        }
        if (huuVar != null) {
            double d = f;
            matrix.preScale((float) Math.pow(huuVar.a, d), (float) Math.pow(huuVar.b, d));
        }
        return matrix;
    }
}
