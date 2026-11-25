package defpackage;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dvh implements yr9 {
    public final m74 b = new m74();
    public xr9 c;

    @Override // defpackage.yr9
    public final rt60 B0() {
        return this.b.c;
    }

    @Override // defpackage.yr9
    public final void E(yl3 yl3Var, long j, long j2, long j3, float f, vbh vbhVar) {
        this.b.E(yl3Var, j, j2, j3, f, vbhVar);
    }

    @Override // defpackage.yr9
    public final void E0(ArrayList arrayList, long j, float f) {
        this.b.E0(arrayList, j, f);
    }

    @Override // defpackage.yr9
    public final long H0() {
        return this.b.H0();
    }

    @Override // defpackage.yr9
    public final void I0(yl3 yl3Var, long j, long j2, float f, vbh vbhVar, int i) {
        this.b.I0(yl3Var, j, j2, f, vbhVar, i);
    }

    @Override // defpackage.j39
    public final long L0(long j) {
        return this.b.L0(j);
    }

    @Override // defpackage.j39
    public final int N(float f) {
        return this.b.N(f);
    }

    @Override // defpackage.yr9
    public final void P(l61 l61Var, long j, long j2, long j3, float f, wz4 wz4Var, int i) {
        this.b.P(l61Var, j, j2, j3, f, wz4Var, i);
    }

    @Override // defpackage.yr9
    public final void P0(long j, long j2, long j3, long j4, vbh vbhVar, float f, int i) {
        this.b.P0(j, j2, j3, j4, vbhVar, f, i);
    }

    @Override // defpackage.yr9
    public final void Q(v71 v71Var, yl3 yl3Var, float f, vbh vbhVar, int i) {
        this.b.Q(v71Var, yl3Var, f, vbhVar, i);
    }

    @Override // defpackage.j39
    public final float R(long j) {
        return this.b.R(j);
    }

    @Override // defpackage.yr9
    public final void U(long j, float f, long j2, float f2, vbh vbhVar) {
        this.b.U(j, f, j2, f2, vbhVar);
    }

    @Override // defpackage.yr9
    public final void Y(long j, float f, float f2, long j2, long j3, float f3, vbh vbhVar) {
        this.b.Y(j, f, f2, j2, j3, f3, vbhVar);
    }

    public final void a() {
        m74 m74Var = this.b;
        rt60 rt60Var = m74Var.c;
        k74 k74VarK = m74Var.c.k();
        wt8 wt8Var = this.c;
        if (wt8Var == null) {
            throw u.y("Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer.");
        }
        n7l n7lVar = (n7l) wt8Var;
        n7l n7lVarT0 = n7lVar.b.g;
        if (n7lVarT0 != null && (n7lVarT0.e & 4) != 0) {
            while (true) {
                if (n7lVarT0 != null) {
                    int i = n7lVarT0.d;
                    if ((i & 2) == 0) {
                        if ((i & 4) != 0) {
                            break;
                        } else {
                            n7lVarT0 = n7lVarT0.g;
                        }
                    }
                }
                n7lVarT0 = null;
                break;
            }
        } else {
            n7lVarT0 = null;
            break;
        }
        if (n7lVarT0 == null) {
            w4n w4nVarW0 = ln1.w0(wt8Var, 4);
            if (w4nVarW0.i1() == n7lVar.b) {
                w4nVarW0 = w4nVarW0.q;
                w4nVarW0.getClass();
            }
            w4nVarW0.x1(k74VarK, (m4f) rt60Var.c);
            return;
        }
        cil cilVar = null;
        while (n7lVarT0 != null) {
            if (n7lVarT0 instanceof xr9) {
                xr9 xr9Var = (xr9) n7lVarT0;
                m4f m4fVar = (m4f) rt60Var.c;
                w4n w4nVarW1 = ln1.w0(xr9Var, 4);
                long jK0 = bb20.K0(w4nVarW1.d);
                bvh bvhVar = w4nVarW1.p;
                bvhVar.getClass();
                ((a41) evh.a(bvhVar)).getSharedDrawScope().c(k74VarK, jK0, w4nVarW1, xr9Var, m4fVar);
            } else if ((n7lVarT0.d & 4) != 0 && (n7lVarT0 instanceof du8)) {
                int i2 = 0;
                for (n7l n7lVar2 = ((du8) n7lVarT0).q; n7lVar2 != null; n7lVar2 = n7lVar2.g) {
                    if ((n7lVar2.d & 4) != 0) {
                        i2++;
                        if (i2 == 1) {
                            n7lVarT0 = n7lVar2;
                        } else {
                            if (cilVar == null) {
                                cilVar = new cil(new n7l[16]);
                            }
                            if (n7lVarT0 != null) {
                                cilVar.c(n7lVarT0);
                                n7lVarT0 = null;
                            }
                            cilVar.c(n7lVar2);
                        }
                    }
                }
                if (i2 == 1) {
                }
            }
            n7lVarT0 = ln1.t0(cilVar);
        }
    }

    @Override // defpackage.j39
    public final float b() {
        return this.b.b();
    }

    public final void c(k74 k74Var, long j, w4n w4nVar, xr9 xr9Var, m4f m4fVar) {
        xr9 xr9Var2 = this.c;
        this.c = xr9Var;
        huh huhVar = w4nVar.p.A;
        rt60 rt60Var = this.b.c;
        j39 j39VarM = rt60Var.m();
        huh huhVarN = rt60Var.n();
        k74 k74VarK = rt60Var.k();
        long jO = rt60Var.o();
        m4f m4fVar2 = (m4f) rt60Var.c;
        rt60Var.I(w4nVar);
        rt60Var.J(huhVar);
        rt60Var.G(k74Var);
        rt60Var.K(j);
        rt60Var.c = m4fVar;
        k74Var.q();
        try {
            xr9Var.f(this);
            k74Var.i();
            rt60Var.I(j39VarM);
            rt60Var.J(huhVarN);
            rt60Var.G(k74VarK);
            rt60Var.K(jO);
            rt60Var.c = m4fVar2;
            this.c = xr9Var2;
        } catch (Throwable th) {
            k74Var.i();
            rt60Var.I(j39VarM);
            rt60Var.J(huhVarN);
            rt60Var.G(k74VarK);
            rt60Var.K(jO);
            rt60Var.c = m4fVar2;
            throw th;
        }
    }

    @Override // defpackage.yr9
    public final void c0(vwx vwxVar, long j, vbh vbhVar) {
        this.b.c0(vwxVar, j, vbhVar);
    }

    @Override // defpackage.yr9
    public final long e() {
        return this.b.e();
    }

    @Override // defpackage.yr9
    public final huh getLayoutDirection() {
        return this.b.b.b;
    }

    @Override // defpackage.yr9
    public final void l(long j, m4f m4fVar, Function1 function1) {
        m4fVar.e(this, getLayoutDirection(), j, new cc1((Object) this, (Object) this.c, (Object) function1, (byte) 7));
    }

    @Override // defpackage.yr9
    public final void l0(long j, long j2, long j3, float f, vbh vbhVar, wz4 wz4Var, int i) {
        this.b.l0(j, j2, j3, f, vbhVar, wz4Var, i);
    }

    @Override // defpackage.yr9
    public final void m(v71 v71Var, long j, float f, vbh vbhVar) {
        this.b.m(v71Var, j, f, vbhVar);
    }

    @Override // defpackage.j39
    public final long o(float f) {
        return this.b.o(f);
    }

    @Override // defpackage.j39
    public final long p(long j) {
        return this.b.p(j);
    }

    @Override // defpackage.j39
    public final float p0(int i) {
        return this.b.p0(i);
    }

    @Override // defpackage.yr9
    public final void q(long j, long j2, long j3, float f, int i, w71 w71Var) {
        this.b.q(j, j2, j3, f, i, w71Var);
    }

    @Override // defpackage.j39
    public final float q0(float f) {
        return f / this.b.b();
    }

    @Override // defpackage.j39
    public final float t(long j) {
        return this.b.t(j);
    }

    @Override // defpackage.j39
    public final float u0() {
        return this.b.u0();
    }

    @Override // defpackage.j39
    public final float x0(float f) {
        return this.b.b() * f;
    }

    @Override // defpackage.j39
    public final long z(float f) {
        return this.b.z(f);
    }

    @Override // defpackage.yr9
    public final void z0(nwr nwrVar, float f, long j) {
        this.b.z0(nwrVar, f, j);
    }
}
