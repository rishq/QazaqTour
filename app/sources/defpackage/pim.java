package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pim implements hhm, uo6 {
    public final x7s b;
    public final lim c;
    public final mum d;
    public final yif e;
    public final r110 f;
    public final io6 g;
    public final e6x h;
    public final g1s i;
    public final e6x j;
    public volatile boolean k;

    public pim(x7s x7sVar, lim limVar, mum mumVar, yif yifVar, r110 r110Var, io6 io6Var) {
        x7sVar.getClass();
        yifVar.getClass();
        r110Var.getClass();
        io6Var.getClass();
        this.b = x7sVar;
        this.c = limVar;
        this.d = mumVar;
        this.e = yifVar;
        this.f = r110Var;
        this.g = io6Var;
        e6x e6xVarO = al6.O(null);
        this.h = e6xVarO;
        this.i = oo3.s(e6xVarO);
        this.j = al6.O(Boolean.FALSE);
    }

    @Override // defpackage.hhm
    public final void R(fhm fhmVar) {
        e6x e6xVar;
        Object value;
        fhmVar.getClass();
        if (fhmVar.equals(wzn.b)) {
            do {
                e6xVar = this.j;
                value = e6xVar.getValue();
                ((Boolean) value).getClass();
            } while (!e6xVar.k(value, Boolean.TRUE));
        }
    }

    @Override // defpackage.uo6
    public final void d4(mr4 mr4Var) {
        ln1.f0(mr4Var, this.g, null, new wdj((Object) this, (Continuation) null, (byte) 19), 2);
    }
}
