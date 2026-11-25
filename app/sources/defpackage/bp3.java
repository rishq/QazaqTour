package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class bp3 {
    public static final bp3 b = new bp3(null);
    public final Map a;

    public bp3(jkh jkhVar) {
        Map linkedHashMap;
        if (jkhVar != null) {
            ArrayList arrayList = jkhVar.a;
            int iA = rjk.a(jz4.q(10, arrayList));
            linkedHashMap = new LinkedHashMap(iA < 16 ? 16 : iA);
            for (Object obj : arrayList) {
                linkedHashMap.put(((xjh) obj).f(), obj);
            }
        } else {
            linkedHashMap = null;
        }
        if (linkedHashMap == null) {
            linkedHashMap = aaa.b;
            linkedHashMap.getClass();
        }
        this.a = linkedHashMap;
    }
}
