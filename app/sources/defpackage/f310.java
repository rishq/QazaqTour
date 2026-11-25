package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class f310 {
    public final LinkedHashMap a;

    public f310(LinkedHashMap linkedHashMap) {
        this.a = linkedHashMap;
    }

    public final f310 a() {
        LinkedHashMap linkedHashMap = this.a;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(rjk.a(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            c7h c7hVar = (c7h) entry.getValue();
            linkedHashMap2.put(key, new c7h(c7hVar.a, c7hVar.b, c7hVar.c, true, true));
        }
        return new f310(linkedHashMap2);
    }
}
