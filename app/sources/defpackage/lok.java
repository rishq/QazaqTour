package defpackage;

import androidx.compose.ui.node.Owner;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lok extends jdq implements znk, gz, obl {
    public boolean C;
    public float G;
    public boolean H;
    public Function1 I;
    public m4f J;
    public float L;
    public boolean N;
    public final fvh g;
    public boolean h;
    public boolean k;
    public boolean l;
    public boolean n;
    public Function1 p;
    public m4f q;
    public float r;
    public Object t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public int i = Integer.MAX_VALUE;
    public int j = Integer.MAX_VALUE;
    public zuh m = zuh.NotUsed;
    public long o = 0;
    public boolean s = true;
    public final cvh z = new cvh(this);
    public final cil A = new cil(new lok[16]);
    public boolean B = true;
    public long D = e96.b(0, 0, 0, 0, 15);
    public final kok E = new kok(this, 1);
    public final kok F = new kok(this, 0);
    public long K = 0;
    public final kok M = new kok(this, 2);

    public lok(fvh fvhVar) {
        this.g = fvhVar;
    }

    public final boolean A0() {
        return this.C;
    }

    @Override // defpackage.znk
    public final int B(int i) {
        fvh fvhVar = this.g;
        if (!j740.K(fvhVar.a)) {
            Y0();
            return fvhVar.a().B(i);
        }
        jkj jkjVar = fvhVar.q;
        jkjVar.getClass();
        return jkjVar.B(i);
    }

    @Override // defpackage.gz
    public final smg D() {
        return (smg) this.g.a.G.d;
    }

    public final boolean F0() {
        return this.x;
    }

    @Override // defpackage.znk
    public final int G(int i) {
        fvh fvhVar = this.g;
        if (!j740.K(fvhVar.a)) {
            Y0();
            return fvhVar.a().G(i);
        }
        jkj jkjVar = fvhVar.q;
        jkjVar.getClass();
        return jkjVar.G(i);
    }

    @Override // defpackage.gz
    public final int J() {
        return this.j;
    }

    public final boolean K0() {
        return this.w;
    }

    @Override // defpackage.znk
    public final int M(int i) {
        fvh fvhVar = this.g;
        if (!j740.K(fvhVar.a)) {
            Y0();
            return fvhVar.a().M(i);
        }
        jkj jkjVar = fvhVar.q;
        jkjVar.getClass();
        return jkjVar.M(i);
    }

    public final zuh M0() {
        return this.m;
    }

    public final float N0() {
        return this.G;
    }

    public final void Q0(boolean z) {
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
        int i = jok.b[zuhVar.ordinal()];
        if (i == 1) {
            bvh.X(bvhVarW2, z, 6);
        } else if (i == 2) {
            bvhVarW2.W(z);
        } else {
            k530.f("Intrinsics isn't used by the parent");
        }
    }

    public final void R0() {
        this.s = true;
    }

    @Override // defpackage.znk
    public final jdq S(long j) {
        zuh zuhVar;
        fvh fvhVar = this.g;
        bvh bvhVar = fvhVar.a;
        bvh bvhVar2 = fvhVar.a;
        zuh zuhVar2 = bvhVar.D;
        zuh zuhVar3 = zuh.NotUsed;
        if (zuhVar2 == zuhVar3) {
            bvhVar.d();
        }
        if (j740.K(bvhVar2)) {
            jkj jkjVar = fvhVar.q;
            jkjVar.getClass();
            jkjVar.k = zuhVar3;
            jkjVar.S(j);
        }
        bvh bvhVarW = bvhVar2.w();
        if (bvhVarW != null) {
            fvh fvhVar2 = bvhVarW.H;
            if (this.m != zuhVar3 && !bvhVar2.F) {
                gmg.b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int i = jok.a[fvhVar2.d.ordinal()];
            if (i == 1) {
                zuhVar = zuh.InMeasureBlock;
            } else {
                if (i != 2) {
                    bwm.w(fvhVar2.d, "Measurable could be only measured from the parent's measure or layout block. Parents state is ");
                    return null;
                }
                zuhVar = zuh.InLayoutBlock;
            }
            this.m = zuhVar;
        } else {
            this.m = zuhVar3;
        }
        d1(j);
        return this;
    }

    public final boolean S0() {
        return this.u;
    }

    public final boolean T0() {
        return this.v;
    }

    public final void U0() {
        this.x = true;
        this.y = true;
    }

    public final void V0() {
        this.w = true;
    }

    public final void W0() {
        boolean z = this.u;
        this.u = true;
        fvh fvhVar = this.g;
        bvh bvhVar = fvhVar.a;
        xs2 xs2Var = bvhVar.G;
        if (!z) {
            ((smg) xs2Var.d).t1();
            ((a41) evh.a(bvhVar)).getRectManager().g(fvhVar.a);
            if (bvhVar.r()) {
                bvh.X(bvhVar, true, 6);
            } else if (bvhVar.H.e) {
                bvh.V(bvhVar, true, 6);
            }
        }
        w4n w4nVar = ((smg) xs2Var.d).q;
        for (w4n w4nVar2 = (w4n) xs2Var.e; !Intrinsics.f(w4nVar2, w4nVar) && w4nVar2 != null; w4nVar2 = w4nVar2.q) {
            if (w4nVar2.L) {
                w4nVar2.p1();
            }
        }
        cil cilVarA = bvhVar.A();
        Object[] objArr = cilVarA.b;
        int i = cilVarA.d;
        for (int i2 = 0; i2 < i; i2++) {
            bvh bvhVar2 = (bvh) objArr[i2];
            if (bvhVar2.x() != Integer.MAX_VALUE) {
                bvhVar2.H.p.W0();
                bvh.Y(bvhVar2);
            }
        }
    }

    @Override // defpackage.gz
    public final void X() {
        bvh.X(this.g.a, false, 7);
    }

    public final void X0() {
        if (this.u) {
            this.u = false;
            fvh fvhVar = this.g;
            bvh bvhVar = fvhVar.a;
            bvh bvhVar2 = fvhVar.a;
            ((a41) evh.a(bvhVar)).getRectManager().h(bvhVar2);
            xs2 xs2Var = bvhVar2.G;
            w4n w4nVar = ((smg) xs2Var.d).q;
            for (w4n w4nVar2 = (w4n) xs2Var.e; !Intrinsics.f(w4nVar2, w4nVar) && w4nVar2 != null; w4nVar2 = w4nVar2.q) {
                w4nVar2.v1();
                w4nVar2.A1();
            }
            cil cilVarA = bvhVar2.A();
            Object[] objArr = cilVarA.b;
            int i = cilVarA.d;
            for (int i2 = 0; i2 < i; i2++) {
                ((bvh) objArr[i2]).H.p.X0();
            }
        }
    }

    public final void Y0() {
        zuh zuhVar;
        fvh fvhVar = this.g;
        bvh.X(fvhVar.a, false, 7);
        bvh bvhVar = fvhVar.a;
        bvh bvhVarW = bvhVar.w();
        if (bvhVarW == null || bvhVar.D != zuh.NotUsed) {
            return;
        }
        int i = jok.a[bvhVarW.H.d.ordinal()];
        if (i != 1) {
            zuhVar = i != 2 ? bvhVarW.D : zuh.InLayoutBlock;
        } else {
            zuhVar = zuh.InMeasureBlock;
        }
        bvhVar.D = zuhVar;
    }

    @Override // defpackage.jdq
    public final int Z(az azVar) {
        fvh fvhVar = this.g;
        bvh bvhVarW = fvhVar.a.w();
        xuh xuhVar = bvhVarW != null ? bvhVarW.H.d : null;
        xuh xuhVar2 = xuh.Measuring;
        cvh cvhVar = this.z;
        if (xuhVar == xuhVar2) {
            cvhVar.c = true;
        } else {
            bvh bvhVarW2 = fvhVar.a.w();
            if ((bvhVarW2 != null ? bvhVarW2.H.d : null) == xuh.LayingOut) {
                cvhVar.d = true;
            }
        }
        this.n = true;
        int iZ = fvhVar.a().Z(azVar);
        this.n = false;
        return iZ;
    }

    public final void Z0() {
        this.j = Integer.MAX_VALUE;
        this.i = Integer.MAX_VALUE;
        this.u = false;
    }

    @Override // defpackage.gz
    public final fz a() {
        return this.z;
    }

    @Override // defpackage.jdq
    public final int a0() {
        return this.g.a().a0();
    }

    public final void a1() {
        this.H = true;
        fvh fvhVar = this.g;
        bvh bvhVarW = fvhVar.a.w();
        float f = D().B;
        bvh bvhVar = fvhVar.a;
        xs2 xs2Var = bvhVar.G;
        w4n w4nVar = (w4n) xs2Var.e;
        smg smgVar = (smg) xs2Var.d;
        while (w4nVar != smgVar) {
            w4nVar.getClass();
            uuh uuhVar = (uuh) w4nVar;
            f += uuhVar.B;
            w4nVar = uuhVar.q;
        }
        if (f != this.G) {
            this.G = f;
            if (bvhVarW != null) {
                bvhVarW.P();
            }
            if (bvhVarW != null) {
                bvhVarW.D();
            }
        }
        if (!D().l) {
            boolean z = this.u;
            if (!z || this.z.e()) {
                W0();
            }
            if (z) {
                ((smg) bvhVar.G.d).t1();
            } else {
                if (bvhVarW != null) {
                    bvhVarW.D();
                }
                if (this.h && bvhVarW != null) {
                    bvhVarW.W(false);
                }
            }
        }
        if (bvhVarW != null) {
            fvh fvhVar2 = bvhVarW.H;
            if (!this.h && fvhVar2.d == xuh.LayingOut) {
                if (this.j != Integer.MAX_VALUE) {
                    gmg.b("Place was called on a node which was placed already");
                }
                int i = fvhVar2.i;
                this.j = i;
                fvhVar2.i = i + 1;
            }
        } else {
            this.j = 0;
        }
        v();
    }

    @Override // defpackage.jdq
    public final int b0() {
        return this.g.a().b0();
    }

    public final void b1(long j, float f, Function1 function1, m4f m4fVar) {
        fvh fvhVar = this.g;
        bvh bvhVar = fvhVar.a;
        bvh bvhVar2 = fvhVar.a;
        if (bvhVar.R) {
            gmg.a("place is called on a deactivated node");
        }
        fvhVar.d = xuh.LayingOut;
        this.o = j;
        this.r = f;
        this.p = function1;
        this.q = m4fVar;
        this.H = false;
        Owner ownerA = evh.a(bvhVar2);
        if (this.x || !this.u) {
            this.z.g = false;
            fvhVar.e(false);
            this.I = function1;
            this.K = j;
            this.L = f;
            this.J = m4fVar;
            cro snapshotObserver = ((a41) ownerA).getSnapshotObserver();
            snapshotObserver.getClass();
            snapshotObserver.a.d(bvhVar2, ja1.H, this.M);
        } else {
            w4n w4nVarA = fvhVar.a();
            w4nVarA.y1(mug.d(j, w4nVarA.f), f, function1, m4fVar);
            a1();
        }
        fvhVar.d = xuh.Idle;
        if (fvhVar.a().l && (fvhVar.k || fvhVar.j)) {
            requestLayout();
        }
        this.l = true;
    }

    @Override // defpackage.znk
    public final int c(int i) {
        fvh fvhVar = this.g;
        if (!j740.K(fvhVar.a)) {
            Y0();
            return fvhVar.a().c(i);
        }
        jkj jkjVar = fvhVar.q;
        jkjVar.getClass();
        return jkjVar.c(i);
    }

    public final void c1(long j, float f, Function1 function1, m4f m4fVar) {
        fvh fvhVar = this.g;
        bvh bvhVar = fvhVar.a;
        bvh bvhVar2 = fvhVar.a;
        try {
            this.v = true;
            if (!mug.b(j, this.o) || function1 != this.p || this.N) {
                if (fvhVar.k || fvhVar.j || this.N) {
                    this.x = true;
                    this.N = false;
                }
            }
            jkj jkjVar = fvhVar.q;
            if (jkjVar != null) {
                fvh fvhVar2 = jkjVar.g;
                if (jkjVar.s == gkj.IsNotPlaced && !j740.K(fvhVar2.a)) {
                    fvhVar2.c = true;
                }
            }
            jkj jkjVar2 = fvhVar.q;
            if (jkjVar2 != null && jkjVar2.F0()) {
                w4n w4nVar = fvhVar.a().r;
                idq placementScope = w4nVar != null ? w4nVar.m : ((a41) evh.a(bvhVar2)).getPlacementScope();
                jkj jkjVar3 = fvhVar.q;
                jkjVar3.getClass();
                bvh bvhVarW = bvhVar2.w();
                if (bvhVarW != null) {
                    bvhVarW.H.h = 0;
                }
                jkjVar3.j = Integer.MAX_VALUE;
                placementScope.h(jkjVar3, (int) (j >> 32), (int) (4294967295L & j), 0.0f);
            }
            jkj jkjVar4 = fvhVar.q;
            if (jkjVar4 != null && !jkjVar4.m) {
                gmg.b("Error: Placement happened before lookahead.");
            }
            b1(j, f, function1, m4fVar);
            Unit unit = Unit.a;
        } catch (Throwable th) {
            bvhVar.a0(th);
            throw null;
        }
    }

    @Override // defpackage.gz
    public final gz d() {
        fvh fvhVar;
        bvh bvhVarW = this.g.a.w();
        if (bvhVarW == null || (fvhVar = bvhVarW.H) == null) {
            return null;
        }
        return fvhVar.p;
    }

    public final boolean d1(long j) {
        fvh fvhVar = this.g;
        bvh bvhVar = fvhVar.a;
        bvh bvhVar2 = fvhVar.a;
        try {
            if (bvhVar.R) {
                gmg.a("measure is called on a deactivated node");
            }
            Owner ownerA = evh.a(bvhVar2);
            bvh bvhVarW = bvhVar2.w();
            boolean z = true;
            bvhVar2.F = bvhVar2.F || (bvhVarW != null && bvhVarW.F);
            if (!bvhVar2.r() && b96.b(this.e, j)) {
                ((a41) ownerA).j(bvhVar2, false);
                bvhVar2.Z();
                return false;
            }
            this.z.f = false;
            cil cilVarA = bvhVar2.A();
            Object[] objArr = cilVarA.b;
            int i = cilVarA.d;
            for (int i2 = 0; i2 < i; i2++) {
                ((bvh) objArr[i2]).H.p.z.c = false;
                Unit unit = Unit.a;
            }
            this.k = true;
            long j2 = fvhVar.a().d;
            n0(j);
            xuh xuhVar = fvhVar.d;
            xuh xuhVar2 = xuh.Idle;
            if (xuhVar != xuhVar2) {
                gmg.b("layout state is not idle before measure starts");
            }
            this.D = j;
            xuh xuhVar3 = xuh.Measuring;
            fvhVar.d = xuhVar3;
            this.w = false;
            cro snapshotObserver = ((a41) evh.a(bvhVar2)).getSnapshotObserver();
            kok kokVar = this.E;
            snapshotObserver.getClass();
            snapshotObserver.a.d(bvhVar2, ja1.L, kokVar);
            if (fvhVar.d == xuhVar3) {
                U0();
                fvhVar.d = xuhVar2;
            }
            if (uug.a(fvhVar.a().d, j2) && fvhVar.a().b == this.b && fvhVar.a().c == this.c) {
                z = false;
            }
            m0((((long) fvhVar.a().c) & 4294967295L) | (((long) fvhVar.a().b) << 32));
            return z;
        } catch (Throwable th) {
            bvhVar.a0(th);
            throw null;
        }
    }

    public final void e1() {
        lok lokVar;
        bvh bvhVarW;
        fvh fvhVar = this.g;
        try {
            this.h = true;
            if (!this.l) {
                gmg.b("replace called on unplaced item");
            }
            boolean z = this.u;
            lokVar = this;
            try {
                lokVar.b1(this.o, this.r, this.p, this.q);
                if (z && !lokVar.H && (bvhVarW = fvhVar.a.w()) != null) {
                    bvhVarW.W(false);
                }
                lokVar.h = false;
            } catch (Throwable th) {
                th = th;
                try {
                    fvhVar.a.a0(th);
                    throw null;
                } catch (Throwable th2) {
                    lokVar.h = false;
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            lokVar = this;
        }
    }

    public final void f1() {
        fvh fvhVar = this.g;
        bvh bvhVar = fvhVar.a;
        bvh bvhVar2 = fvhVar.a;
        if (!bvhVar.J() || fvhVar.l <= 0) {
            return;
        }
        fvh fvhVar2 = bvhVar2.H;
        if ((fvhVar2.j || fvhVar2.k) && !fvhVar2.p.x) {
            bvhVar2.W(false);
        }
        cil cilVarA = bvhVar2.A();
        Object[] objArr = cilVarA.b;
        int i = cilVarA.d;
        for (int i2 = 0; i2 < i; i2++) {
            ((bvh) objArr[i2]).H.p.f1();
        }
    }

    public final void g1() {
        this.B = true;
    }

    @Override // defpackage.jdq
    public final void h0(long j, float f, m4f m4fVar) {
        c1(j, f, null, m4fVar);
    }

    public final void h1(zuh zuhVar) {
        this.m = zuhVar;
    }

    @Override // defpackage.gz
    public final void i(gp gpVar) {
        cil cilVarA = this.g.a.A();
        Object[] objArr = cilVarA.b;
        int i = cilVarA.d;
        for (int i2 = 0; i2 < i; i2++) {
            gpVar.invoke(((bvh) objArr[i2]).H.p);
        }
    }

    @Override // defpackage.jdq
    public final void i0(long j, float f, Function1 function1) {
        c1(j, f, function1, null);
    }

    public final void i1() {
        this.u = true;
    }

    public final boolean j1() {
        Object obj = this.t;
        fvh fvhVar = this.g;
        if ((obj == null && fvhVar.a().r() == null) || !this.s) {
            return false;
        }
        this.s = false;
        this.t = fvhVar.a().r();
        return true;
    }

    @Override // defpackage.jdq, defpackage.znk
    public final Object r() {
        return this.t;
    }

    @Override // defpackage.gz
    public final void requestLayout() {
        this.g.a.W(false);
    }

    @Override // defpackage.obl
    public final void s(boolean z) {
        fvh fvhVar = this.g;
        if (z != fvhVar.a().j) {
            fvhVar.a().j = z;
            this.N = true;
        }
    }

    public final HashMap s0() {
        boolean z = this.n;
        cvh cvhVar = this.z;
        if (!z) {
            if (this.g.d == xuh.Measuring) {
                cvhVar.f = true;
                if (cvhVar.b) {
                    U0();
                }
            } else {
                cvhVar.g = true;
            }
        }
        smg smgVarD = D();
        boolean z2 = smgVarD.l;
        smgVarD.l = true;
        v();
        smgVarD.l = z2;
        return cvhVar.i;
    }

    @Override // defpackage.gz
    public final void v() {
        this.C = true;
        cvh cvhVar = this.z;
        cvhVar.i();
        boolean z = this.x;
        fvh fvhVar = this.g;
        if (z) {
            cil cilVarA = fvhVar.a.A();
            Object[] objArr = cilVarA.b;
            int i = cilVarA.d;
            for (int i2 = 0; i2 < i; i2++) {
                bvh bvhVar = (bvh) objArr[i2];
                if (bvhVar.r() && bvhVar.s() == zuh.InMeasureBlock && bvh.R(bvhVar)) {
                    bvh.X(fvhVar.a, false, 7);
                }
            }
        }
        if (this.y || (!this.n && !D().l && this.x)) {
            this.x = false;
            xuh xuhVar = fvhVar.d;
            fvhVar.d = xuh.LayingOut;
            fvhVar.f(false);
            bvh bvhVar2 = fvhVar.a;
            cro snapshotObserver = ((a41) evh.a(bvhVar2)).getSnapshotObserver();
            snapshotObserver.getClass();
            snapshotObserver.a.d(bvhVar2, ja1.G, this.F);
            fvhVar.d = xuhVar;
            this.y = false;
        }
        if (cvhVar.d) {
            cvhVar.e = true;
        }
        if (cvhVar.b && cvhVar.f()) {
            cvhVar.h();
        }
        this.C = false;
    }

    public final List v0() {
        fvh fvhVar = this.g;
        fvhVar.a.j0();
        boolean z = this.B;
        cil cilVar = this.A;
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
                cilVar.c(bvhVar2.H.p);
            } else {
                lok lokVar = bvhVar2.H.p;
                Object[] objArr2 = cilVar.b;
                Object obj = objArr2[i2];
                objArr2[i2] = lokVar;
            }
        }
        cilVar.p(((ail) bvhVar.o()).b.d, cilVar.d);
        this.B = false;
        return cilVar.h();
    }

    public final b96 y0() {
        if (this.k) {
            return new b96(this.e);
        }
        return null;
    }
}
