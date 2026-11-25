package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pq00 extends wpw {
    public final wpw e;
    public final boolean f;
    public final boolean g;
    public Function1 h;
    public final long i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pq00(wpw wpwVar, Function1 function1, boolean z, boolean z2) {
        Function1 function1E;
        super(0L, bqw.f);
        ftu ftuVar = cqw.a;
        this.e = wpwVar;
        this.f = z;
        this.g = z2;
        this.h = cqw.i(function1, (wpwVar == null || (function1E = wpwVar.e()) == null) ? cqw.j.e : function1E, z);
        this.i = zfj.F();
    }

    @Override // defpackage.wpw
    public final void c() {
        wpw wpwVar;
        this.c = true;
        if (!this.g || (wpwVar = this.e) == null) {
            return;
        }
        wpwVar.c();
    }

    @Override // defpackage.wpw
    public final bqw d() {
        return v().d();
    }

    @Override // defpackage.wpw
    public final Function1 e() {
        return this.h;
    }

    @Override // defpackage.wpw
    public final boolean f() {
        return v().f();
    }

    @Override // defpackage.wpw
    public final long g() {
        return v().g();
    }

    @Override // defpackage.wpw
    public final Function1 i() {
        return null;
    }

    @Override // defpackage.wpw
    public final void k() {
        psg.e0();
        throw null;
    }

    @Override // defpackage.wpw
    public final void l() {
        psg.e0();
        throw null;
    }

    @Override // defpackage.wpw
    public final void m() {
        v().m();
    }

    @Override // defpackage.wpw
    public final void n(k6x k6xVar) {
        v().n(k6xVar);
    }

    @Override // defpackage.wpw
    public final wpw u(Function1 function1) {
        Function1 function1I = cqw.i(function1, this.h, true);
        return !this.f ? cqw.e(v().u(null), function1I, true) : v().u(function1I);
    }

    public final wpw v() {
        wpw wpwVar = this.e;
        return wpwVar == null ? cqw.j : wpwVar;
    }
}
