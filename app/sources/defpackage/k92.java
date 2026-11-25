package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class k92 {
    public final String a;

    public static LinkedHashMap a(String str, l92 l92Var) {
        str.getClass();
        Map mapE = sjk.e(new Pair("emb.attachment_id", str), new Pair("emb.attachment_error_code", l92Var != null ? l92Var.name() : null));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapE.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    public abstract Map b();

    public abstract l92 c();

    public String d() {
        return this.a;
    }

    public String e() {
        return this.a;
    }
}
