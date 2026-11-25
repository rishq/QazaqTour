package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class czu extends du8 implements fm5, ozn {
    public wt8 A;
    public u51 B;
    public t51 C;
    public boolean D;
    public ozu r;
    public lbo s;
    public boolean t;
    public nbd u;
    public lgl v;
    public rl3 w;
    public boolean x;
    public t51 y;
    public nzu z;

    @Override // defpackage.wt8
    public final void D() {
        boolean zG1 = g1();
        if (this.D != zG1) {
            this.D = zG1;
            ozu ozuVar = this.r;
            lbo lboVar = this.s;
            boolean z = this.x;
            t51 t51Var = z ? this.C : this.y;
            h1(t51Var, this.w, this.u, this.v, lboVar, ozuVar, z, this.t);
        }
    }

    @Override // defpackage.ozn
    public final void M() {
        u51 u51Var = (u51) yg8.u(this, uqo.a);
        if (Intrinsics.f(u51Var, this.B)) {
            return;
        }
        this.B = u51Var;
        this.C = null;
        wt8 wt8Var = this.A;
        if (wt8Var != null) {
            d1(wt8Var);
        }
        this.A = null;
        f1();
        nzu nzuVar = this.z;
        if (nzuVar != null) {
            ozu ozuVar = this.r;
            lbo lboVar = this.s;
            t51 t51Var = this.x ? this.C : this.y;
            nzuVar.A1(t51Var, this.w, this.u, this.v, lboVar, ozuVar, this.t, this.D);
        }
    }

    @Override // defpackage.n7l
    public final boolean R0() {
        return false;
    }

    @Override // defpackage.n7l
    public final void U0() {
        this.D = g1();
        f1();
        if (this.z == null) {
            ozu ozuVar = this.r;
            t51 t51Var = this.x ? this.C : this.y;
            nzu nzuVar = new nzu(t51Var, this.w, this.u, this.v, this.s, ozuVar, this.t, this.D);
            c1(nzuVar);
            this.z = nzuVar;
        }
    }

    @Override // defpackage.n7l
    public final void V0() {
        wt8 wt8Var = this.A;
        if (wt8Var != null) {
            d1(wt8Var);
        }
    }

    public final void f1() {
        wt8 wt8Var = this.A;
        if (wt8Var != null) {
            if (((n7l) wt8Var).b.o) {
                return;
            }
            c1(wt8Var);
            return;
        }
        if (this.x) {
            isg.N(this, new lju(this, (byte) 10));
        }
        t51 t51Var = this.x ? this.C : this.y;
        if (t51Var != null) {
            du8 du8Var = t51Var.i;
            if (du8Var.b.o) {
                return;
            }
            c1(du8Var);
            this.A = du8Var;
        }
    }

    public final boolean g1() {
        huh huhVar = huh.Ltr;
        if (this.o) {
            huhVar = ln1.y0(this).A;
        }
        return huhVar != huh.Rtl || this.s == lbo.Vertical;
    }

    public final void h1(t51 t51Var, rl3 rl3Var, nbd nbdVar, lgl lglVar, lbo lboVar, ozu ozuVar, boolean z, boolean z2) {
        boolean z3;
        this.r = ozuVar;
        this.s = lboVar;
        boolean z4 = true;
        if (this.x != z) {
            this.x = z;
            z3 = true;
        } else {
            z3 = false;
        }
        if (Intrinsics.f(this.y, t51Var)) {
            z4 = false;
        } else {
            this.y = t51Var;
        }
        if (z3 || (z4 && !z)) {
            wt8 wt8Var = this.A;
            if (wt8Var != null) {
                d1(wt8Var);
            }
            this.A = null;
            f1();
        }
        this.t = z2;
        this.u = nbdVar;
        this.v = lglVar;
        this.w = rl3Var;
        boolean zG1 = g1();
        this.D = zG1;
        nzu nzuVar = this.z;
        if (nzuVar != null) {
            nzuVar.A1(this.x ? this.C : this.y, rl3Var, nbdVar, lglVar, lboVar, ozuVar, z2, zG1);
        }
    }
}
