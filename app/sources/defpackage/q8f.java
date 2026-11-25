package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class q8f {
    public static Map a(p8f p8fVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator itB = p8fVar.b();
        while (itB.hasNext()) {
            Object objA = p8fVar.a(itB.next());
            Object clsVar = linkedHashMap.get(objA);
            if (clsVar == null && !linkedHashMap.containsKey(objA)) {
                clsVar = new cls();
            }
            cls clsVar2 = (cls) clsVar;
            clsVar2.b++;
            linkedHashMap.put(objA, clsVar2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            entry.getClass();
            if ((entry instanceof efh) && !(entry instanceof hfh)) {
                p310.h(entry, "kotlin.collections.MutableMap.MutableEntry");
                throw null;
            }
            try {
                entry.setValue(Integer.valueOf(((cls) entry.getValue()).b));
            } catch (ClassCastException e) {
                Intrinsics.i(e, p310.class.getName());
                throw e;
            }
        }
        return p310.c(linkedHashMap);
    }
}
