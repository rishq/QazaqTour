package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class sc5 {
    public static final LinkedHashSet a;

    static {
        Set<l5r> set = l5r.NUMBER_TYPES;
        ckl cklVar = k2x.a;
        ArrayList arrayList = new ArrayList(jz4.q(10, set));
        for (l5r l5rVar : set) {
            l5rVar.getClass();
            arrayList.add(k2x.k.a(l5rVar.getTypeName()));
        }
        ArrayList arrayListT0 = CollectionsKt.t0(CollectionsKt.t0(CollectionsKt.t0(arrayList, j2x.f.i()), j2x.h.i()), j2x.j.i());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = arrayListT0.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(oie.L((evd) it.next()));
        }
        a = linkedHashSet;
    }
}
