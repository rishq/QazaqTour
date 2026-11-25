package defpackage;

import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class hj6 {
    public static final hj6 b = new hj6();
    public final Map a = Collections.synchronizedMap(new WeakHashMap());

    public final zl8 a(ej6 ej6Var) {
        Map map = this.a;
        map.getClass();
        Object zl8Var = map.get(ej6Var);
        if (zl8Var == null) {
            zl8Var = ej6Var instanceof fj6 ? ((fj6) ej6Var).a : new zl8(ej6Var.toString());
            map.put(ej6Var, zl8Var);
        }
        return (zl8) zl8Var;
    }
}
