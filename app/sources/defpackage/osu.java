package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class osu extends bl20 implements pqu, a6x, hxa {
    public final /* synthetic */ b6x c;
    public final /* synthetic */ dl20 d;
    public final fmu e;
    public final anc f;
    public final q2h g;
    public final usu h;
    public final zn3 i;
    public final xib j;
    public final ov9 k;
    public final zdk l;
    public final ofy m;
    public final unm n;
    public final e6x o;
    public final e6x p;
    public final e6x q;
    public final e6x r;
    public boolean s;
    public final v2y t;
    public final v2y u;
    public final e1s v;
    public y1x w;
    public y1x x;

    public osu(fmu fmuVar, anc ancVar, q2h q2hVar, usu usuVar, zn3 zn3Var, xib xibVar, ov9 ov9Var, zdk zdkVar, yif yifVar, ofy ofyVar, unm unmVar, io6 io6Var) {
        q2hVar.getClass();
        yifVar.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        uo9 uo9Var = uo9.Trails;
        wo9 wo9Var = wo9.RecentlyAdded;
        this.c = new b6x(new tsu(rsu.a, uo9Var, wo9Var, wo9.getEntries(), false, wqu.a));
        Continuation continuation = null;
        this.d = new dl20(null, 3);
        this.e = fmuVar;
        this.f = ancVar;
        this.g = q2hVar;
        this.h = usuVar;
        this.i = zn3Var;
        this.j = xibVar;
        this.k = ov9Var;
        this.l = zdkVar;
        this.m = ofyVar;
        this.n = unmVar;
        this.o = al6.O(y9a.b);
        this.p = al6.O(uo9Var);
        this.q = al6.O(wo9Var);
        this.r = al6.O(null);
        final byte b = 0;
        this.t = myh.b(new Function0(this) { // from class: gsu
            public final /* synthetic */ osu c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (b) {
                    case 0:
                        osu osuVar = this.c;
                        ov9 ov9Var2 = osuVar.k;
                        mr4 mr4VarG = a930.G(osuVar);
                        ov9Var2.getClass();
                        return new jru(osuVar, mr4VarG, (usu) ov9Var2.b, (ybp) ov9Var2.c, (zt9) ov9Var2.d, (vhi) ov9Var2.f, (i550) ov9Var2.g, (ofy) ov9Var2.h, (io6) ov9Var2.e);
                    default:
                        osu osuVar2 = this.c;
                        xib xibVar2 = osuVar2.j;
                        e6x e6xVar = osuVar2.o;
                        jru jruVar = (jru) osuVar2.t.getValue();
                        xibVar2.getClass();
                        e6xVar.getClass();
                        jruVar.getClass();
                        return new squ(osuVar2, e6xVar, xibVar2.a, jruVar);
                }
            }
        });
        final byte b2 = 1;
        this.u = myh.b(new Function0(this) { // from class: gsu
            public final /* synthetic */ osu c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (b2) {
                    case 0:
                        osu osuVar = this.c;
                        ov9 ov9Var2 = osuVar.k;
                        mr4 mr4VarG = a930.G(osuVar);
                        ov9Var2.getClass();
                        return new jru(osuVar, mr4VarG, (usu) ov9Var2.b, (ybp) ov9Var2.c, (zt9) ov9Var2.d, (vhi) ov9Var2.f, (i550) ov9Var2.g, (ofy) ov9Var2.h, (io6) ov9Var2.e);
                    default:
                        osu osuVar2 = this.c;
                        xib xibVar2 = osuVar2.j;
                        e6x e6xVar = osuVar2.o;
                        jru jruVar = (jru) osuVar2.t.getValue();
                        xibVar2.getClass();
                        e6xVar.getClass();
                        jruVar.getClass();
                        return new squ(osuVar2, e6xVar, xibVar2.a, jruVar);
                }
            }
        });
        afe afeVar = afe.b;
        oh4 oh4VarC = ued.c(j740.v(((zif) yifVar).a(afeVar)), new isu(b2, this, continuation));
        oh4 oh4VarA = ((zif) ((yif) zdkVar.b)).a(afeVar);
        ycd ycdVarB = ((s0o) zdkVar.d).b(3000L);
        zt9 zt9Var = (zt9) zdkVar.e;
        this.v = oo3.T(p45.G(new nfd(oh4VarC, j740.v(ut3.g0(oh4VarA, ycdVarB, new ced((e6x) zt9Var.g, new g5t(zt9Var, continuation, b2)), new lru(zdkVar, null))), msu.b), io6Var), a930.G(this), new t4x(5000L, 0L));
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.c.I4(function1);
    }

    @Override // defpackage.hxa
    public final void K2(Function0 function0) {
        this.d.K2(function0);
    }

    @Override // defpackage.a6x
    public final p73 U4() {
        return (tsu) this.c.U4();
    }
}
