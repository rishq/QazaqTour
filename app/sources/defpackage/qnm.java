package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qnm implements hhm, uo6 {
    public final und b;
    public final io6 c;
    public final e6x d;
    public final g1s e;
    public final e6x f;
    public final g1s g;
    public final e6x h;
    public final g1s i;
    public final e6x j;
    public final e6x k;
    public List l;
    public final ycd m;
    public final s4j n;

    public qnm(nv5 nv5Var, pv5 pv5Var, und undVar, x7s x7sVar, io6 io6Var, wv wvVar) {
        undVar.getClass();
        x7sVar.getClass();
        io6Var.getClass();
        this.b = undVar;
        this.c = io6Var;
        e6x e6xVarO = al6.O(zel.d);
        this.d = e6xVarO;
        this.e = oo3.s(e6xVarO);
        e6x e6xVarO2 = al6.O(v6m.a);
        this.f = e6xVarO2;
        this.g = oo3.s(e6xVarO2);
        e6x e6xVarO3 = al6.O(Boolean.FALSE);
        this.h = e6xVarO3;
        this.i = oo3.s(e6xVarO3);
        e6x e6xVarO4 = al6.O(null);
        this.j = e6xVarO4;
        this.k = al6.O(null);
        this.m = j740.v(new a90(oo3.r(((pcz) x7sVar).H), (byte) 15));
        nfd nfdVar = new nfd(e6xVarO4, wvVar.a.a(ggc.CustomRouteMultiSegmentStart), new v61(3, (Continuation) null, (byte) 12));
        byte b = 23;
        gsj gsjVar = new gsj(b);
        ebu ebuVar = j740.f;
        p310.e(2, gsjVar);
        this.n = new s4j(j740.w(nfdVar, ebuVar, gsjVar), this, b);
    }

    @Override // defpackage.hhm
    public final void R(fhm fhmVar) {
        fhmVar.getClass();
        if (fhmVar instanceof g68) {
            this.j.l(((g68) fhmVar).c.a);
        } else if (fhmVar instanceof rkm) {
            this.k.l(((rkm) fhmVar).b.a());
        }
    }

    @Override // defpackage.uo6
    public final void d4(mr4 mr4Var) {
        ln1.f0(mr4Var, this.c, null, new wdj((Object) this, (Continuation) null, (byte) 23), 2);
    }
}
