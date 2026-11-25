package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class tww {
    public static final ArrayList a;
    public static final ArrayList b;
    public static final Map c;
    public static final LinkedHashMap d;
    public static final Set e;
    public static final Set f;
    public static final pww g;
    public static final Map h;
    public static final LinkedHashMap i;
    public static final HashSet j;
    public static final LinkedHashMap k;

    static {
        Set<String> setA0 = w52.a0(new String[]{"containsAll", "removeAll", "retainAll"});
        ArrayList arrayList = new ArrayList(jz4.q(10, setA0));
        for (String str : setA0) {
            String desc = vch.BOOLEAN.getDesc();
            desc.getClass();
            arrayList.add(u4u.d("java/util/Collection", str, "Ljava/util/Collection;", desc));
        }
        a = arrayList;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((pww) it.next()).e);
        }
        b = arrayList2;
        ArrayList arrayList3 = a;
        ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((pww) it2.next()).b.b());
        }
        vch vchVar = vch.BOOLEAN;
        String desc2 = vchVar.getDesc();
        desc2.getClass();
        pww pwwVarD = u4u.d("java/util/Collection", "contains", "Ljava/lang/Object;", desc2);
        sww swwVar = sww.FALSE;
        Pair pair = new Pair(pwwVarD, swwVar);
        String desc3 = vchVar.getDesc();
        desc3.getClass();
        Pair pair2 = new Pair(u4u.d("java/util/Collection", "remove", "Ljava/lang/Object;", desc3), swwVar);
        String desc4 = vchVar.getDesc();
        desc4.getClass();
        Pair pair3 = new Pair(u4u.d("java/util/Map", "containsKey", "Ljava/lang/Object;", desc4), swwVar);
        String desc5 = vchVar.getDesc();
        desc5.getClass();
        Pair pair4 = new Pair(u4u.d("java/util/Map", "containsValue", "Ljava/lang/Object;", desc5), swwVar);
        String desc6 = vchVar.getDesc();
        desc6.getClass();
        Pair pair5 = new Pair(u4u.d("java/util/Map", "remove", "Ljava/lang/Object;Ljava/lang/Object;", desc6), swwVar);
        Pair pair6 = new Pair(u4u.d("java/util/Map", "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), sww.MAP_GET_OR_DEFAULT);
        pww pwwVarD2 = u4u.d("java/util/Map", "get", "Ljava/lang/Object;", "Ljava/lang/Object;");
        sww swwVar2 = sww.NULL;
        Pair pair7 = new Pair(pwwVarD2, swwVar2);
        Pair pair8 = new Pair(u4u.d("java/util/Map", "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), swwVar2);
        vch vchVar2 = vch.INT;
        String desc7 = vchVar2.getDesc();
        desc7.getClass();
        pww pwwVarD3 = u4u.d("java/util/List", "indexOf", "Ljava/lang/Object;", desc7);
        sww swwVar3 = sww.INDEX;
        Pair pair9 = new Pair(pwwVarD3, swwVar3);
        String desc8 = vchVar2.getDesc();
        desc8.getClass();
        Map mapE = sjk.e(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, new Pair(u4u.d("java/util/List", "lastIndexOf", "Ljava/lang/Object;", desc8), swwVar3));
        c = mapE;
        LinkedHashMap linkedHashMap = new LinkedHashMap(rjk.a(mapE.size()));
        for (Map.Entry entry : mapE.entrySet()) {
            linkedHashMap.put(((pww) entry.getKey()).e, entry.getValue());
        }
        d = linkedHashMap;
        LinkedHashSet linkedHashSetH = nuv.h(c.keySet(), a);
        ArrayList arrayList5 = new ArrayList(jz4.q(10, linkedHashSetH));
        Iterator it3 = linkedHashSetH.iterator();
        while (it3.hasNext()) {
            arrayList5.add(((pww) it3.next()).b);
        }
        e = CollectionsKt.Q0(arrayList5);
        ArrayList arrayList6 = new ArrayList(jz4.q(10, linkedHashSetH));
        Iterator it4 = linkedHashSetH.iterator();
        while (it4.hasNext()) {
            arrayList6.add(((pww) it4.next()).e);
        }
        f = CollectionsKt.Q0(arrayList6);
        vch vchVar3 = vch.INT;
        String desc9 = vchVar3.getDesc();
        desc9.getClass();
        pww pwwVarD4 = u4u.d("java/util/List", "removeAt", desc9, "Ljava/lang/Object;");
        g = pwwVarD4;
        ckl cklVar = uao.w;
        String desc10 = vch.BYTE.getDesc();
        desc10.getClass();
        Pair pair10 = new Pair(new pww("java/lang/Number", cklVar, "", desc10), ckl.e("byteValue"));
        ckl cklVar2 = uao.v;
        String desc11 = vch.SHORT.getDesc();
        desc11.getClass();
        Pair pair11 = new Pair(new pww("java/lang/Number", cklVar2, "", desc11), ckl.e("shortValue"));
        ckl cklVar3 = uao.u;
        String desc12 = vchVar3.getDesc();
        desc12.getClass();
        Pair pair12 = new Pair(new pww("java/lang/Number", cklVar3, "", desc12), ckl.e("intValue"));
        ckl cklVar4 = uao.t;
        String desc13 = vch.LONG.getDesc();
        desc13.getClass();
        Pair pair13 = new Pair(new pww("java/lang/Number", cklVar4, "", desc13), ckl.e("longValue"));
        ckl cklVar5 = uao.s;
        String desc14 = vch.FLOAT.getDesc();
        desc14.getClass();
        Pair pair14 = new Pair(new pww("java/lang/Number", cklVar5, "", desc14), ckl.e("floatValue"));
        ckl cklVar6 = uao.r;
        String desc15 = vch.DOUBLE.getDesc();
        desc15.getClass();
        Pair pair15 = new Pair(new pww("java/lang/Number", cklVar6, "", desc15), ckl.e("doubleValue"));
        Pair pair16 = new Pair(pwwVarD4, ckl.e("remove"));
        String desc16 = vchVar3.getDesc();
        desc16.getClass();
        String desc17 = vch.CHAR.getDesc();
        desc17.getClass();
        Map mapE2 = sjk.e(pair10, pair11, pair12, pair13, pair14, pair15, pair16, new Pair(u4u.d("java/lang/CharSequence", "get", desc16, desc17), ckl.e("charAt")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicInteger", "load", "", "I"), ckl.e("get")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicInteger", "store", "I", "V"), ckl.e("set")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicInteger", "exchange", "I", "I"), ckl.e("getAndSet")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicInteger", "fetchAndAdd", "I", "I"), ckl.e("getAndAdd")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicInteger", "addAndFetch", "I", "I"), ckl.e("addAndGet")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicLong", "load", "", "J"), ckl.e("get")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicLong", "store", "J", "V"), ckl.e("set")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicLong", "exchange", "J", "J"), ckl.e("getAndSet")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicLong", "fetchAndAdd", "J", "J"), ckl.e("getAndAdd")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicLong", "addAndFetch", "J", "J"), ckl.e("addAndGet")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicBoolean", "load", "", "Z"), ckl.e("get")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicBoolean", "store", "Z", "V"), ckl.e("set")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicBoolean", "exchange", "Z", "Z"), ckl.e("getAndSet")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicReference", "load", "", "Ljava/lang/Object;"), ckl.e("get")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicReference", "store", "Ljava/lang/Object;", "V"), ckl.e("set")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicReference", "exchange", "Ljava/lang/Object;", "Ljava/lang/Object;"), ckl.e("getAndSet")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicIntegerArray", "loadAt", "I", "I"), ckl.e("get")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicIntegerArray", "storeAt", "II", "V"), ckl.e("set")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicIntegerArray", "exchangeAt", "II", "I"), ckl.e("getAndSet")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicIntegerArray", "compareAndSetAt", "III", "Z"), ckl.e("compareAndSet")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicIntegerArray", "fetchAndAddAt", "II", "I"), ckl.e("getAndAdd")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicIntegerArray", "addAndFetchAt", "II", "I"), ckl.e("addAndGet")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicLongArray", "loadAt", "I", "J"), ckl.e("get")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicLongArray", "storeAt", "IJ", "V"), ckl.e("set")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicLongArray", "exchangeAt", "IJ", "J"), ckl.e("getAndSet")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicLongArray", "compareAndSetAt", "IJJ", "Z"), ckl.e("compareAndSet")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicLongArray", "fetchAndAddAt", "IJ", "J"), ckl.e("getAndAdd")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicLongArray", "addAndFetchAt", "IJ", "J"), ckl.e("addAndGet")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicReferenceArray", "loadAt", "I", "Ljava/lang/Object;"), ckl.e("get")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicReferenceArray", "storeAt", "ILjava/lang/Object;", "V"), ckl.e("set")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicReferenceArray", "exchangeAt", "ILjava/lang/Object;", "Ljava/lang/Object;"), ckl.e("getAndSet")), new Pair(u4u.d("java/util/concurrent/atomic/AtomicReferenceArray", "compareAndSetAt", "ILjava/lang/Object;Ljava/lang/Object;", "Z"), ckl.e("compareAndSet")));
        h = mapE2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(rjk.a(mapE2.size()));
        for (Map.Entry entry2 : mapE2.entrySet()) {
            linkedHashMap2.put(((pww) entry2.getKey()).e, entry2.getValue());
        }
        i = linkedHashMap2;
        Map map = h;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : map.entrySet()) {
            pww pwwVar = (pww) entry3.getKey();
            ckl cklVar7 = (ckl) entry3.getValue();
            String str2 = pwwVar.a;
            String str3 = pwwVar.c;
            String str4 = pwwVar.d;
            cklVar7.getClass();
            str3.getClass();
            str4.getClass();
            linkedHashSet.add(str2 + CoreConstants.DOT + (cklVar7 + CoreConstants.LEFT_PARENTHESIS_CHAR + str3 + CoreConstants.RIGHT_PARENTHESIS_CHAR + str4));
        }
        Set setKeySet = h.keySet();
        HashSet hashSet = new HashSet();
        Iterator it5 = setKeySet.iterator();
        while (it5.hasNext()) {
            hashSet.add(((pww) it5.next()).b);
        }
        j = hashSet;
        Set<Map.Entry> setEntrySet = h.entrySet();
        ArrayList<Pair> arrayList7 = new ArrayList(jz4.q(10, setEntrySet));
        for (Map.Entry entry4 : setEntrySet) {
            arrayList7.add(new Pair(((pww) entry4.getKey()).b, entry4.getValue()));
        }
        int iA = rjk.a(jz4.q(10, arrayList7));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iA);
        for (Pair pair17 : arrayList7) {
            linkedHashMap3.put((ckl) pair17.c, (ckl) pair17.b);
        }
        k = linkedHashMap3;
    }
}
