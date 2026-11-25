package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class idf extends bl20 implements v8f, a6x {
    public final /* synthetic */ b6x c;
    public final spu d;
    public final ir5 e;
    public final om9 f;
    public final xme g;
    public final a4y h;
    public final g0r i;
    public final p8b j;
    public final sm3 k;
    public final eh4 l;
    public final v2y m;
    public final e6x n;
    public final g1s o;
    public y1x p;
    public final mpd q;
    public final e6x r;
    public final abf s;

    public idf(spu spuVar, ir5 ir5Var, om9 om9Var, xme xmeVar, a4y a4yVar, g0r g0rVar, p8b p8bVar) {
        g0rVar.getClass();
        zt9 zt9Var = spuVar.b;
        String str = (String) zt9Var.h("GuideBackgroundColorHexStringKey");
        this.c = new b6x(new jdf(new daf(new o05(str == null ? "#FFFFFF" : str))));
        this.d = spuVar;
        this.e = ir5Var;
        this.f = om9Var;
        this.g = xmeVar;
        this.h = a4yVar;
        this.i = g0rVar;
        this.j = p8bVar;
        Continuation continuation = null;
        sm3 sm3VarI = ut3.I(-2, null, null, 6);
        this.k = sm3VarI;
        this.l = j740.S(sm3VarI);
        this.m = myh.b(new s7c(this, (byte) 19));
        e6x e6xVarO = al6.O(new sbf(0, 0));
        this.n = e6xVarO;
        this.o = oo3.s(e6xVarO);
        this.q = new mpd((byte) 25);
        this.r = al6.O(y9a.b);
        this.s = new abf(C6(), p8bVar);
        if (((Long) zt9Var.h("GuideIdKey")) != null) {
            F6();
            return;
        }
        String str2 = (String) zt9Var.h("SlugKey");
        if (str2 != null) {
            ln1.f0(a930.G(this), null, null, new c2f((Object) this, (Object) str2, continuation, (byte) 5), 3);
        }
    }

    @Override // defpackage.bl20
    public final void A6() {
        y1x y1xVar = this.p;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        this.p = null;
    }

    public final void B6() {
        y1x y1xVar = this.p;
        Continuation continuation = null;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        this.p = uq50.O(new ced(new cgu(new q1(this, C6(), continuation, (byte) 5)), new fdf(this, continuation, (byte) 0), (byte) 2), a930.G(this));
    }

    public final long C6() {
        spu spuVar = this.d;
        spuVar.getClass();
        Long l = (Long) spuVar.b.h("GuideIdKey");
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final o05 D6() {
        spu spuVar = this.d;
        spuVar.getClass();
        String str = (String) spuVar.b.h("GuideBackgroundColorHexStringKey");
        if (str == null) {
            str = "#FFFFFF";
        }
        return new o05(str);
    }

    public final void E6() {
        this.j.c(new zaf(C6(), vaf.a));
    }

    public final void F6() {
        Continuation continuation = null;
        byte b = 1;
        ln1.f0(a930.G(this), null, null, new edf(this, continuation, b), 3);
        this.h.c();
        B6();
        uq50.O(new ced(this.r, new fdf(this, continuation, b), (byte) 2), a930.G(this));
    }

    public final void G6() {
        Object value;
        o05 o05VarD6;
        b6x b6xVar = this.c;
        b6xVar.getClass();
        e6x e6xVar = b6xVar.c;
        do {
            value = e6xVar.getValue();
            ((jdf) b6xVar.U4()).getClass();
            o05VarD6 = D6();
            this.e.getClass();
        } while (!e6xVar.k(value, new jdf(new daf(o05VarD6))));
        B6();
    }

    public final void H6() {
        this.h.b();
        this.s.c.clear();
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.c.I4(function1);
    }

    public final void I6() {
        this.h.c();
    }

    @Override // defpackage.a6x
    public final p73 U4() {
        return (jdf) this.c.U4();
    }
}
