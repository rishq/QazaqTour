package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bad implements m8d {
    public final ofy b;
    public final i60 c;
    public final q0b d;
    public final e6x e;
    public final e6x f;
    public final xdd g;
    public final nfd h;

    public bad(ofy ofyVar, i60 i60Var, jp8 jp8Var, q0b q0bVar) {
        ofyVar.getClass();
        this.b = ofyVar;
        this.c = i60Var;
        this.d = q0bVar;
        g43 g43Var = i43.Companion;
        String layerUid = jp8Var.a().getLayerUid();
        g43Var.getClass();
        i43 i43VarA = g43.a(layerUid);
        e6x e6xVarO = al6.O(new l4k(i43VarA == null ? i43.c : i43VarA, 2));
        this.e = e6xVarO;
        e6x e6xVarO2 = al6.O(puq.e);
        this.f = e6xVarO2;
        e6x e6xVarO3 = al6.O(fuq.Default);
        Continuation continuation = null;
        this.g = eo1.m(ued.c(j740.v(new ku5(e6xVarO, (byte) 18)), new v8(continuation, (Object) this, (byte) 23)), "FlexMapLayerStateContainer", "Error retrieving style");
        this.h = new nfd(e6xVarO2, e6xVarO3, new fd(3, continuation, (byte) 16));
    }

    @Override // defpackage.m8d
    public final void J4(l7d l7dVar) {
        Object value;
        l4k l4kVar;
        e6x e6xVar;
        Object value2;
        Object value3;
        l4k l4kVar2;
        i43 i43VarA;
        l7dVar.getClass();
        if (l7dVar instanceof cad) {
            cad cadVar = (cad) l7dVar;
            boolean z = cadVar instanceof c8d;
            e6x e6xVar2 = this.e;
            if (z) {
                String str = ((c8d) l7dVar).a;
                do {
                    value3 = e6xVar2.getValue();
                    l4kVar2 = (l4k) value3;
                    l4kVar2.getClass();
                    i43.Companion.getClass();
                    i43VarA = g43.a(str);
                    if (i43VarA == null) {
                        i43VarA = i43.QazaqTour;
                    }
                } while (!e6xVar2.k(value3, l4k.a(l4kVar2, i43VarA, false, 2)));
                return;
            }
            if (cadVar instanceof i8d) {
                i8d i8dVar = (i8d) l7dVar;
                do {
                    e6xVar = this.f;
                    value2 = e6xVar.getValue();
                } while (!e6xVar.k(value2, new puq(i8dVar.a, i8dVar.b, i8dVar.c, null, 8)));
                return;
            }
            if (!(cadVar instanceof z6d)) {
                k530.a();
                return;
            }
            do {
                value = e6xVar2.getValue();
                l4kVar = (l4k) value;
            } while (!e6xVar2.k(value, l4k.a(l4kVar, null, !l4kVar.b, 1)));
        }
    }
}
