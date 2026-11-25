package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nub implements bib, uo6 {
    public final e6x b;
    public final e6x c;
    public final e6x d;
    public final g1s e;
    public final e6x f;
    public final c6x g;
    public final c6x h;
    public final nfd i;

    public nub(st20 st20Var, lv20 lv20Var) {
        st20Var.getClass();
        lv20Var.getClass();
        e6x e6xVarO = al6.O(e7w.Results);
        this.b = e6xVarO;
        wtb wtbVar = wtb.a;
        this.c = al6.O(wtbVar);
        e6x e6xVarO2 = al6.O(wtbVar);
        this.d = e6xVarO2;
        this.e = oo3.s(e6xVarO2);
        this.f = al6.O(y9a.b);
        this.g = st20Var.x6();
        c6x c6xVarC3 = lv20Var.C3();
        this.h = c6xVarC3;
        this.i = new nfd(e6xVarO, c6xVarC3, new fd(3, (Continuation) null, HttpConstants.CR));
    }

    @Override // defpackage.uo6
    public final void d4(mr4 mr4Var) {
        Continuation continuation = null;
        uq50.O(new ced(j740.v(ued.c(this.b, new jz(continuation, this, mr4Var, (byte) 5))), new mf9((Object) this, continuation, (byte) 9), (byte) 2), mr4Var);
    }

    @Override // defpackage.bib
    public final void k3(aib aibVar) {
        if (aibVar instanceof fub) {
            fub fubVar = (fub) aibVar;
            boolean z = fubVar instanceof y3c;
            e6x e6xVar = this.b;
            if (z) {
                y3c y3cVar = (y3c) aibVar;
                if (y3cVar.equals(v3c.a)) {
                    e6xVar.l(e7w.WaypointCategoryPicker);
                    return;
                }
                if (y3cVar.equals(w3c.a)) {
                    e6xVar.l(e7w.WaypointEditor);
                    return;
                } else if (y3cVar.equals(x3c.a)) {
                    e6xVar.l(e7w.WaypointPage);
                    return;
                } else {
                    k530.a();
                    return;
                }
            }
            if (!(fubVar instanceof qpb)) {
                k530.a();
                return;
            }
            qpb qpbVar = (qpb) aibVar;
            boolean z2 = qpbVar instanceof kpb;
            e6x e6xVar2 = this.f;
            e6x e6xVar3 = this.c;
            if (z2) {
                e6xVar3.m(null, new vtb((List) e6xVar2.getValue()));
                return;
            }
            if (qpbVar instanceof lpb) {
                e6xVar.l(e7w.Results);
                return;
            }
            if (qpbVar instanceof mpb) {
                e6xVar3.m(null, ytb.a);
                return;
            }
            if (qpbVar instanceof npb) {
                e6xVar3.m(null, xtb.a);
                return;
            }
            if (qpbVar instanceof opb) {
                ArrayList arrayList = ((opb) qpbVar).a;
                e6xVar2.m(null, arrayList);
                e6xVar3.m(null, new vtb(arrayList));
            } else if (qpbVar instanceof ppb) {
                e6xVar3.m(null, wtb.a);
            } else {
                k530.a();
            }
        }
    }
}
