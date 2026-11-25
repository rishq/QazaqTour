package defpackage;

import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t44 {
    public static final t44 b;
    public static final t44 c;
    public final LinkedHashSet a;

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new a7i(0));
        b = new t44(linkedHashSet);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(new a7i(1));
        c = new t44(linkedHashSet2);
    }

    public t44(LinkedHashSet linkedHashSet) {
        this.a = linkedHashSet;
    }

    public final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        for (a7i a7iVar : this.a) {
            List<i34> listUnmodifiableList = Collections.unmodifiableList(arrayList2);
            a7iVar.getClass();
            ArrayList arrayList3 = new ArrayList();
            for (i34 i34Var : listUnmodifiableList) {
                oo3.w("The camera info doesn't contain internal implementation.", i34Var instanceof i34);
                if (i34Var.f() == a7iVar.a) {
                    arrayList3.add(i34Var);
                }
            }
            arrayList2 = arrayList3;
        }
        arrayList2.retainAll(arrayList);
        return arrayList2;
    }

    public final Integer b() {
        Integer num = null;
        for (a7i a7iVar : this.a) {
            if (a7iVar instanceof a7i) {
                Integer numValueOf = Integer.valueOf(a7iVar.a);
                if (num == null) {
                    num = numValueOf;
                } else if (!num.equals(numValueOf)) {
                    k530.f("Multiple conflicting lens facing requirements exist.");
                    return null;
                }
            }
        }
        return num;
    }

    public final k34 c(LinkedHashSet linkedHashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((k34) it.next()).a());
        }
        ArrayList arrayListA = a(arrayList);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            k34 k34Var = (k34) it2.next();
            if (arrayListA.contains(k34Var.a())) {
                linkedHashSet2.add(k34Var);
            }
        }
        Iterator it3 = linkedHashSet2.iterator();
        if (it3.hasNext()) {
            return (k34) it3.next();
        }
        StringBuilder sb = new StringBuilder("Cams:");
        sb.append(linkedHashSet.size());
        Iterator it4 = linkedHashSet.iterator();
        while (it4.hasNext()) {
            i34 i34VarG = ((k34) it4.next()).g();
            sb.append(" Id:" + i34VarG.c() + "  Lens:" + i34VarG.f());
        }
        String string = sb.toString();
        LinkedHashSet<a7i> linkedHashSet3 = this.a;
        StringBuilder sb2 = new StringBuilder(fbu.f(linkedHashSet3.size(), "PhyId:null  Filters:"));
        for (a7i a7iVar : linkedHashSet3) {
            sb2.append(" Id:");
            a7iVar.getClass();
            sb2.append(a7i.b);
            if (a7iVar instanceof a7i) {
                sb2.append(" LensFilter:");
                sb2.append((int) a7iVar.a);
            }
        }
        k530.l(u.j("No available camera can be found. ", string, ServerSentEventKt.SPACE, sb2.toString()));
        return null;
    }
}
