package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mnd extends du8 implements zhv, w0f, fm5, ozn, fr00 {
    public static final pv5 x = new pv5(false);
    public lgl r;
    public final Function1 s;
    public xld t;
    public uzh u;
    public w4n v;
    public final gnd w;

    public mnd(lgl lglVar, int i, z0 z0Var) {
        this.r = lglVar;
        this.s = z0Var;
        gnd gndVar = new gnd(i, new jv1(this), 10);
        c1(gndVar);
        this.w = gndVar;
    }

    @Override // defpackage.w0f
    public final void J(w4n w4nVar) {
        this.v = w4nVar;
        if (this.w.h1().isFocused()) {
            boolean z = w4nVar.i1().o;
            hw5 hw5Var = nnd.p;
            if (!z) {
                if (this.o) {
                    gr00.a(this, hw5Var);
                }
            } else {
                w4n w4nVar2 = this.v;
                if (w4nVar2 != null && w4nVar2.i1().o && this.o) {
                    gr00.a(this, hw5Var);
                }
            }
        }
    }

    @Override // defpackage.ozn
    public final void M() {
        els elsVar = new els();
        isg.N(this, new p2a(elsVar, this, (byte) 26));
        uzh uzhVar = (uzh) elsVar.b;
        if (this.w.h1().isFocused()) {
            uzh uzhVar2 = this.u;
            if (uzhVar2 != null) {
                uzhVar2.b();
            }
            if (uzhVar != null) {
                uzhVar.a();
            } else {
                uzhVar = null;
            }
            this.u = uzhVar;
        }
    }

    @Override // defpackage.n7l
    public final boolean R0() {
        return false;
    }

    @Override // defpackage.zhv
    public final void T(miv mivVar) {
        boolean zIsFocused = this.w.h1().isFocused();
        dgh[] dghVarArr = jiv.a;
        liv livVar = hiv.l;
        dgh dghVar = jiv.a[4];
        mivVar.d(livVar, Boolean.valueOf(zIsFocused));
        mivVar.d(vhv.w, new j7(null, new ijb(this)));
    }

    @Override // defpackage.n7l
    public final void W0() {
        uzh uzhVar = this.u;
        if (uzhVar != null) {
            uzhVar.b();
        }
        this.u = null;
    }

    public final void f1(lgl lglVar, fvg fvgVar) {
        if (!this.o) {
            lglVar.b(fvgVar);
            return;
        }
        m7h m7hVar = (m7h) ((mj6) Q0()).b.get(hct.j);
        ln1.f0(Q0(), null, null, new z1c((Object) lglVar, (Object) fvgVar, (Object) (m7hVar != null ? m7hVar.m(new b6a((Object) lglVar, (Object) fvgVar, (byte) 28)) : null), (Continuation) null, (byte) 10), 3);
    }

    public final void g1(lgl lglVar) {
        xld xldVar;
        if (Intrinsics.f(this.r, lglVar)) {
            return;
        }
        lgl lglVar2 = this.r;
        if (lglVar2 != null && (xldVar = this.t) != null) {
            lglVar2.b(new yld(xldVar));
        }
        this.t = null;
        this.r = lglVar;
    }

    @Override // defpackage.fr00
    public final Object i() {
        return x;
    }
}
