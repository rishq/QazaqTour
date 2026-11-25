package defpackage;

import com.mapbox.geojson.Point;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class plm extends bl20 implements dio {
    public final i60 c;
    public final g4y d;
    public final t7k e;
    public final String f;
    public final ofy g;
    public final jad h;
    public final ykm i;
    public final v2y j;
    public final e6x k;
    public final g1s l;
    public final xdd m;

    public plm(i60 i60Var, g4y g4yVar, jad jadVar, ez6 ez6Var, t7k t7kVar, String str, ofy ofyVar, io6 io6Var) {
        g4yVar.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        this.c = i60Var;
        this.d = g4yVar;
        this.e = t7kVar;
        this.f = str;
        this.g = ofyVar;
        this.h = jadVar;
        ykm ykmVar = (ykm) ykm.h.getValue();
        this.i = ykmVar;
        this.j = myh.b(new a6h(this, (byte) 19));
        Set setQ0 = CollectionsKt.Q0(xkm.getEntries());
        vie vieVar = ykmVar.g;
        vie vieVar2 = (vie) CollectionsKt.U(ykmVar.a);
        i43 i43Var = i43.AllTrails;
        jaa jaaVar = jaa.b;
        e6x e6xVarO = al6.O(new qlm(ykmVar, setQ0, false, null, vieVar, 0.0f, vieVar2, 0.0f, i43Var, jaaVar));
        this.k = e6xVarO;
        this.l = oo3.s(e6xVarO);
        Continuation continuation = null;
        this.m = eo1.m(p45.G(ued.c(j740.v(new ku5(e6xVarO, (byte) 29)), new k1g(continuation, this, HttpConstants.CR)), io6Var), "NavigatorSandboxViewModel", "Error retrieving style");
        oo3.U(new olm(e6xVarO, (byte) 0), a930.G(this), i5w.a, jaaVar);
        uq50.O(new ced(j740.v(ez6Var.a()), new wdj((Object) this, continuation, (byte) 21), (byte) 2), a930.G(this));
    }

    public final void B6() {
        vu9 vu9Var = wu9.c;
        long jN = wu9.n(((duy) this.d).a(), bb20.G0((int) (((qlm) this.k.getValue()).h * 60.0f), cv9.MINUTES));
        int i = xty.b;
        jad jadVar = this.h;
        List list = ((p7k) jadVar.c.getValue()).d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((mko) obj).c instanceof zio) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            jadVar.J4(new sko(((mko) it.next()).a, new zio(new xty(jN))));
        }
    }

    public final void C6(jlm jlmVar) {
        Object value;
        qlm qlmVar;
        i43 i43VarA;
        Object value2;
        Object value3;
        float f;
        Point pointI;
        Object value4;
        Object value5;
        Object value6;
        Object value7;
        qlm qlmVar2;
        LinkedHashSet linkedHashSetP0;
        boolean z = jlmVar instanceof glm;
        e6x e6xVar = this.k;
        if (z) {
            do {
                value7 = e6xVar.getValue();
                qlmVar2 = (qlm) value7;
                linkedHashSetP0 = CollectionsKt.P0(qlmVar2.b);
                glm glmVar = (glm) jlmVar;
                boolean z2 = glmVar.b;
                xkm xkmVar = glmVar.a;
                if (z2) {
                    linkedHashSetP0.add(xkmVar);
                } else {
                    linkedHashSetP0.remove(xkmVar);
                }
            } while (!e6xVar.k(value7, qlm.a(qlmVar2, linkedHashSetP0, false, null, null, 0.0f, null, 0.0f, null, null, 1021)));
            return;
        }
        if (jlmVar instanceof ilm) {
            do {
                value6 = e6xVar.getValue();
            } while (!e6xVar.k(value6, qlm.a((qlm) value6, null, ((ilm) jlmVar).a, null, null, 0.0f, null, 0.0f, null, null, 1019)));
            return;
        }
        if (jlmVar instanceof flm) {
            do {
                value5 = e6xVar.getValue();
            } while (!e6xVar.k(value5, qlm.a((qlm) value5, null, false, ((flm) jlmVar).a, null, 0.0f, null, 0.0f, null, null, 1015)));
            return;
        }
        if (jlmVar instanceof dlm) {
            do {
                value4 = e6xVar.getValue();
            } while (!e6xVar.k(value4, qlm.a((qlm) value4, null, false, null, ((dlm) jlmVar).a, 0.0f, null, 0.0f, null, null, 1007)));
            return;
        }
        if (jlmVar instanceof elm) {
            do {
                value3 = e6xVar.getValue();
                f = ((elm) jlmVar).a;
                ArrayList arrayList = ((k010) this.j.getValue()).a;
                pointI = fti.I(k010.b(arrayList), fti.T(k010.b(arrayList), "meters") * ((double) f), "meters");
                pointI.getClass();
            } while (!e6xVar.k(value3, qlm.a((qlm) value3, null, false, null, null, f, new vie(pointI.latitude(), pointI.longitude(), (n3l) null), 0.0f, null, null, 927)));
            return;
        }
        if (jlmVar instanceof hlm) {
            do {
                value2 = e6xVar.getValue();
            } while (!e6xVar.k(value2, qlm.a((qlm) value2, null, false, null, null, 0.0f, null, ((hlm) jlmVar).a, null, null, 895)));
            B6();
        } else {
            if (!(jlmVar instanceof clm)) {
                k530.a();
                return;
            }
            do {
                value = e6xVar.getValue();
                qlmVar = (qlm) value;
                g43 g43Var = i43.Companion;
                String str = ((clm) jlmVar).a;
                g43Var.getClass();
                i43VarA = g43.a(str);
                if (i43VarA == null) {
                    i43VarA = qlmVar.i;
                }
            } while (!e6xVar.k(value, qlm.a(qlmVar, null, false, null, null, 0.0f, null, 0.0f, i43VarA, null, 767)));
        }
    }

    @Override // defpackage.dio
    public final List R3() {
        return CollectionsKt.M0(((qlm) this.k.getValue()).j);
    }
}
