package defpackage;

import io.opentelemetry.api.trace.StatusCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class b1s implements a1s {
    public final l1v a;
    public final buw b;
    public final buw c;
    public final long d;

    public b1s(l1v l1vVar) {
        this.a = l1vVar;
        xu2 xu2VarE = l1vVar.e();
        this.c = new buw(l1vVar.b);
        mt2 mt2Var = l1vVar.c;
        mt2Var.getClass();
        this.b = new buw(mt2Var);
        tuw tuwVar = l1vVar.e;
        tuwVar.getClass();
        int i = ybo.a[tuwVar.ordinal()];
        if (i != 1 && i != 2 && i != 3 && i != 4 && i != 5) {
            k530.a();
            throw null;
        }
        suw suwVar = suw.SERVER;
        l1v l1vVar2 = xu2VarE.a;
        this.d = l1vVar2.i;
        ou2 ou2Var = l1vVar2.g;
        ou2Var.getClass();
        pb2 pb2Var = ou2Var.b;
        pb2Var.getClass();
        l3j.B(pb2Var);
        ut2 ut2Var = l1vVar.h;
        ut2Var.getClass();
        ut2Var.a.getClass();
        pb2 pb2Var2 = ut2Var.d;
        pb2Var2.getClass();
        l3j.B(pb2Var2);
    }

    @Override // defpackage.a1s
    public final List K() {
        List list = this.a.e().c;
        list.getClass();
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new muw((it2) it.next()));
        }
        return arrayList;
    }

    @Override // defpackage.a1s
    public final auw a() {
        return this.c;
    }

    @Override // defpackage.la2
    public final Map getAttributes() {
        o42 o42VarH;
        l1v l1vVar = this.a;
        synchronized (l1vVar.k) {
            try {
                qb2 qb2Var = l1vVar.m;
                o42VarH = qb2Var == null ? o42.e : qb2Var.h();
            } catch (Throwable th) {
                throw th;
            }
        }
        o42VarH.getClass();
        return l3j.B(o42VarH);
    }

    @Override // defpackage.a1s
    public final List getLinks() {
        List list = this.a.e().b;
        list.getClass();
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new avw((qdi) it.next()));
        }
        return arrayList;
    }

    @Override // defpackage.a1s
    public final String getName() {
        String str;
        l1v l1vVar = this.a;
        synchronized (l1vVar.k) {
            str = l1vVar.l;
        }
        str.getClass();
        return str;
    }

    @Override // defpackage.a1s
    public final auw getParent() {
        return this.b;
    }

    @Override // defpackage.a1s
    public final k92 getStatus() {
        e9x e9xVar = this.a.e().h;
        e9xVar.getClass();
        nt2 nt2Var = (nt2) e9xVar;
        StatusCode statusCode = nt2Var.a;
        int i = statusCode == null ? -1 : aco.a[statusCode.ordinal()];
        if (i == -1) {
            return d9x.b;
        }
        if (i == 1) {
            return d9x.b;
        }
        if (i == 2) {
            return c9x.b;
        }
        if (i == 3) {
            return new b9x(nt2Var.b);
        }
        k530.a();
        return null;
    }

    @Override // defpackage.a1s
    public final Long j() {
        return Long.valueOf(this.a.e().j);
    }

    @Override // defpackage.a1s
    public final long t() {
        return this.d;
    }
}
