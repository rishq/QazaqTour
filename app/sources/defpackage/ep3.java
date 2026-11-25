package defpackage;

import io.ktor.http.ContentDisposition;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ep3 {
    public static final Map a;
    public static final LinkedHashMap b;
    public static final Set c;
    public static final Set d;

    static {
        fvd fvdVar = j2x.j;
        Pair pair = new Pair(fvdVar.a(ckl.e("name")).i(), k2x.d);
        Pair pair2 = new Pair(fvdVar.a(ckl.e("ordinal")).i(), ckl.e("ordinal"));
        Pair pair3 = new Pair(j62.F(j2x.C, ContentDisposition.Parameters.Size), ckl.e(ContentDisposition.Parameters.Size));
        evd evdVar = j2x.G;
        Map mapE = sjk.e(pair, pair2, pair3, new Pair(j62.F(evdVar, ContentDisposition.Parameters.Size), ckl.e(ContentDisposition.Parameters.Size)), new Pair(j2x.e.a(ckl.e("length")).i(), ckl.e("length")), new Pair(j62.F(evdVar, "keys"), ckl.e("keySet")), new Pair(j62.F(evdVar, "values"), ckl.e("values")), new Pair(j62.F(evdVar, "entries"), ckl.e("entrySet")), new Pair(j62.F(j2x.a0, ContentDisposition.Parameters.Size), ckl.e("length")), new Pair(j62.F(j2x.b0, ContentDisposition.Parameters.Size), ckl.e("length")), new Pair(j62.F(j2x.c0, ContentDisposition.Parameters.Size), ckl.e("length")));
        a = mapE;
        Set<Map.Entry> setEntrySet = mapE.entrySet();
        ArrayList<Pair> arrayList = new ArrayList(jz4.q(10, setEntrySet));
        for (Map.Entry entry : setEntrySet) {
            arrayList.add(new Pair(((evd) entry.getKey()).a.g(), entry.getValue()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Pair pair4 : arrayList) {
            ckl cklVar = (ckl) pair4.c;
            Object arrayList2 = linkedHashMap.get(cklVar);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(cklVar, arrayList2);
            }
            ((List) arrayList2).add((ckl) pair4.b);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(rjk.a(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), CollectionsKt.P((Iterable) entry2.getValue()));
        }
        b = linkedHashMap2;
        Map map = a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : map.entrySet()) {
            String str = v6h.a;
            jn4 jn4VarG = v6h.g(((evd) entry3.getKey()).b().a);
            jn4VarG.getClass();
            linkedHashSet.add(jn4VarG.a().a((ckl) entry3.getValue()));
        }
        Set setKeySet = a.keySet();
        c = setKeySet;
        Set set = setKeySet;
        ArrayList arrayList3 = new ArrayList(jz4.q(10, set));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList3.add(((evd) it.next()).a.g());
        }
        d = CollectionsKt.Q0(arrayList3);
    }
}
