package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lg4 extends bl20 {
    public final kg4 c;
    public final s7s d;
    public final ydz e;
    public final s9 f;
    public final hz0 g;
    public final m4w h;
    public final e1s i;
    public final e6x j;
    public final g1s k;
    public final g1s l;

    public lg4(id idVar, yif yifVar, ho3 ho3Var, kg4 kg4Var, s7s s7sVar, ydz ydzVar, s9 s9Var, hz0 hz0Var, io6 io6Var) {
        yifVar.getClass();
        kg4Var.getClass();
        s7sVar.getClass();
        ydzVar.getClass();
        s9Var.getClass();
        hz0Var.getClass();
        io6Var.getClass();
        this.c = kg4Var;
        this.d = s7sVar;
        this.e = ydzVar;
        this.f = s9Var;
        this.g = hz0Var;
        Continuation continuation = null;
        m4w m4wVarC = cn1.c(0, 1, null, 5);
        this.h = m4wVarC;
        this.i = oo3.r(m4wVarC);
        e6x e6xVarO = al6.O(Boolean.FALSE);
        this.j = e6xVarO;
        this.k = oo3.s(e6xVarO);
        gzn gznVar = idVar.a;
        yif yifVar2 = gznVar.b;
        afe afeVar = afe.b;
        this.l = oo3.U(p45.G(new nfd(ued.c(new nfd(new s4j(ued.c(((zif) yifVar2).a(afeVar), new k1g(continuation, (Object) gznVar, (byte) 14)), gznVar, (byte) 28), new cgu(new tim(idVar.b, continuation, (byte) 24)), new fd(3, continuation, (byte) 0)), new v8(continuation, (Object) idVar, (byte) 1)), ((zif) yifVar).a(afeVar), new v8(ho3Var, this, continuation, (byte) 11)), io6Var), a930.G(this), new t4x(5000L, Long.MAX_VALUE), yg4.a);
    }

    public final void B6() {
        Boolean bool = Boolean.FALSE;
        e6x e6xVar = this.j;
        e6xVar.getClass();
        e6xVar.m(null, bool);
    }

    public final void C6(z8v z8vVar) {
        ln1.f0(a930.G(this), null, null, new le3((Object) this, (Object) z8vVar, (Continuation) null, (byte) 8), 3);
        this.g.b(new pkm(z8vVar.toAnalyticsType(), an0.ChangeRouteScreen));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D6(bhv bhvVar, z8v z8vVar) {
        ln1.f0(a930.G(this), null, null, new ia(bhvVar, this, 0 == true ? 1 : 0, (byte) 5), 3);
        zgv zgvVar = bhvVar instanceof zgv ? (zgv) bhvVar : null;
        Long lValueOf = zgvVar != null ? Long.valueOf(zgvVar.c) : null;
        ahv ahvVar = bhvVar instanceof ahv ? (ahv) bhvVar : null;
        this.g.b(new tjm(null, ahvVar != null ? Long.valueOf(ahvVar.b) : null, cm0.NavigatorScreen, z8vVar.toAnalyticsType(), lValueOf, 9));
    }
}
