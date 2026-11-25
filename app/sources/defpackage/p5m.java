package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p5m implements hhm, uo6 {
    public final x7s b;
    public final ozq c;
    public final wv d;
    public final ho3 e;
    public final ype f;
    public final ofy g;
    public final io6 h;
    public final hz0 i;
    public final e6x j;
    public final g1s k;
    public final e6x l;
    public final g1s m;
    public boolean n;

    public p5m(x7s x7sVar, ozq ozqVar, wv wvVar, ho3 ho3Var, ype ypeVar, ofy ofyVar, io6 io6Var, hz0 hz0Var) {
        x7sVar.getClass();
        ozqVar.getClass();
        ypeVar.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        hz0Var.getClass();
        this.b = x7sVar;
        this.c = ozqVar;
        this.d = wvVar;
        this.e = ho3Var;
        this.f = ypeVar;
        this.g = ofyVar;
        this.h = io6Var;
        this.i = hz0Var;
        e6x e6xVarO = al6.O(eqm.b);
        this.j = e6xVarO;
        this.k = oo3.s(e6xVarO);
        e6x e6xVarO2 = al6.O(Boolean.FALSE);
        this.l = e6xVarO2;
        this.m = oo3.s(e6xVarO2);
    }

    @Override // defpackage.hhm
    public final void R(fhm fhmVar) {
        e6x e6xVar;
        Object value;
        fhmVar.getClass();
        if (fhmVar instanceof l93) {
            do {
                e6xVar = this.j;
                value = e6xVar.getValue();
                ((eqm) value).getClass();
            } while (!e6xVar.k(value, new eqm(null)));
            return;
        }
        if (fhmVar.equals(ax.b)) {
            e6x e6xVar2 = this.l;
            if (((Boolean) e6xVar2.getValue()).booleanValue()) {
                e6xVar2.m(null, Boolean.FALSE);
                return;
            }
            return;
        }
        if (fhmVar instanceof qkm) {
            ukm ukmVar = ((qkm) fhmVar).b;
            tkm tkmVar = ukmVar instanceof tkm ? (tkm) ukmVar : null;
            this.n = tkmVar != null ? Intrinsics.f(tkmVar.c, Boolean.TRUE) : false;
        }
    }

    public final boolean a() {
        return ((Boolean) this.c.a(k5m.b, Boolean.FALSE, kzq.Apply)).booleanValue();
    }

    @Override // defpackage.uo6
    public final void d4(mr4 mr4Var) {
        ln1.f0(mr4Var, null, null, new ewj(this, null, (byte) 25), 3);
    }
}
