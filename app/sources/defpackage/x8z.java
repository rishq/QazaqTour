package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x8z {
    public final e6x a;
    public final e6x b;
    public final g1s c;

    public x8z(a8z a8zVar, to6 to6Var) {
        e6x e6xVarO = al6.O(0);
        this.a = e6xVarO;
        e6x e6xVarO2 = al6.O(p8z.Paused);
        this.b = e6xVarO2;
        t4x t4xVar = new t4x(5000L, Long.MAX_VALUE);
        Continuation continuation = null;
        nfd nfdVar = new nfd(e6xVarO, e6xVarO2, new hwj(3, continuation, (byte) 1));
        Object value = e6xVarO.getValue();
        this.c = oo3.U(nfdVar, to6Var, t4xVar, new q8z(((Number) value).intValue(), (p8z) e6xVarO2.getValue()));
        ln1.f0(to6Var, null, null, new sey((Object) this, (Object) a8zVar, continuation, (byte) 9), 3);
    }

    public final void a(hhq hhqVar) {
        p8z p8zVar;
        boolean z = hhqVar instanceof ehq;
        e6x e6xVar = this.a;
        if (z) {
            Integer numValueOf = Integer.valueOf(((ehq) hhqVar).a);
            e6xVar.getClass();
            e6xVar.m(null, numValueOf);
            return;
        }
        boolean z2 = hhqVar instanceof dhq;
        e6x e6xVar2 = this.b;
        if (z2) {
            e6xVar2.l(p8z.Play);
            return;
        }
        if (hhqVar instanceof chq) {
            e6xVar2.l(p8z.Paused);
            return;
        }
        if (hhqVar instanceof ghq) {
            int i = w8z.a[((p8z) e6xVar2.getValue()).ordinal()];
            if (i == 1 || i == 2) {
                p8zVar = p8z.Paused;
            } else {
                if (i != 3 && i != 4) {
                    k530.a();
                    return;
                }
                p8zVar = p8z.Play;
            }
            e6xVar2.l(p8zVar);
            return;
        }
        if (hhqVar instanceof fhq) {
            if (e6xVar2.getValue() == p8z.Play) {
                e6xVar2.l(p8z.Canceled);
            }
            e6xVar.getClass();
            e6xVar.m(null, 0);
            return;
        }
        if (hhqVar.equals(ahq.a)) {
            if (e6xVar2.getValue() == p8z.Play) {
                e6xVar2.l(p8z.Canceled);
            }
        } else if (!hhqVar.equals(bhq.a)) {
            k530.a();
        } else if (e6xVar2.getValue() == p8z.Canceled) {
            e6xVar2.l(p8z.Play);
        }
    }
}
