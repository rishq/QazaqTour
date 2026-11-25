package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class xw {
    public static final HashMap a;

    static {
        HashMap map = new HashMap();
        map.put("default", mk8.a);
        map.put("sum", wpx.a);
        map.put("last_value", rqh.a);
        map.put("drop", ot9.a);
        m7b m7bVar = m7b.b;
        map.put("explicit_bucket_histogram", m7bVar);
        map.put("base2_exponential_bucket_histogram", u13.a);
        HashMap map2 = new HashMap();
        a = map2;
        map2.put(mk8.class, "default");
        map2.put(wpx.class, "sum");
        map2.put(rqh.class, "last_value");
        map2.put(ot9.class, "drop");
        map2.put(m7bVar.getClass(), "explicit_bucket_histogram");
        map2.put(u13.class, "base2_exponential_bucket_histogram");
    }

    public static String a(ww wwVar) {
        String str = (String) a.get(wwVar.getClass());
        if (str != null) {
            return str;
        }
        k530.f("Unrecognized aggregation ".concat(wwVar.getClass().getName()));
        return null;
    }
}
