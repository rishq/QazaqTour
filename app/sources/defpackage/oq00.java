package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class oq00 extends shl {
    public final shl o;
    public final boolean p;
    public final boolean q;
    public Function1 r;
    public Function1 s;
    public final long t;

    /* JADX WARN: Illegal instructions before constructor call */
    public oq00(shl shlVar, Function1 function1, Function1 function2, boolean z, boolean z2) {
        Function1 function1I;
        Function1 function1Y;
        ftu ftuVar = cqw.a;
        super(0L, bqw.f, cqw.i(function1, (shlVar == null || (function1Y = shlVar.e()) == null) ? cqw.j.e : function1Y, z), cqw.j(function2, (shlVar == null || (function1I = shlVar.i()) == null) ? cqw.j.f : function1I));
        this.o = shlVar;
        this.p = z;
        this.q = z2;
        this.r = this.e;
        this.s = this.f;
        this.t = zfj.F();
    }

    @Override // defpackage.shl
    public final void B(ohl ohlVar) {
        psg.e0();
        throw null;
    }

    @Override // defpackage.shl
    public final shl C(Function1 function1, Function1 function2) {
        Function1 function1I = cqw.i(function1, this.r, true);
        Function1 function1J = cqw.j(function2, this.s);
        return !this.p ? new oq00(D().C(null, function1J), function1I, function1J, false, true) : D().C(function1I, function1J);
    }

    public final shl D() {
        shl shlVar = this.o;
        return shlVar == null ? cqw.j : shlVar;
    }

    @Override // defpackage.shl, defpackage.wpw
    public final void c() {
        shl shlVar;
        this.c = true;
        if (!this.q || (shlVar = this.o) == null) {
            return;
        }
        shlVar.c();
    }

    @Override // defpackage.wpw
    public final bqw d() {
        return D().d();
    }

    @Override // defpackage.shl, defpackage.wpw
    public final Function1 e() {
        return this.r;
    }

    @Override // defpackage.wpw
    public final boolean f() {
        return D().f();
    }

    @Override // defpackage.wpw
    public final long g() {
        return D().g();
    }

    @Override // defpackage.shl, defpackage.wpw
    public final int h() {
        return D().h();
    }

    @Override // defpackage.shl, defpackage.wpw
    public final Function1 i() {
        return this.s;
    }

    @Override // defpackage.shl, defpackage.wpw
    public final void k() {
        psg.e0();
        throw null;
    }

    @Override // defpackage.shl, defpackage.wpw
    public final void l() {
        psg.e0();
        throw null;
    }

    @Override // defpackage.shl, defpackage.wpw
    public final void m() {
        D().m();
    }

    @Override // defpackage.shl, defpackage.wpw
    public final void n(k6x k6xVar) {
        D().n(k6xVar);
    }

    @Override // defpackage.wpw
    public final void r(bqw bqwVar) {
        psg.e0();
        throw null;
    }

    @Override // defpackage.wpw
    public final void s(long j) {
        psg.e0();
        throw null;
    }

    @Override // defpackage.shl, defpackage.wpw
    public final void t(int i) {
        D().t(i);
    }

    @Override // defpackage.shl, defpackage.wpw
    public final wpw u(Function1 function1) {
        Function1 function1I = cqw.i(function1, this.r, true);
        return !this.p ? cqw.e(D().u(null), function1I, true) : D().u(function1I);
    }

    @Override // defpackage.shl
    public final cn3 w() {
        return D().w();
    }

    @Override // defpackage.shl
    public final ohl x() {
        return D().x();
    }

    @Override // defpackage.shl
    /* JADX INFO: renamed from: y */
    public final Function1 e() {
        return this.r;
    }
}
