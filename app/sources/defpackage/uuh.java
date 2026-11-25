package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class uuh extends w4n {
    public static final o71 V;
    public suh T;
    public tuh U;

    static {
        o71 o71VarJ = jq6.j();
        o71VarJ.e(vz4.g);
        o71VarJ.l(1.0f);
        o71VarJ.m(1);
        V = o71VarJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public uuh(bvh bvhVar, suh suhVar) {
        super(bvhVar);
        this.T = suhVar;
        this.U = bvhVar.i != null ? new tuh(this) : null;
        if ((((n7l) suhVar).b.d & 512) == 0) {
            return;
        }
        rbc.f();
        throw null;
    }

    @Override // defpackage.znk
    public final int B(int i) {
        suh suhVar = this.T;
        w4n w4nVar = this.q;
        w4nVar.getClass();
        return suhVar.A0(this, w4nVar, i);
    }

    @Override // defpackage.znk
    public final int G(int i) {
        suh suhVar = this.T;
        w4n w4nVar = this.q;
        w4nVar.getClass();
        return suhVar.O(this, w4nVar, i);
    }

    public final void K1() {
        if (this.k) {
            return;
        }
        t1();
        w4n w4nVar = this.q;
        w4nVar.getClass();
        w4nVar.l = this.l;
        Q0().b();
        w4nVar.l = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L1(suh suhVar) {
        if (suhVar.equals(this.T) || (((n7l) suhVar).b.d & 512) == 0) {
            this.T = suhVar;
        } else {
            phd.j(suhVar);
            throw null;
        }
    }

    @Override // defpackage.znk
    public final int M(int i) {
        suh suhVar = this.T;
        w4n w4nVar = this.q;
        w4nVar.getClass();
        return suhVar.g(this, w4nVar, i);
    }

    @Override // defpackage.znk
    public final jdq S(long j) {
        n0(j);
        suh suhVar = this.T;
        w4n w4nVar = this.q;
        w4nVar.getClass();
        B1(suhVar.c(this, w4nVar, j));
        s1();
        return this;
    }

    @Override // defpackage.znk
    public final int c(int i) {
        suh suhVar = this.T;
        w4n w4nVar = this.q;
        w4nVar.getClass();
        return suhVar.G(this, w4nVar, i);
    }

    @Override // defpackage.w4n
    public final void d1() {
        if (this.U == null) {
            this.U = new tuh(this);
        }
    }

    @Override // defpackage.w4n
    public final ekj g1() {
        return this.U;
    }

    @Override // defpackage.w4n, defpackage.jdq
    public final void h0(long j, float f, m4f m4fVar) {
        y1(j, f, null, m4fVar);
        K1();
    }

    @Override // defpackage.jdq
    public final void i0(long j, float f, Function1 function1) {
        y1(j, f, function1, null);
        K1();
    }

    @Override // defpackage.w4n
    public final n7l i1() {
        return ((n7l) this.T).b;
    }

    @Override // defpackage.ckj
    public final int v0(az azVar) {
        tuh tuhVar = this.U;
        if (tuhVar == null) {
            return kf60.u(this, azVar);
        }
        ugl uglVar = tuhVar.u;
        int iD = uglVar.d(azVar);
        return iD >= 0 ? uglVar.c[iD] : Level.ALL_INT;
    }

    @Override // defpackage.w4n
    public final void x1(k74 k74Var, m4f m4fVar) {
        w4n w4nVar;
        w4n w4nVar2 = this.q;
        w4nVar2.getClass();
        w4nVar2.b1(k74Var, m4fVar);
        if (!((a41) evh.a(this.p)).getShowLayoutBounds() || (w4nVar = this.q) == null) {
            return;
        }
        if (uug.a(this.d, w4nVar.d) && mug.b(w4nVar.A, 0L)) {
            return;
        }
        long j = this.d;
        k74Var.s(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, V);
    }
}
