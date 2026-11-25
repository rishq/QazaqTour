package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class skp extends bl20 implements s9e {
    public final spu c;
    public final qbe d;
    public final jae e;
    public final lce f;
    public final odp g;
    public final l18 h;
    public final g1s i;

    public skp(spu spuVar, qbe qbeVar, jae jaeVar, lce lceVar, odp odpVar, yif yifVar, l18 l18Var) {
        qbeVar.getClass();
        jaeVar.getClass();
        lceVar.getClass();
        odpVar.getClass();
        yifVar.getClass();
        l18Var.getClass();
        this.c = spuVar;
        this.d = qbeVar;
        this.e = jaeVar;
        this.f = lceVar;
        this.g = odpVar;
        this.h = l18Var;
        this.i = oo3.U(new nfd(qbeVar.c, ((zif) yifVar).a(hfe.b), new a21(this, (Continuation) null, (byte) 9)), a930.G(this), new t4x(5000L, Long.MAX_VALUE), null);
    }

    public final long B6() {
        spu spuVar = this.c;
        spuVar.getClass();
        Long l = (Long) spuVar.b.h("parkIdArg");
        if (l != null) {
            return l.longValue();
        }
        k530.f("Park id is required");
        return 0L;
    }

    @Override // defpackage.s9e
    public final ycd I2(zae zaeVar) {
        return nw4.r(this.e.a(new c8e(B6()), zaeVar), a930.G(this));
    }

    @Override // defpackage.s9e
    public final void T0(boolean z) {
        this.d.c(z);
    }

    @Override // defpackage.s9e
    public final void Y(s7e s7eVar) {
        this.g.a(s7eVar, new c8e(B6()));
    }

    @Override // defpackage.s9e
    public final void Y5(kce kceVar) {
        this.f.a(kceVar, a930.G(this));
    }

    @Override // defpackage.s9e
    public final c6x b() {
        return this.i;
    }

    @Override // defpackage.s9e
    public final String g5() {
        return null;
    }

    @Override // defpackage.s9e
    public final void m5(boolean z) {
        this.d.b(false);
    }

    @Override // defpackage.s9e
    public final l18 r1() {
        return this.h;
    }

    @Override // defpackage.s9e
    public final void z1() {
        this.d.d();
    }

    @Override // defpackage.s9e
    public final void P0(boolean z) {
    }

    @Override // defpackage.s9e
    public final void X(int i) {
    }

    @Override // defpackage.s9e
    public final void g4(mbe mbeVar) {
    }
}
