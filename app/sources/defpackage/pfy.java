package defpackage;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pfy {
    public final Map a;
    public final LinkedHashMap b = new LinkedHashMap();

    public pfy(LinkedHashMap linkedHashMap) {
        this.a = linkedHashMap;
    }

    public final void a(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        if (!z) {
            if (StringsKt.T(str2)) {
                return;
            }
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (lowerCase.equals("null")) {
                return;
            }
        }
        this.b.put(str, str2);
    }

    public final LinkedHashMap b() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map map = this.a;
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        linkedHashMap.putAll(this.b);
        return linkedHashMap;
    }
}
