package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ist extends bl20 implements h0d {
    public final long c;
    public final sb60 d;
    public final sb60 e;
    public final xst f;
    public final ecf g;
    public final io6 h;
    public final e6x i;
    public final g1s j;
    public final e6x k;
    public final e6x l;
    public final bps m;

    public ist(long j, sb60 sb60Var, sb60 sb60Var2, fv5 fv5Var, xst xstVar, ecf ecfVar, io6 io6Var) {
        sb60Var.getClass();
        sb60Var2.getClass();
        xstVar.getClass();
        io6Var.getClass();
        this.c = j;
        this.d = sb60Var;
        this.e = sb60Var2;
        this.f = xstVar;
        this.g = ecfVar;
        this.h = io6Var;
        y9a y9aVar = y9a.b;
        e6x e6xVarO = al6.O(new l0d(y9aVar));
        this.i = e6xVarO;
        this.j = oo3.s(e6xVarO);
        this.k = al6.O(y9aVar);
        this.l = al6.O(new jst(j, y9aVar, y9aVar, y9aVar, ""));
        this.m = new bps();
    }

    public final void B6() {
        e6x e6xVar;
        Object value;
        ArrayList arrayList;
        Object objB;
        do {
            e6xVar = this.k;
            value = e6xVar.getValue();
            List list = (List) value;
            list.getClass();
            List<bit> list2 = list;
            arrayList = new ArrayList(jz4.q(10, list2));
            for (bit bitVar : list2) {
                if (bitVar != null) {
                    if (bitVar instanceof xht) {
                        xht xhtVar = (xht) bitVar;
                        if (xhtVar instanceof uht) {
                            uht uhtVar = (uht) xhtVar;
                            objB = uht.b(uhtVar, ecf.c(uhtVar.c));
                        } else if (!(xhtVar instanceof vht)) {
                            k530.a();
                            return;
                        } else {
                            vht vhtVar = (vht) xhtVar;
                            objB = vht.b(vhtVar, ecf.c(vhtVar.c));
                        }
                    } else if (bitVar instanceof zht) {
                        zht zhtVar = (zht) bitVar;
                        objB = zht.b(zhtVar, ecf.r("AllTrailsSort", zhtVar.c));
                    } else if (bitVar instanceof ait) {
                        objB = ait.b((ait) bitVar, new or4(1.0f, 5.0f));
                    }
                    arrayList.add(objB);
                }
                k530.a();
                return;
            }
        } while (!e6xVar.k(value, arrayList));
    }

    public final void C6(syc sycVar) {
        e6x e6xVar;
        Object value;
        ArrayList arrayList;
        do {
            e6xVar = this.k;
            value = e6xVar.getValue();
            List list = (List) value;
            String str = sycVar.b;
            list.getClass();
            str.getClass();
            List<Object> list2 = list;
            arrayList = new ArrayList(jz4.q(10, list2));
            for (Object objB : list2) {
                if (objB != null) {
                    if (objB instanceof xht) {
                        xht xhtVar = (xht) objB;
                        if (xhtVar instanceof uht) {
                            uht uhtVar = (uht) xhtVar;
                            objB = uht.b(uhtVar, ecf.w(str, uhtVar.c));
                        } else if (!(xhtVar instanceof vht)) {
                            k530.a();
                            return;
                        } else {
                            vht vhtVar = (vht) xhtVar;
                            objB = vht.b(vhtVar, ecf.w(str, vhtVar.c));
                        }
                    } else if (objB instanceof zht) {
                        zht zhtVar = (zht) objB;
                        objB = zht.b(zhtVar, ecf.r(str, zhtVar.c));
                    }
                }
                arrayList.add(objB);
            }
        } while (!e6xVar.k(value, arrayList));
    }

    public final void D6() {
        e6x e6xVar;
        Object value;
        Collection collection;
        do {
            e6xVar = this.k;
            value = e6xVar.getValue();
            collection = (List) value;
            Collection collection2 = (Collection) ((g1s) this.d.h).b.getValue();
            if (!collection2.isEmpty()) {
                collection = collection2;
            }
        } while (!e6xVar.k(value, (List) collection));
    }
}
