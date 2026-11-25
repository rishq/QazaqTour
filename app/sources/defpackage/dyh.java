package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class dyh extends eyh {
    public static final /* synthetic */ int p = 0;
    public final f5h n;
    public final kxh o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dyh(opv opvVar, f5h f5hVar, kxh kxhVar) {
        super(opvVar, null);
        f5hVar.getClass();
        this.n = f5hVar;
        this.o = kxhVar;
    }

    public static ekr v(ekr ekrVar) {
        if (ekrVar.b().isReal()) {
            return ekrVar;
        }
        Collection collectionI = ekrVar.i();
        collectionI.getClass();
        Collection<ekr> collection = collectionI;
        ArrayList arrayList = new ArrayList(jz4.q(10, collection));
        for (ekr ekrVar2 : collection) {
            ekrVar2.getClass();
            arrayList.add(v(ekrVar2));
        }
        return (ekr) CollectionsKt.x0(CollectionsKt.M0(CollectionsKt.P0(arrayList)));
    }

    @Override // defpackage.luk, defpackage.kuk
    public final do4 c(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        return null;
    }

    @Override // defpackage.byh
    public final Set i(g69 g69Var, Function1 function1) {
        g69Var.getClass();
        LinkedHashSet linkedHashSetP0 = CollectionsKt.P0(((lh8) this.e.invoke()).a());
        kxh kxhVar = this.o;
        dyh dyhVarY = uhj.y(kxhVar);
        Set setA = dyhVarY != null ? dyhVarY.a() : null;
        if (setA == null) {
            setA = jaa.b;
        }
        linkedHashSetP0.addAll(setA);
        if (((kns) this.n).a.isEnum()) {
            linkedHashSetP0.addAll(iz4.j(k2x.c, k2x.a));
        }
        opv opvVar = this.b;
        linkedHashSetP0.addAll(((pl5) ((y2y) ((b00) opvVar.b).o)).g(kxhVar, opvVar));
        return linkedHashSetP0;
    }

    @Override // defpackage.byh
    public final void j(ckl cklVar, ArrayList arrayList) {
        opv opvVar = this.b;
        ((pl5) ((y2y) ((b00) opvVar.b).o)).d(this.o, cklVar, arrayList, opvVar);
    }

    @Override // defpackage.byh
    public final lh8 k() {
        return new cn4(this.n, x4h.u);
    }

    @Override // defpackage.byh
    public final void m(LinkedHashSet linkedHashSet, ckl cklVar) {
        kxh kxhVar = this.o;
        dyh dyhVarY = uhj.y(kxhVar);
        linkedHashSet.addAll(psg.a0(cklVar, dyhVarY == null ? jaa.b : CollectionsKt.Q0(dyhVarY.b(cklVar, y3n.WHEN_GET_SUPER_MEMBERS)), linkedHashSet, kxhVar, ((b1n) ((a1n) ((b00) this.b.b).l)).d));
        if (((kns) this.n).a.isEnum()) {
            if (cklVar.equals(k2x.c)) {
                linkedHashSet.add(c0f.w(kxhVar));
            } else if (cklVar.equals(k2x.a)) {
                linkedHashSet.add(c0f.x(kxhVar));
            }
        }
    }

    @Override // defpackage.byh
    public final void n(ckl cklVar, ArrayList arrayList) {
        fkr fkrVarV;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        mbh mbhVar = new mbh(cklVar, (byte) 1);
        kxh kxhVar = this.o;
        keh.C(a.c(kxhVar), gjk.j, new cyh(kxhVar, linkedHashSet, mbhVar));
        boolean zIsEmpty = arrayList.isEmpty();
        opv opvVar = this.b;
        if (zIsEmpty) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : linkedHashSet) {
                ekr ekrVarV = v((ekr) obj);
                Object arrayList2 = linkedHashMap.get(ekrVarV);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(ekrVarV, arrayList2);
                }
                ((List) arrayList2).add(obj);
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                oz4.w(arrayList3, psg.a0(cklVar, (Collection) ((Map.Entry) it.next()).getValue(), arrayList, kxhVar, ((b1n) ((a1n) ((b00) opvVar.b).l)).d));
            }
            arrayList.addAll(arrayList3);
        } else {
            arrayList.addAll(psg.a0(cklVar, linkedHashSet, arrayList, kxhVar, ((b1n) ((a1n) ((b00) opvVar.b).l)).d));
        }
        if (((kns) this.n).a.isEnum() && cklVar.equals(k2x.b) && (fkrVarV = c0f.v(kxhVar)) != null) {
            arrayList.add(fkrVarV);
        }
    }

    @Override // defpackage.byh
    public final Set o(g69 g69Var) {
        g69Var.getClass();
        LinkedHashSet linkedHashSetP0 = CollectionsKt.P0(((lh8) this.e.invoke()).c());
        x4h x4hVar = x4h.v;
        kxh kxhVar = this.o;
        keh.C(a.c(kxhVar), gjk.j, new cyh(kxhVar, linkedHashSetP0, x4hVar));
        if (((kns) this.n).a.isEnum()) {
            linkedHashSetP0.add(k2x.b);
        }
        return linkedHashSetP0;
    }

    @Override // defpackage.byh
    public final eh8 q() {
        return this.o;
    }
}
