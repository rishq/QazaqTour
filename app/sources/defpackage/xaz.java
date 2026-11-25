package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xaz {
    public final dr4 b;
    public final v9g c;
    public final boolean d;
    public final ou2 e;
    public final Supplier f;
    public final sgu g;
    public final dvw h;
    public final r1v i;
    public final Object a = new Object();
    public volatile se5 j = null;

    public xaz(dr4 dr4Var, v9g v9gVar, ou2 ou2Var, Supplier supplier, sgu sguVar, ArrayList arrayList, fv5 fv5Var, r1v r1vVar) {
        this.b = dr4Var;
        this.c = v9gVar;
        this.d = v9gVar instanceof exr;
        this.e = ou2Var;
        this.f = supplier;
        this.g = sguVar;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((dvw) it.next());
        }
        this.h = arrayList2.isEmpty() ? e6n.b : arrayList2.size() == 1 ? (dvw) arrayList2.get(0) : ifl.a(arrayList2);
        this.i = r1vVar;
    }
}
