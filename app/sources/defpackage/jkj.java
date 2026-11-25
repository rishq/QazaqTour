package defpackage;

import androidx.compose.ui.node.Owner;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jkj extends jdq implements znk, gz, obl {
    public boolean D;
    public final fvh g;
    public boolean h;
    public boolean l;
    public boolean m;
    public boolean n;
    public b96 o;
    public Function1 q;
    public m4f r;
    public boolean w;
    public Object z;
    public int i = Integer.MAX_VALUE;
    public int j = Integer.MAX_VALUE;
    public zuh k = zuh.NotUsed;
    public long p = 0;
    public gkj s = gkj.IsNotPlaced;
    public final yjj t = new yjj(this);
    public final cil u = new cil(new jkj[16]);
    public boolean v = true;
    public final ikj x = new ikj(this, 0);
    public boolean y = true;
    public long A = e96.b(0, 0, 0, 0, 15);
    public final ikj B = new ikj(this, 2);
    public final ikj C = new ikj(this, 1);

    public jkj(fvh fvhVar) {
        this.g = fvhVar;
        this.z = fvhVar.p.t;
    }

    public final zuh A0() {
        return this.k;
    }

    @Override // defpackage.znk
    public final int B(int i) {
        U0();
        ekj ekjVarG1 = this.g.a().g1();
        ekjVarG1.getClass();
        return ekjVarG1.B(i);
    }

    @Override // defpackage.gz
    public final smg D() {
        return (smg) this.g.a.G.d;
    }

    public final boolean F0() {
        fvh fvhVar = this.g;
        return j740.K(fvhVar.a) || fvhVar.c;
    }

    @Override // defpackage.znk
    public final int G(int i) {
        U0();
        ekj ekjVarG1 = this.g.a().g1();
        ekjVarG1.getClass();
        return ekjVarG1.G(i);
    }

    @Override // defpackage.gz
    public final int J() {
        return this.j;
    }

    public final void K0(boolean z) {
        bvh bvhVarW;
        fvh fvhVar = this.g;
        bvh bvhVarW2 = fvhVar.a.w();
        zuh zuhVar = fvhVar.a.D;
        if (bvhVarW2 == null || zuhVar == zuh.NotUsed) {
            return;
        }
        while (bvhVarW2.D == zuhVar && (bvhVarW = bvhVarW2.w()) != null) {
            bvhVarW2 = bvhVarW;
        }
        int i = hkj.b[zuhVar.ordinal()];
        if (i == 1) {
            if (bvhVarW2.i != null) {
                bvh.V(bvhVarW2, z, 6);
                return;
            } else {
                bvh.X(bvhVarW2, z, 6);
                return;
            }
        }
        if (i != 2) {
            k530.f("Intrinsics isn't used by the parent");
        } else if (bvhVarW2.i != null) {
            bvhVarW2.U(z);
        } else {
            bvhVarW2.W(z);
        }
    }

    @Override // defpackage.znk
    public final int M(int i) {
        U0();
        ekj ekjVarG1 = this.g.a().g1();
        ekjVarG1.getClass();
        return ekjVarG1.M(i);
    }

    public final void M0() {
        this.y = true;
    }

    public final boolean N0() {
        return this.s != gkj.IsNotPlaced;
    }

    public final void Q0(boolean z) {
        if (z && F0()) {
            return;
        }
        if (z || F0()) {
            this.s = gkj.IsNotPlaced;
            cil cilVarA = this.g.a.A();
            Object[] objArr = cilVarA.b;
            int i = cilVarA.d;
            for (int i2 = 0; i2 < i; i2++) {
                jkj jkjVar = ((bvh) objArr[i2]).H.q;
                jkjVar.getClass();
                jkjVar.Q0(true);
            }
        }
    }

    public final void R0() {
        gkj gkjVar = this.s;
        fvh fvhVar = this.g;
        boolean z = fvhVar.c;
        bvh bvhVar = fvhVar.a;
        if (z) {
            this.s = gkj.IsPlacedInApproach;
        } else {
            this.s = gkj.IsPlacedInLookahead;
        }
        if (gkjVar != gkj.IsPlacedInLookahead && fvhVar.e) {
            bvh.V(bvhVar, true, 6);
        }
        cil cilVarA = bvhVar.A();
        Object[] objArr = cilVarA.b;
        int i = cilVarA.d;
        for (int i2 = 0; i2 < i; i2++) {
            bvh bvhVar2 = (bvh) objArr[i2];
            jkj jkjVar = bvhVar2.H.q;
            if (jkjVar == null) {
                k530.l("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
                return;
            }
            if (jkjVar.j != Integer.MAX_VALUE) {
                jkjVar.R0();
                bvh.Y(bvhVar2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    @Override // defpackage.znk
    public final jdq S(long j) {
        zuh zuhVar;
        zuh zuhVar2;
        fvh fvhVar = this.g;
        bvh bvhVar = fvhVar.a;
        bvh bvhVar2 = fvhVar.a;
        bvh bvhVarW = bvhVar.w();
        if ((bvhVarW != null ? bvhVarW.H.d : null) == xuh.LookaheadMeasuring) {
            fvhVar.b = false;
        } else {
            bvh bvhVarW2 = bvhVar2.w();
            if ((bvhVarW2 != null ? bvhVarW2.H.d : null) == xuh.LookaheadLayingOut) {
                fvhVar.b = false;
            }
        }
        bvh bvhVarW3 = bvhVar2.w();
        if (bvhVarW3 != null) {
            fvh fvhVar2 = bvhVarW3.H;
            zuh zuhVar3 = this.k;
            zuhVar = zuh.NotUsed;
            if (zuhVar3 != zuhVar && !bvhVar2.F) {
                gmg.b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int i = hkj.a[fvhVar2.d.ordinal()];
            if (i == 1 || i == 2) {
                zuhVar2 = zuh.InMeasureBlock;
            } else {
                if (i != 3 && i != 4) {
                    bwm.w(fvhVar2.d, "Measurable could be only measured from the parent's measure or layout block. Parents state is ");
                    return null;
                }
                zuhVar2 = zuh.InLayoutBlock;
            }
            this.k = zuhVar2;
        } else {
            zuhVar = zuh.NotUsed;
            this.k = zuhVar;
        }
        if (bvhVar2.D == zuhVar) {
            bvhVar2.d();
        }
        Z0(j);
        return this;
    }

    public final void S0() {
        fvh fvhVar = this.g;
        if (fvhVar.o > 0) {
            cil cilVarA = fvhVar.a.A();
            Object[] objArr = cilVarA.b;
            int i = cilVarA.d;
            for (int i2 = 0; i2 < i; i2++) {
                bvh bvhVar = (bvh) objArr[i2];
                fvh fvhVar2 = bvhVar.H;
                if ((fvhVar2.m || fvhVar2.n) && !fvhVar2.f) {
                    bvhVar.U(false);
                }
                jkj jkjVar = fvhVar2.q;
                if (jkjVar != null) {
                    jkjVar.S0();
                }
            }
        }
    }

    public final void T0() {
        this.s = gkj.IsPlacedInLookahead;
    }

    public final void U0() {
        zuh zuhVar;
        fvh fvhVar = this.g;
        bvh.V(fvhVar.a, false, 7);
        bvh bvhVar = fvhVar.a;
        bvh bvhVarW = bvhVar.w();
        if (bvhVarW == null || bvhVar.D != zuh.NotUsed) {
            return;
        }
        int i = hkj.a[bvhVarW.H.d.ordinal()];
        if (i != 2) {
            zuhVar = i != 3 ? bvhVarW.D : zuh.InLayoutBlock;
        } else {
            zuhVar = zuh.InMeasureBlock;
        }
        bvhVar.D = zuhVar;
    }

    public final void V0() {
        this.j = Integer.MAX_VALUE;
        this.i = Integer.MAX_VALUE;
        this.s = gkj.IsNotPlaced;
    }

    public final void W0() {
        xuh xuhVar;
        this.D = true;
        fvh fvhVar = this.g;
        bvh bvhVarW = fvhVar.a.w();
        gkj gkjVar = this.s;
        if ((gkjVar != gkj.IsPlacedInLookahead && !fvhVar.c) || (gkjVar != gkj.IsPlacedInApproach && fvhVar.c)) {
            R0();
            if (this.h && bvhVarW != null) {
                bvhVarW.U(false);
            }
        }
        if (bvhVarW != null) {
            fvh fvhVar2 = bvhVarW.H;
            if (!this.h && ((xuhVar = fvhVar2.d) == xuh.LayingOut || xuhVar == xuh.LookaheadLayingOut)) {
                if (this.j != Integer.MAX_VALUE) {
                    gmg.b("Place was called on a node which was placed already");
                }
                int i = fvhVar2.h;
                this.j = i;
                fvhVar2.h = i + 1;
            }
        } else {
            this.j = 0;
        }
        v();
    }

    @Override // defpackage.gz
    public final void X() {
        bvh.V(this.g.a, false, 7);
    }

    public final void X0(long j) {
        xuh xuhVar = xuh.LookaheadMeasuring;
        fvh fvhVar = this.g;
        fvhVar.d = xuhVar;
        fvhVar.e = false;
        this.A = j;
        bvh bvhVar = fvhVar.a;
        cro snapshotObserver = ((a41) evh.a(bvhVar)).getSnapshotObserver();
        snapshotObserver.getClass();
        snapshotObserver.a.d(bvhVar, ja1.K, this.B);
        fvhVar.f = true;
        fvhVar.g = true;
        boolean zK = j740.K(bvhVar);
        lok lokVar = fvhVar.p;
        if (zK) {
            lokVar.U0();
        } else {
            lokVar.w = true;
        }
        fvhVar.d = xuh.Idle;
    }

    public final void Y0(long j, m4f m4fVar, Function1 function1) {
        fvh fvhVar = this.g;
        bvh bvhVar = fvhVar.a;
        bvh bvhVar2 = fvhVar.a;
        try {
            bvh bvhVarW = bvhVar.w();
            xuh xuhVar = bvhVarW != null ? bvhVarW.H.d : null;
            xuh xuhVar2 = xuh.LookaheadLayingOut;
            if (xuhVar == xuhVar2) {
                fvhVar.c = false;
            }
            if (bvhVar2.R) {
                gmg.a("place is called on a deactivated node");
            }
            fvhVar.d = xuhVar2;
            this.m = true;
            this.D = false;
            if (!mug.b(j, this.p)) {
                if (fvhVar.n || fvhVar.m) {
                    fvhVar.f = true;
                }
                S0();
            }
            Owner ownerA = evh.a(bvhVar2);
            this.p = j;
            if (fvhVar.f || !N0()) {
                fvhVar.g(false);
                this.t.g = false;
                cro snapshotObserver = ((a41) ownerA).getSnapshotObserver();
                ikj ikjVar = this.C;
                snapshotObserver.getClass();
                snapshotObserver.a.d(bvhVar2, ja1.I, ikjVar);
            } else {
                ekj ekjVarG1 = fvhVar.a().g1();
                ekjVarG1.getClass();
                ekjVarG1.Y0(mug.d(j, ekjVarG1.f));
                W0();
            }
            this.q = function1;
            this.r = m4fVar;
            fvhVar.d = xuh.Idle;
            Unit unit = Unit.a;
        } catch (Throwable th) {
            bvhVar.a0(th);
            throw null;
        }
    }

    @Override // defpackage.jdq
    public final int Z(az azVar) {
        fvh fvhVar = this.g;
        bvh bvhVarW = fvhVar.a.w();
        xuh xuhVar = bvhVarW != null ? bvhVarW.H.d : null;
        xuh xuhVar2 = xuh.LookaheadMeasuring;
        yjj yjjVar = this.t;
        if (xuhVar == xuhVar2) {
            yjjVar.c = true;
        } else {
            bvh bvhVarW2 = fvhVar.a.w();
            if ((bvhVarW2 != null ? bvhVarW2.H.d : null) == xuh.LookaheadLayingOut) {
                yjjVar.d = true;
            }
        }
        this.l = true;
        ekj ekjVarG1 = fvhVar.a().g1();
        ekjVarG1.getClass();
        int iZ = ekjVarG1.Z(azVar);
        this.l = false;
        return iZ;
    }

    public final boolean Z0(long j) {
        fvh fvhVar = this.g;
        bvh bvhVar = fvhVar.a;
        bvh bvhVar2 = fvhVar.a;
        try {
            if (bvhVar.R) {
                gmg.a("measure is called on a deactivated node");
            }
            bvh bvhVarW = bvhVar2.w();
            bvhVar2.F = bvhVar2.F || (bvhVarW != null && bvhVarW.F);
            if (!bvhVar2.H.e) {
                b96 b96Var = this.o;
                if (b96Var == null ? false : b96.b(b96Var.a, j)) {
                    Owner owner = bvhVar2.o;
                    if (owner != null) {
                        ((a41) owner).j(bvhVar2, true);
                    }
                    bvhVar2.Z();
                    return false;
                }
            }
            this.o = new b96(j);
            n0(j);
            this.t.f = false;
            cil cilVarA = bvhVar2.A();
            Object[] objArr = cilVarA.b;
            int i = cilVarA.d;
            for (int i2 = 0; i2 < i; i2++) {
                jkj jkjVar = ((bvh) objArr[i2]).H.q;
                jkjVar.getClass();
                jkjVar.t.c = false;
                Unit unit = Unit.a;
            }
            long j2 = this.n ? this.d : -9223372034707292160L;
            this.n = true;
            ekj ekjVarG1 = fvhVar.a().g1();
            if (ekjVarG1 == null) {
                gmg.b("Lookahead result from lookaheadRemeasure cannot be null");
            }
            jkj jkjVar2 = fvhVar.q;
            if (jkjVar2 != null) {
                jkjVar2.X0(j);
            }
            m0((((long) ekjVarG1.b) << 32) | (((long) ekjVarG1.c) & 4294967295L));
            return (((int) (j2 >> 32)) == ekjVarG1.b && ((int) (j2 & 4294967295L)) == ekjVarG1.c) ? false : true;
        } catch (Throwable th) {
            bvhVar.a0(th);
            throw null;
        }
    }

    @Override // defpackage.gz
    public final fz a() {
        return this.t;
    }

    @Override // defpackage.jdq
    public final int a0() {
        ekj ekjVarG1 = this.g.a().g1();
        ekjVarG1.getClass();
        return ekjVarG1.a0();
    }

    public final void a1() {
        bvh bvhVarW;
        try {
            this.h = true;
            if (!this.m) {
                gmg.b("replace() called on item that was not placed");
            }
            this.D = false;
            boolean zN0 = N0();
            Y0(this.p, this.r, this.q);
            if (zN0 && !this.D && (bvhVarW = this.g.a.w()) != null) {
                bvhVarW.U(false);
            }
        } finally {
            this.h = false;
        }
    }

    @Override // defpackage.jdq
    public final int b0() {
        ekj ekjVarG1 = this.g.a().g1();
        ekjVarG1.getClass();
        return ekjVarG1.b0();
    }

    public final void b1() {
        this.v = true;
    }

    @Override // defpackage.znk
    public final int c(int i) {
        U0();
        ekj ekjVarG1 = this.g.a().g1();
        ekjVarG1.getClass();
        return ekjVarG1.c(i);
    }

    public final void c1(zuh zuhVar) {
        this.k = zuhVar;
    }

    @Override // defpackage.gz
    public final gz d() {
        fvh fvhVar;
        bvh bvhVarW = this.g.a.w();
        if (bvhVarW == null || (fvhVar = bvhVarW.H) == null) {
            return null;
        }
        return fvhVar.q;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final boolean d1() {
        Object obj = this.z;
        fvh fvhVar = this.g;
        if (obj == null) {
            ekj ekjVarG1 = fvhVar.a().g1();
            ekjVarG1.getClass();
            if (ekjVarG1.p.r() != null) {
                if (this.y) {
                    this.y = false;
                    ekj ekjVarG2 = fvhVar.a().g1();
                    ekjVarG2.getClass();
                    this.z = ekjVarG2.p.r();
                    return true;
                }
            }
        } else if (this.y) {
            this.y = false;
            ekj ekjVarG3 = fvhVar.a().g1();
            ekjVarG3.getClass();
            this.z = ekjVarG3.p.r();
            return true;
        }
        return false;
    }

    @Override // defpackage.jdq
    public final void h0(long j, float f, m4f m4fVar) {
        Y0(j, m4fVar, null);
    }

    @Override // defpackage.gz
    public final void i(gp gpVar) {
        cil cilVarA = this.g.a.A();
        Object[] objArr = cilVarA.b;
        int i = cilVarA.d;
        for (int i2 = 0; i2 < i; i2++) {
            jkj jkjVar = ((bvh) objArr[i2]).H.q;
            jkjVar.getClass();
            gpVar.invoke(jkjVar);
        }
    }

    @Override // defpackage.jdq
    public final void i0(long j, float f, Function1 function1) {
        Y0(j, null, function1);
    }

    @Override // defpackage.jdq, defpackage.znk
    public final Object r() {
        return this.z;
    }

    @Override // defpackage.gz
    public final void requestLayout() {
        this.g.a.U(false);
    }

    @Override // defpackage.obl
    public final void s(boolean z) {
        ekj ekjVarG1;
        fvh fvhVar = this.g;
        ekj ekjVarG2 = fvhVar.a().g1();
        if (Boolean.valueOf(z).equals(ekjVarG2 != null ? Boolean.valueOf(ekjVarG2.j) : null) || (ekjVarG1 = fvhVar.a().g1()) == null) {
            return;
        }
        ekjVarG1.j = z;
    }

    public final List s0() {
        fvh fvhVar = this.g;
        fvhVar.a.o();
        boolean z = this.v;
        cil cilVar = this.u;
        if (!z) {
            return cilVar.h();
        }
        bvh bvhVar = fvhVar.a;
        cil cilVarA = bvhVar.A();
        Object[] objArr = cilVarA.b;
        int i = cilVarA.d;
        for (int i2 = 0; i2 < i; i2++) {
            bvh bvhVar2 = (bvh) objArr[i2];
            if (cilVar.d <= i2) {
                jkj jkjVar = bvhVar2.H.q;
                jkjVar.getClass();
                cilVar.c(jkjVar);
            } else {
                jkj jkjVar2 = bvhVar2.H.q;
                jkjVar2.getClass();
                Object[] objArr2 = cilVar.b;
                Object obj = objArr2[i2];
                objArr2[i2] = jkjVar2;
            }
        }
        cilVar.p(((ail) bvhVar.o()).b.d, cilVar.d);
        this.v = false;
        return cilVar.h();
    }

    @Override // defpackage.gz
    public final void v() {
        this.w = true;
        yjj yjjVar = this.t;
        yjjVar.i();
        fvh fvhVar = this.g;
        boolean z = fvhVar.f;
        bvh bvhVar = fvhVar.a;
        if (z) {
            cil cilVarA = bvhVar.A();
            Object[] objArr = cilVarA.b;
            int i = cilVarA.d;
            for (int i2 = 0; i2 < i; i2++) {
                bvh bvhVar2 = (bvh) objArr[i2];
                fvh fvhVar2 = bvhVar2.H;
                if (fvhVar2.e && bvhVar2.t() == zuh.InMeasureBlock) {
                    jkj jkjVar = fvhVar2.q;
                    jkjVar.getClass();
                    jkj jkjVar2 = fvhVar2.q;
                    b96 b96VarV0 = jkjVar2 != null ? jkjVar2.v0() : null;
                    b96VarV0.getClass();
                    if (jkjVar.Z0(b96VarV0.a)) {
                        bvh.V(bvhVar, false, 7);
                    }
                }
            }
        }
        rmg rmgVar = D().U;
        rmgVar.getClass();
        if (fvhVar.g || (!this.l && !rmgVar.l && fvhVar.f)) {
            fvhVar.f = false;
            xuh xuhVar = fvhVar.d;
            fvhVar.d = xuh.LookaheadLayingOut;
            fvhVar.h(false);
            cro snapshotObserver = ((a41) evh.a(bvhVar)).getSnapshotObserver();
            snapshotObserver.getClass();
            snapshotObserver.a.d(bvhVar, ja1.J, this.x);
            fvhVar.d = xuhVar;
            if (fvhVar.m && rmgVar.l) {
                requestLayout();
            }
            fvhVar.g = false;
        }
        if (yjjVar.d) {
            yjjVar.e = true;
        }
        if (yjjVar.b && yjjVar.f()) {
            yjjVar.h();
        }
        this.w = false;
    }

    public final b96 v0() {
        return this.o;
    }

    public final boolean y0() {
        return this.w;
    }
}
