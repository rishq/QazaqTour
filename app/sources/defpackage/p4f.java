package defpackage;

import android.os.Build;
import android.view.ViewParent;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p4f implements zqo {
    public m4f b;
    public final l4f c;
    public final a41 d;
    public Function2 e;
    public Function0 f;
    public boolean h;
    public float[] j;
    public boolean k;
    public int o;
    public p45 q;
    public boolean r;
    public boolean s;
    public boolean u;
    public long g = 9223372034707292159L;
    public final float[] i = hmk.a();
    public j39 l = eo1.e();
    public huh m = huh.Ltr;
    public final m74 n = new m74();
    public long p = fo00.b;
    public boolean t = true;
    public final gp v = new gp(this, 28);

    public p4f(m4f m4fVar, l4f l4fVar, a41 a41Var, Function2 function2, Function0 function0) {
        this.b = m4fVar;
        this.c = l4fVar;
        this.d = a41Var;
        this.e = function2;
        this.f = function0;
    }

    public final void a() {
        cil cilVar;
        Reference referencePoll;
        this.e = null;
        this.f = null;
        this.h = true;
        n(false);
        l4f l4fVar = this.c;
        if (l4fVar != null) {
            l4fVar.a(this.b);
            a41 a41Var = this.d;
            k930 k930Var = a41Var.W1;
            do {
                ReferenceQueue referenceQueue = (ReferenceQueue) k930Var.d;
                cilVar = (cil) k930Var.c;
                referencePoll = referenceQueue.poll();
                if (referencePoll != null) {
                    cilVar.l(referencePoll);
                }
            } while (referencePoll != null);
            cilVar.c(new WeakReference(this, (ReferenceQueue) k930Var.d));
            a41Var.F.l(this);
        }
    }

    public final void b(k74 k74Var, m4f m4fVar) {
        p();
        this.u = this.b.a.O() > 0.0f;
        m74 m74Var = this.n;
        rt60 rt60Var = m74Var.c;
        rt60Var.G(k74Var);
        rt60Var.c = m4fVar;
        khg.e0(m74Var, this.b);
    }

    public final float[] c() {
        float[] fArrA = this.j;
        if (fArrA == null) {
            fArrA = hmk.a();
            this.j = fArrA;
        }
        if (this.s) {
            this.s = false;
            float[] fArrD = d();
            if (this.t) {
                return fArrD;
            }
            if (!j740.I(fArrD, fArrA)) {
                fArrA[0] = Float.NaN;
                return null;
            }
        } else if (Float.isNaN(fArrA[0])) {
            return null;
        }
        return fArrA;
    }

    public final float[] d() {
        boolean z = this.r;
        float[] fArr = this.i;
        if (z) {
            m4f m4fVar = this.b;
            long jY = m4fVar.v;
            o4f o4fVar = m4fVar.a;
            if ((9223372034707292159L & jY) == 9205357640488583168L) {
                jY = o41.y(bb20.K0(this.g));
            }
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jY >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jY & 4294967295L));
            float fK = o4fVar.K();
            float fI = o4fVar.I();
            float fL = o4fVar.L();
            float fJ = o4fVar.j();
            float fL2 = o4fVar.l();
            float fZ = o4fVar.z();
            float fP = o4fVar.P();
            double d = ((double) fL) * 0.017453292519943295d;
            float fSin = (float) Math.sin(d);
            float fCos = (float) Math.cos(d);
            float f = -fSin;
            float f2 = (fI * fCos) - (0.0f * fSin);
            float f3 = (0.0f * fCos) + (fI * fSin);
            double d2 = ((double) fJ) * 0.017453292519943295d;
            float fSin2 = (float) Math.sin(d2);
            float fCos2 = (float) Math.cos(d2);
            float f4 = -fSin2;
            float f5 = fSin * fSin2;
            float f6 = fSin * fCos2;
            float f7 = fCos * fSin2;
            float f8 = fCos * fCos2;
            float f9 = (f3 * fSin2) + (fK * fCos2);
            float f10 = (f3 * fCos2) + ((-fK) * fSin2);
            double d3 = ((double) fL2) * 0.017453292519943295d;
            float fSin3 = (float) Math.sin(d3);
            float fCos3 = (float) Math.cos(d3);
            float f11 = -fSin3;
            float f12 = (fCos3 * f5) + (f11 * fCos2);
            float f13 = (f5 * fSin3) + (fCos2 * fCos3);
            float f14 = fSin3 * fCos;
            float f15 = f13 * fZ;
            float f16 = f14 * fZ;
            float f17 = ((fSin3 * f6) + (fCos3 * f4)) * fZ;
            float f18 = f12 * fP;
            float f19 = fCos * fCos3 * fP;
            float f20 = ((fCos3 * f6) + (f11 * f4)) * fP;
            float f21 = f7 * 1.0f;
            float f22 = f * 1.0f;
            float f23 = f8 * 1.0f;
            if (fArr.length >= 16) {
                fArr[0] = f15;
                fArr[1] = f16;
                fArr[2] = f17;
                fArr[3] = 0.0f;
                fArr[4] = f18;
                fArr[5] = f19;
                fArr[6] = f20;
                fArr[7] = 0.0f;
                fArr[8] = f21;
                fArr[9] = f22;
                fArr[10] = f23;
                fArr[11] = 0.0f;
                float f24 = -fIntBitsToFloat;
                fArr[12] = ((f15 * f24) - (fIntBitsToFloat2 * f18)) + f9 + fIntBitsToFloat;
                fArr[13] = ((f16 * f24) - (fIntBitsToFloat2 * f19)) + f2 + fIntBitsToFloat2;
                fArr[14] = ((f24 * f17) - (fIntBitsToFloat2 * f20)) + f10;
                fArr[15] = 1.0f;
            }
            this.r = false;
            this.t = cn1.V(fArr);
        }
        return fArr;
    }

    public final float[] e() {
        return d();
    }

    public final void f() {
        if (this.k || this.h) {
            return;
        }
        this.d.invalidate();
        n(true);
    }

    public final void g(float[] fArr) {
        float[] fArrC = c();
        if (fArrC != null) {
            hmk.e(fArr, fArrC);
        }
    }

    public final boolean h(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        m4f m4fVar = this.b;
        if (!m4fVar.w) {
            return true;
        }
        p45 p45VarD = m4fVar.d();
        if (p45VarD instanceof jeo) {
            zis zisVar = ((jeo) p45VarD).i;
            return zisVar.a <= fIntBitsToFloat && fIntBitsToFloat < zisVar.c && zisVar.b <= fIntBitsToFloat2 && fIntBitsToFloat2 < zisVar.d;
        }
        if (!(p45VarD instanceof keo)) {
            if (p45VarD instanceof ieo) {
                return hzg.F(fIntBitsToFloat, fIntBitsToFloat2, ((ieo) p45VarD).i);
            }
            k530.a();
            return false;
        }
        jwt jwtVar = ((keo) p45VarD).i;
        float f = jwtVar.c;
        float f2 = jwtVar.b;
        float f3 = jwtVar.d;
        float f4 = jwtVar.a;
        long j2 = jwtVar.f;
        long j3 = jwtVar.h;
        long j4 = jwtVar.g;
        long j5 = jwtVar.e;
        if (fIntBitsToFloat < f4 || fIntBitsToFloat >= f || fIntBitsToFloat2 < f2 || fIntBitsToFloat2 >= f3) {
            return false;
        }
        int i = (int) (j5 >> 32);
        float fIntBitsToFloat3 = Float.intBitsToFloat(i);
        int i2 = (int) (j2 >> 32);
        if (Float.intBitsToFloat(i2) + fIntBitsToFloat3 <= f - f4) {
            int i3 = (int) (j3 >> 32);
            float fIntBitsToFloat4 = Float.intBitsToFloat(i3);
            int i4 = (int) (j4 >> 32);
            if (Float.intBitsToFloat(i4) + fIntBitsToFloat4 <= f - f4) {
                int i5 = (int) (j5 & 4294967295L);
                int i6 = (int) (j3 & 4294967295L);
                if (Float.intBitsToFloat(i6) + Float.intBitsToFloat(i5) <= f3 - f2) {
                    int i7 = (int) (j2 & 4294967295L);
                    int i8 = (int) (j4 & 4294967295L);
                    if (Float.intBitsToFloat(i8) + Float.intBitsToFloat(i7) <= f3 - f2) {
                        float fIntBitsToFloat5 = Float.intBitsToFloat(i) + f4;
                        float fIntBitsToFloat6 = Float.intBitsToFloat(i5) + f2;
                        float fIntBitsToFloat7 = f - Float.intBitsToFloat(i2);
                        float fIntBitsToFloat8 = Float.intBitsToFloat(i7) + f2;
                        float fIntBitsToFloat9 = f - Float.intBitsToFloat(i4);
                        float fIntBitsToFloat10 = f3 - Float.intBitsToFloat(i8);
                        float fIntBitsToFloat11 = f3 - Float.intBitsToFloat(i6);
                        float fIntBitsToFloat12 = Float.intBitsToFloat(i3) + f4;
                        if (fIntBitsToFloat < fIntBitsToFloat5 && fIntBitsToFloat2 < fIntBitsToFloat6) {
                            return hzg.G(jwtVar.e, fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat5, fIntBitsToFloat6);
                        }
                        if (fIntBitsToFloat < fIntBitsToFloat12 && fIntBitsToFloat2 > fIntBitsToFloat11) {
                            return hzg.G(jwtVar.h, fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat12, fIntBitsToFloat11);
                        }
                        if (fIntBitsToFloat > fIntBitsToFloat7 && fIntBitsToFloat2 < fIntBitsToFloat8) {
                            return hzg.G(jwtVar.f, fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat7, fIntBitsToFloat8);
                        }
                        if (fIntBitsToFloat <= fIntBitsToFloat9 || fIntBitsToFloat2 <= fIntBitsToFloat10) {
                            return true;
                        }
                        return hzg.G(jwtVar.g, fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat9, fIntBitsToFloat10);
                    }
                }
            }
        }
        v71 v71VarA = z71.a();
        v71.c(v71VarA, jwtVar);
        return hzg.F(fIntBitsToFloat, fIntBitsToFloat2, v71VarA);
    }

    public final void i(mhl mhlVar, boolean z) {
        float[] fArrC = z ? c() : d();
        if (this.t) {
            return;
        }
        if (fArrC != null) {
            hmk.c(fArrC, mhlVar);
            return;
        }
        mhlVar.a = 0.0f;
        mhlVar.b = 0.0f;
        mhlVar.c = 0.0f;
        mhlVar.d = 0.0f;
    }

    public final long j(long j, boolean z) {
        float[] fArrD;
        if (z) {
            fArrD = c();
            if (fArrD == null) {
                return 9187343241974906880L;
            }
        } else {
            fArrD = d();
        }
        return this.t ? j : hmk.b(j, fArrD);
    }

    public final void k(long j) {
        boolean zN = a41.n();
        a41 a41Var = this.d;
        if (zN) {
            a41Var.L(-4.0f);
        }
        m4f m4fVar = this.b;
        if (!mug.b(m4fVar.t, j)) {
            m4fVar.t = j;
            m4fVar.a.i((int) (j >> 32), (int) (j & 4294967295L), m4fVar.u);
        }
        ViewParent parent = a41Var.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(a41Var, a41Var);
        }
    }

    public final void l(long j) {
        if (uug.a(j, this.g)) {
            return;
        }
        if (a41.n()) {
            this.d.L(-4.0f);
        }
        this.g = j;
        f();
    }

    public final void m(Function2 function2, Function0 function0) {
        l4f l4fVar = this.c;
        if (l4fVar == null) {
            throw u.y("currently reuse is only supported when we manage the layer lifecycle");
        }
        if (!this.b.s) {
            gmg.a("layer should have been released before reuse");
        }
        this.b = l4fVar.b();
        this.h = false;
        this.e = function2;
        this.f = function0;
        this.r = false;
        this.s = false;
        this.t = true;
        hmk.d(this.i);
        float[] fArr = this.j;
        if (fArr != null) {
            hmk.d(fArr);
        }
        this.p = fo00.b;
        this.u = false;
        this.g = 9223372034707292159L;
        this.q = null;
        this.o = 0;
    }

    public final void n(boolean z) {
        if (z != this.k) {
            this.k = z;
            a41 a41Var = this.d;
            ygl yglVar = a41Var.F;
            boolean z2 = a41Var.H;
            if (!z) {
                if (z2) {
                    return;
                }
                yglVar.l(this);
                ygl yglVar2 = a41Var.G;
                if (yglVar2 != null) {
                    yglVar2.l(this);
                    return;
                }
                return;
            }
            if (!z2) {
                yglVar.a(this);
                return;
            }
            ygl yglVar3 = a41Var.G;
            if (yglVar3 == null) {
                yglVar3 = new ygl();
                a41Var.G = yglVar3;
            }
            yglVar3.a(this);
        }
    }

    public final void o(float[] fArr) {
        hmk.e(fArr, d());
    }

    public final void p() {
        a41.n();
        if (this.k) {
            if (!fo00.a(this.p, fo00.b) && !uug.a(this.b.u, this.g)) {
                m4f m4fVar = this.b;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (this.p >> 32)) * ((int) (this.g >> 32));
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.p & 4294967295L)) * ((int) (this.g & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
                if (!z1o.d(m4fVar.v, jFloatToRawIntBits)) {
                    m4fVar.v = jFloatToRawIntBits;
                    m4fVar.a.F(jFloatToRawIntBits);
                }
            }
            this.b.e(this.l, this.m, this.g, this.v);
            n(false);
        }
    }

    public final void q(rdt rdtVar) {
        Function0 function0;
        int i;
        Function0 function1;
        int i2 = rdtVar.b | this.o;
        this.m = rdtVar.u;
        this.l = rdtVar.t;
        int i3 = i2 & 4096;
        if (i3 != 0) {
            this.p = rdtVar.o;
        }
        if ((i2 & 1) != 0) {
            m4f m4fVar = this.b;
            float f = rdtVar.c;
            o4f o4fVar = m4fVar.a;
            if (o4fVar.z() != f) {
                o4fVar.q(f);
            }
        }
        if ((i2 & 2) != 0) {
            m4f m4fVar2 = this.b;
            float f2 = rdtVar.d;
            o4f o4fVar2 = m4fVar2.a;
            if (o4fVar2.P() != f2) {
                o4fVar2.E(f2);
            }
        }
        if ((i2 & 4) != 0) {
            this.b.f(rdtVar.e);
        }
        if ((i2 & 8) != 0) {
            m4f m4fVar3 = this.b;
            float f3 = rdtVar.f;
            o4f o4fVar3 = m4fVar3.a;
            if (o4fVar3.K() != f3) {
                o4fVar3.N(f3);
            }
        }
        if ((i2 & 16) != 0) {
            m4f m4fVar4 = this.b;
            float f4 = rdtVar.g;
            o4f o4fVar4 = m4fVar4.a;
            if (o4fVar4.I() != f4) {
                o4fVar4.d(f4);
            }
        }
        boolean z = true;
        if ((i2 & 32) != 0) {
            m4f m4fVar5 = this.b;
            float f5 = rdtVar.h;
            o4f o4fVar5 = m4fVar5.a;
            if (o4fVar5.O() != f5) {
                o4fVar5.A(f5);
                m4fVar5.g = true;
                m4fVar5.a();
            }
            if (rdtVar.h > 0.0f && !this.u && (function1 = this.f) != null) {
                function1.invoke();
            }
        }
        if ((i2 & 64) != 0) {
            m4f m4fVar6 = this.b;
            long j = rdtVar.i;
            o4f o4fVar6 = m4fVar6.a;
            long jM = o4fVar6.m();
            int i4 = vz4.k;
            if (!l610.a(j, jM)) {
                o4fVar6.o(j);
            }
        }
        if ((i2 & 128) != 0) {
            m4f m4fVar7 = this.b;
            long j2 = rdtVar.j;
            o4f o4fVar7 = m4fVar7.a;
            long jN = o4fVar7.n();
            int i5 = vz4.k;
            if (!l610.a(j2, jN)) {
                o4fVar7.t(j2);
            }
        }
        if ((i2 & 1024) != 0) {
            m4f m4fVar8 = this.b;
            float f6 = rdtVar.m;
            o4f o4fVar8 = m4fVar8.a;
            if (o4fVar8.l() != f6) {
                o4fVar8.B(f6);
            }
        }
        if ((i2 & 256) != 0) {
            m4f m4fVar9 = this.b;
            float f7 = rdtVar.k;
            o4f o4fVar9 = m4fVar9.a;
            if (o4fVar9.L() != f7) {
                o4fVar9.w(f7);
            }
        }
        if ((i2 & 512) != 0) {
            m4f m4fVar10 = this.b;
            float f8 = rdtVar.l;
            o4f o4fVar10 = m4fVar10.a;
            if (o4fVar10.j() != f8) {
                o4fVar10.y(f8);
            }
        }
        if ((i2 & 2048) != 0) {
            m4f m4fVar11 = this.b;
            float f9 = rdtVar.n;
            o4f o4fVar11 = m4fVar11.a;
            if (o4fVar11.r() != f9) {
                o4fVar11.v(f9);
            }
        }
        if (i3 != 0) {
            boolean zA = fo00.a(this.p, fo00.b);
            m4f m4fVar12 = this.b;
            if (!zA) {
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.p & 4294967295L)) * ((int) (this.g & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.p >> 32)) * ((int) (this.g >> 32)))) << 32);
                if (!z1o.d(m4fVar12.v, jFloatToRawIntBits)) {
                    m4fVar12.v = jFloatToRawIntBits;
                    m4fVar12.a.F(jFloatToRawIntBits);
                }
            } else if (!z1o.d(m4fVar12.v, 9205357640488583168L)) {
                m4fVar12.v = 9205357640488583168L;
                m4fVar12.a.F(9205357640488583168L);
            }
        }
        if ((i2 & 16384) != 0) {
            m4f m4fVar13 = this.b;
            boolean z2 = rdtVar.q;
            if (m4fVar13.w != z2) {
                m4fVar13.w = z2;
                m4fVar13.g = true;
                m4fVar13.a();
            }
        }
        if ((131072 & i2) != 0) {
            m4f m4fVar14 = this.b;
            df1 df1Var = rdtVar.v;
            o4f o4fVar12 = m4fVar14.a;
            if (!Intrinsics.f(o4fVar12.c(), df1Var)) {
                o4fVar12.H(df1Var);
            }
        }
        if ((262144 & i2) != 0) {
            o4f o4fVar13 = this.b.a;
            if (!Intrinsics.f(o4fVar13.h(), null)) {
                o4fVar13.p();
            }
        }
        if ((524288 & i2) != 0) {
            m4f m4fVar15 = this.b;
            byte b = rdtVar.w;
            o4f o4fVar14 = m4fVar15.a;
            if (o4fVar14.x() != b) {
                o4fVar14.e(b);
            }
        }
        if ((32768 & i2) != 0) {
            m4f m4fVar16 = this.b;
            int i6 = rdtVar.r;
            if (i6 == 0) {
                i = 0;
            } else if (i6 == 1) {
                i = 1;
            } else {
                i = 2;
                if (i6 != 2) {
                    k530.f("Not supported composition strategy");
                    return;
                }
            }
            o4f o4fVar15 = m4fVar16.a;
            if (o4fVar15.g() != i) {
                o4fVar15.M(i);
            }
        }
        if ((i2 & 7963) != 0) {
            this.r = true;
            this.s = true;
        }
        if (Intrinsics.f(this.q, rdtVar.x)) {
            z = false;
        } else {
            p45 p45Var = rdtVar.x;
            this.q = p45Var;
            if (p45Var != null) {
                khg.B0(this.b, p45Var);
                if (Build.VERSION.SDK_INT < 33 && (((p45Var instanceof ieo) || ((p45Var instanceof keo) && !j740.L(((keo) p45Var).i))) && (function0 = this.f) != null)) {
                    function0.invoke();
                }
            }
        }
        this.o = rdtVar.b;
        if (i2 != 0 || z) {
            a41 a41Var = this.d;
            ViewParent parent = a41Var.getParent();
            if (parent != null) {
                parent.onDescendantInvalidated(a41Var, a41Var);
            }
            if (a41.n()) {
                a41Var.L(0.0f);
            }
        }
    }
}
