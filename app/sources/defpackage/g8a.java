package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class g8a {
    public final r3y a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final ConcurrentHashMap c = new ConcurrentHashMap();
    public final ConcurrentHashMap d = new ConcurrentHashMap();
    public final v2y e = myh.b(new p37(this, 21));

    public g8a(r3y r3yVar) {
        this.a = r3yVar;
    }

    public final LinkedHashMap a() {
        LinkedHashMap linkedHashMap;
        synchronized (this.b) {
            try {
                Set setEntrySet = this.b.entrySet();
                setEntrySet.getClass();
                Set<Map.Entry> set = setEntrySet;
                int iA = rjk.a(jz4.q(10, set));
                if (iA < 16) {
                    iA = 16;
                }
                linkedHashMap = new LinkedHashMap(iA);
                for (Map.Entry entry : set) {
                    Object key = entry.getKey();
                    key.getClass();
                    Set set2 = v6a.a;
                    linkedHashMap.put("emb.usage." + ((String) key), String.valueOf(((Number) entry.getValue()).intValue()));
                }
                this.b.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        ConcurrentHashMap concurrentHashMap = this.c;
        Map mapM = sjk.m(concurrentHashMap);
        concurrentHashMap.clear();
        LinkedHashMap linkedHashMapH = sjk.h(linkedHashMap, mapM);
        ConcurrentHashMap concurrentHashMap2 = this.d;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(rjk.a(concurrentHashMap2.size()));
        for (Map.Entry entry2 : concurrentHashMap2.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), String.valueOf(((AtomicInteger) entry2.getValue()).get()));
        }
        concurrentHashMap2.clear();
        return sjk.h(sjk.h(linkedHashMapH, linkedHashMap2), (Map) this.e.getValue());
    }

    public final void b(String str) {
        synchronized (this.b) {
            try {
                ConcurrentHashMap concurrentHashMap = this.b;
                Integer num = (Integer) concurrentHashMap.get(str);
                concurrentHashMap.put(str, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(String str, vq1 vq1Var) {
        Object objPutIfAbsent;
        vq1Var.getClass();
        String strConcat = "emb.private.".concat("applied_limit." + str + "." + vq1Var.getAttributeName());
        ConcurrentHashMap concurrentHashMap = this.d;
        Object atomicInteger = concurrentHashMap.get(strConcat);
        if (atomicInteger == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(strConcat, (atomicInteger = new AtomicInteger(0)))) != null) {
            atomicInteger = objPutIfAbsent;
        }
        ((AtomicInteger) atomicInteger).incrementAndGet();
    }
}
