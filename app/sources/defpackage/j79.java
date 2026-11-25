package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j79 extends w79 {
    public final bnh g;
    public final bcj h;
    public final bcj i;
    public final /* synthetic */ n79 j;

    public j79(n79 n79Var, bnh bnhVar) {
        this.j = n79Var;
        iu iuVar = n79Var.m;
        flr flrVar = n79Var.f;
        List list = flrVar.r;
        list.getClass();
        List list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (!m6d.A.d(((xlr) obj).e).booleanValue()) {
                arrayList.add(obj);
            }
        }
        List list3 = flrVar.s;
        list3.getClass();
        List list4 = list3;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list4) {
            if (!m6d.L.d(((emr) obj2).e).booleanValue()) {
                arrayList2.add(obj2);
            }
        }
        List list5 = flrVar.t;
        list5.getClass();
        List list6 = flrVar.l;
        list6.getClass();
        List list7 = list6;
        dkl dklVar = (dkl) n79Var.m.b;
        ArrayList arrayList3 = new ArrayList(jz4.q(10, list7));
        Iterator it = list7.iterator();
        while (it.hasNext()) {
            arrayList3.add(szr.y(dklVar, ((Number) it.next()).intValue()));
        }
        super(iuVar, arrayList, arrayList2, list5, new g79(arrayList3, (byte) 0));
        b79 b79Var = (b79) iuVar.a;
        this.g = bnhVar;
        fcj fcjVar = b79Var.a;
        h79 h79Var = new h79(this, (byte) 0);
        fcjVar.getClass();
        this.h = new bcj(fcjVar, h79Var);
        fcj fcjVar2 = b79Var.a;
        h79 h79Var2 = new h79(this, (byte) 1);
        fcjVar2.getClass();
        this.i = new bcj(fcjVar2, h79Var2);
    }

    @Override // defpackage.w79, defpackage.luk, defpackage.kuk
    public final Collection b(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        s(cklVar, y3nVar);
        return super.b(cklVar, y3nVar);
    }

    @Override // defpackage.w79, defpackage.luk, defpackage.kuk
    public final do4 c(ckl cklVar, y3n y3nVar) {
        x9l x9lVar;
        cklVar.getClass();
        y3nVar.getClass();
        s(cklVar, y3nVar);
        q3y q3yVar = this.j.q;
        return (q3yVar == null || (x9lVar = (x9l) ((ccj) q3yVar.c).invoke(cklVar)) == null) ? super.c(cklVar, y3nVar) : x9lVar;
    }

    @Override // defpackage.w79, defpackage.luk, defpackage.kuk
    public final Collection d(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        s(cklVar, y3nVar);
        return super.d(cklVar, y3nVar);
    }

    @Override // defpackage.luk, defpackage.kuk
    public final Collection e(g69 g69Var, Function1 function1) {
        g69Var.getClass();
        return (Collection) this.h.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v3, types: [y9a] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList] */
    @Override // defpackage.w79
    public final void h(ArrayList arrayList, Function1 function1) {
        ?? arrayList2;
        q3y q3yVar = this.j.q;
        if (q3yVar != null) {
            Set<ckl> setKeySet = ((LinkedHashMap) q3yVar.b).keySet();
            arrayList2 = new ArrayList();
            for (ckl cklVar : setKeySet) {
                cklVar.getClass();
                x9l x9lVar = (x9l) ((ccj) q3yVar.c).invoke(cklVar);
                if (x9lVar != null) {
                    arrayList2.add(x9lVar);
                }
            }
        } else {
            arrayList2 = 0;
        }
        if (arrayList2 == 0) {
            arrayList2 = y9a.b;
        }
        arrayList.addAll(arrayList2);
    }

    @Override // defpackage.w79
    public final void j(ckl cklVar, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((Collection) this.i.invoke()).iterator();
        while (it.hasNext()) {
            arrayList2.addAll(((vmh) it.next()).w().b(cklVar, y3n.FOR_ALREADY_TRACKED));
        }
        iu iuVar = this.b;
        arrayList.addAll(((b79) iuVar.a).n.D0(cklVar, this.j));
        ArrayList arrayList3 = new ArrayList(arrayList);
        ((b1n) ((b79) iuVar.a).q).d.h(cklVar, arrayList2, arrayList3, this.j, new i79(arrayList, (byte) 0));
    }

    @Override // defpackage.w79
    public final void k(ckl cklVar, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((Collection) this.i.invoke()).iterator();
        while (it.hasNext()) {
            arrayList2.addAll(((vmh) it.next()).w().d(cklVar, y3n.FOR_ALREADY_TRACKED));
        }
        ArrayList arrayList3 = new ArrayList(arrayList);
        ((b1n) ((b79) this.b.a).q).d.h(cklVar, arrayList2, arrayList3, this.j, new i79(arrayList, (byte) 0));
    }

    @Override // defpackage.w79
    public final jn4 l(ckl cklVar) {
        cklVar.getClass();
        return this.j.i.d(cklVar);
    }

    @Override // defpackage.w79
    public final Set n() {
        List listC = this.j.o.c();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            Set setF = ((vmh) it.next()).w().f();
            if (setF == null) {
                return null;
            }
            oz4.w(linkedHashSet, setF);
        }
        return linkedHashSet;
    }

    @Override // defpackage.w79
    public final Set o() {
        n79 n79Var = this.j;
        List listC = n79Var.o.c();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            oz4.w(linkedHashSet, ((vmh) it.next()).w().a());
        }
        linkedHashSet.addAll(((b79) this.b.a).n.A(n79Var));
        return linkedHashSet;
    }

    @Override // defpackage.w79
    public final Set p() {
        List listC = this.j.o.c();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            oz4.w(linkedHashSet, ((vmh) it.next()).w().g());
        }
        return linkedHashSet;
    }

    @Override // defpackage.w79
    public final boolean r(a89 a89Var) {
        return ((b79) this.b.a).o.b(this.j, a89Var);
    }

    public final void s(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        jy9 jy9Var = ((b79) this.b.a).i;
        jy9Var.getClass();
        this.j.getClass();
        if (jy9Var == jy9.A) {
            return;
        }
        y3nVar.getLocation();
    }
}
