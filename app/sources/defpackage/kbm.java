package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kbm implements hhm, ghm, uo6 {
    public final ybp b;
    public final om9 c;
    public final skd d;
    public final s0o e;
    public final yif f;
    public final tab g;
    public final toe h;
    public final zfk i;
    public final und j;
    public final io6 k;
    public final e6x l;
    public final e6x m;
    public final e6x n;
    public final g1s o;
    public Function1 p;

    public kbm(ybp ybpVar, om9 om9Var, skd skdVar, s0o s0oVar, yif yifVar, tab tabVar, toe toeVar, zfk zfkVar, und undVar, io6 io6Var) {
        ybpVar.getClass();
        om9Var.getClass();
        s0oVar.getClass();
        yifVar.getClass();
        toeVar.getClass();
        undVar.getClass();
        io6Var.getClass();
        this.b = ybpVar;
        this.c = om9Var;
        this.d = skdVar;
        this.e = s0oVar;
        this.f = yifVar;
        this.g = tabVar;
        this.h = toeVar;
        this.i = zfkVar;
        this.j = undVar;
        this.k = io6Var;
        this.l = al6.O(null);
        this.m = al6.O(x3u.a);
        e6x e6xVarO = al6.O(wm9.h);
        this.n = e6xVarO;
        this.o = oo3.s(e6xVarO);
        this.p = new i1m((byte) 9);
    }

    @Override // defpackage.hhm
    public final void R(fhm fhmVar) {
        e6x e6xVar;
        Object value;
        fhmVar.getClass();
        if (fhmVar instanceof e68) {
            do {
                e6xVar = this.l;
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, ((e68) fhmVar).b));
            return;
        }
        if (fhmVar instanceof rkm) {
            this.m.l(((rkm) fhmVar).b);
        }
    }

    @Override // defpackage.uo6
    public final void d4(mr4 mr4Var) {
        Continuation continuation = null;
        ln1.f0(mr4Var, this.k, null, new w8l((Object) this, (Object) oo3.U(ut3.g0(j740.w(new w8b(new nfd(this.l, this.m, new m1m(3, continuation, (byte) 1)), (byte) 3), new i1m((byte) 8), j740.g), new efb(cn1.i(this.g.t()), (byte) 6), this.j.e, new hx1(this, continuation, (byte) 4)), mr4Var, i5w.b, null), continuation, (byte) 16), 2);
    }

    @Override // defpackage.ghm
    public final void g6(ijm ijmVar) {
        this.p = ijmVar;
    }
}
