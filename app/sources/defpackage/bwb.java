package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bwb extends xp implements c4e {
    @Override // defpackage.c4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        vvb vvbVar;
        List list = (List) obj;
        List list2 = (List) obj2;
        List list3 = (List) obj3;
        a9b a9bVar = (a9b) obj4;
        ((cwb) this.receiver).getClass();
        if (!list3.isEmpty() && a9bVar != null) {
            long j = a9bVar.a;
            list.getClass();
            list2.getClass();
            List list4 = list2;
            u52 u52VarT0 = CollectionsKt.T0(list4);
            int iA = rjk.a(jz4.q(10, u52VarT0));
            if (iA < 16) {
                iA = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
            Iterator it = u52VarT0.iterator();
            while (true) {
                s3 s3Var = (s3) it;
                if (!((Iterator) s3Var.d).hasNext()) {
                    break;
                }
                IndexedValue indexedValue = (IndexedValue) s3Var.next();
                linkedHashMap.put(new v30(((l6i) indexedValue.b).a.c.b), Integer.valueOf(indexedValue.a));
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Iterator it2 = list.iterator();
            while (true) {
                Integer numValueOf = null;
                if (!it2.hasNext()) {
                    break;
                }
                List list5 = (List) it2.next();
                ArrayList<v30> arrayList = new ArrayList();
                for (Object obj6 : list5) {
                    v30 v30Var = (v30) obj6;
                    long j2 = v30Var.a;
                    if (linkedHashMap.containsKey(v30Var)) {
                        arrayList.add(obj6);
                    }
                }
                Iterator it3 = arrayList.iterator();
                if (it3.hasNext()) {
                    v30 v30Var2 = (v30) it3.next();
                    long j3 = v30Var2.a;
                    numValueOf = Integer.valueOf(((Number) sjk.c(v30Var2, linkedHashMap)).intValue());
                    while (it3.hasNext()) {
                        v30 v30Var3 = (v30) it3.next();
                        long j4 = v30Var3.a;
                        Integer numValueOf2 = Integer.valueOf(((Number) sjk.c(v30Var3, linkedHashMap)).intValue());
                        if (numValueOf.compareTo(numValueOf2) > 0) {
                            numValueOf = numValueOf2;
                        }
                    }
                }
                if (numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    for (v30 v30Var4 : arrayList) {
                        long j5 = v30Var4.a;
                        Integer num = (Integer) linkedHashMap2.get(v30Var4);
                        linkedHashMap2.put(v30Var4, Integer.valueOf(Math.min(iIntValue, num != null ? num.intValue() : Integer.MAX_VALUE)));
                    }
                }
            }
            if (linkedHashMap2.containsKey(new v30(j))) {
                Integer num2 = (Integer) linkedHashMap2.get(new v30(a9bVar.b));
                ArrayList arrayList2 = new ArrayList();
                for (Object obj7 : list4) {
                    if (linkedHashMap2.containsKey(new v30(((l6i) obj7).a.c.b))) {
                        arrayList2.add(obj7);
                    }
                }
                vvbVar = new vvb(j, isg.c0(CollectionsKt.B0(arrayList2, ed5.a(new yb8(linkedHashMap2, num2, (byte) 22), new e49(linkedHashMap2, (byte) 0), new z64(a9bVar, (byte) 28)))));
            } else {
                vvbVar = null;
            }
            if (vvbVar != null) {
                return vvbVar;
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj8 : list4) {
                if (list3.contains(new v30(((l6i) obj8).a.c.b))) {
                    arrayList3.add(obj8);
                }
            }
            if (arrayList3.isEmpty()) {
                arrayList3 = null;
            }
            vvb vvbVar2 = arrayList3 != null ? new vvb(j, isg.c0(arrayList3)) : null;
            if (vvbVar2 != null) {
                return vvbVar2;
            }
        }
        return tvb.a;
    }
}
