package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class s9c {
    public static final LinkedHashMap a;
    public static final Map b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        a = linkedHashMap;
        b(c2x.B, a("java.util.ArrayList", "java.util.LinkedList"));
        b(c2x.C, a("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
        b(c2x.D, a("java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"));
        evd evdVar = new evd("java.util.function.Function");
        b(new jn4(evdVar.b(), evdVar.a.g()), a("java.util.function.UnaryOperator"));
        evd evdVar2 = new evd("java.util.function.BiFunction");
        b(new jn4(evdVar2.b(), evdVar2.a.g()), a("java.util.function.BinaryOperator"));
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(new Pair(((jn4) entry.getKey()).a(), ((jn4) entry.getValue()).a()));
        }
        b = sjk.l(arrayList);
    }

    public static ArrayList a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            evd evdVar = new evd(str);
            arrayList.add(new jn4(evdVar.b(), evdVar.a.g()));
        }
        return arrayList;
    }

    public static void b(jn4 jn4Var, ArrayList arrayList) {
        for (Object obj : arrayList) {
            a.put(obj, jn4Var);
        }
    }
}
