package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hes extends lwx implements d4e {
    public /* synthetic */ List h;
    public /* synthetic */ Pair i;
    public /* synthetic */ boolean j;
    public /* synthetic */ Map k;
    public /* synthetic */ boolean l;
    public final /* synthetic */ o84 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hes(o84 o84Var, Continuation continuation) {
        super(6, continuation);
        this.m = o84Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        gg20 gg20Var;
        Object qnVar;
        Float fA;
        be beVar;
        Object onVar;
        ng20 ng20Var;
        List list = this.h;
        Pair pair = this.i;
        boolean z = this.j;
        Map map = this.k;
        boolean z2 = this.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        List list2 = (List) pair.b;
        List list3 = (List) pair.c;
        mn mnVar = (mn) this.m.j;
        List list4 = list == null ? y9a.b : list;
        mnVar.getClass();
        list4.getClass();
        list2.getClass();
        list3.getClass();
        map.getClass();
        List list5 = list3;
        int iA = rjk.a(jz4.q(10, list5));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Object obj2 : list5) {
            n3r n3rVar = (n3r) obj2;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (((be) entry.getValue()).a.equals(n3rVar.c)) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            linkedHashMap.put(obj2, linkedHashMap2);
        }
        Collection collectionValues = linkedHashMap.values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            oz4.w(arrayList, ((Map) it.next()).keySet());
        }
        Set setQ0 = CollectionsKt.Q0(arrayList);
        List list6 = list4;
        int iA2 = rjk.a(jz4.q(10, list6));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iA2 >= 16 ? iA2 : 16);
        Iterator it2 = list6.iterator();
        while (it2.hasNext()) {
            gg20 gg20Var2 = ((aek) it2.next()).c;
            linkedHashMap3.put(new vi20(gg20Var2.b), gg20Var2);
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, list6));
        Iterator it3 = list6.iterator();
        while (it3.hasNext()) {
            arrayList2.add(((aek) it3.next()).c);
        }
        ArrayList<gg20> arrayList3 = new ArrayList();
        for (Object obj3 : arrayList2) {
            if (!setQ0.contains(new vi20(((gg20) obj3).b))) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (gg20 gg20Var3 : arrayList3) {
            String str = gg20Var3.b;
            be beVar2 = (be) map.get(new vi20(str));
            Float fA2 = (beVar2 == null || (ng20Var = beVar2.b) == null) ? null : mn.a(ng20Var);
            if (beVar2 == null || fA2 == null) {
                si20 si20Var = gg20Var3.d;
                String str2 = gg20Var3.g;
                if (si20Var == si20.Deleted) {
                    onVar = null;
                } else {
                    String str3 = gg20Var3.h;
                    onVar = (str3 == null && si20Var == si20.Pending) ? new on(beVar2 != null ? beVar2.a : null, str) : new pn(str, str3, str2);
                }
            } else {
                onVar = new qn(str, beVar2.a, fA2.floatValue());
            }
            if (onVar != null) {
                arrayList4.add(onVar);
            }
        }
        ArrayList arrayList5 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            n3r n3rVar2 = (n3r) entry2.getKey();
            Map.Entry entry3 = (Map.Entry) CollectionsKt.e0(((Map) entry2.getValue()).entrySet());
            ng20 ng20Var2 = (entry3 == null || (beVar = (be) entry3.getValue()) == null) ? null : beVar.b;
            if (entry3 != null) {
                vi20 vi20Var = (vi20) entry3.getKey();
                String str4 = vi20Var.a;
                gg20Var = (gg20) linkedHashMap3.get(vi20Var);
            } else {
                gg20Var = null;
            }
            String str5 = gg20Var != null ? gg20Var.h : null;
            boolean z3 = ng20Var2 instanceof mg20;
            if (z3 && str5 != null) {
                qnVar = new pn(n3rVar2.a, str5, gg20Var.g);
            } else if (z3) {
                qnVar = new on(n3rVar2.c, n3rVar2.a);
            } else {
                qnVar = new qn(n3rVar2.a, n3rVar2.c, (ng20Var2 == null || (fA = mn.a(ng20Var2)) == null) ? 0.0f : fA.floatValue());
            }
            arrayList5.add(qnVar);
        }
        List<xm6> list7 = list2;
        ArrayList arrayList6 = new ArrayList(jz4.q(10, list7));
        for (xm6 xm6Var : list7) {
            arrayList6.add(new nn(xm6Var.b, xm6Var.a));
        }
        ArrayList arrayListS0 = CollectionsKt.s0(CollectionsKt.s0(arrayList4, arrayList5), arrayList6);
        boolean z4 = false;
        if (list != null && z) {
            int size = 5 - arrayListS0.size();
            if (size < 0) {
                size = 0;
            }
            if (size > 0) {
                z4 = true;
            }
        }
        return new sg20(arrayListS0, z4, z2);
    }

    @Override // defpackage.d4e
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
        hes hesVar = new hes(this.m, (Continuation) obj6);
        hesVar.h = (List) obj;
        hesVar.i = (Pair) obj2;
        hesVar.j = zBooleanValue;
        hesVar.k = (Map) obj4;
        hesVar.l = zBooleanValue2;
        return hesVar.invokeSuspend(Unit.a);
    }
}
