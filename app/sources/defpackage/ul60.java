package defpackage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ul60 extends ql60 {
    public static final /* synthetic */ int b = 0;

    static {
        tl60.a(Collections.EMPTY_MAP);
    }

    @Override // defpackage.wl60
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Map g() {
        Map map = this.a;
        LinkedHashMap linkedHashMapB = zu50.b(map.size());
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMapB.put(entry.getKey(), ((wl60) entry.getValue()).g());
        }
        return Collections.unmodifiableMap(linkedHashMapB);
    }
}
