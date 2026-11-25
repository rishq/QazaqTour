package defpackage;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zgl extends ebo {
    public static final jq5 e = jq5.OPTIONAL;

    public static zgl j() {
        return new zgl(new TreeMap(ebo.c));
    }

    public static zgl k(lq5 lq5Var) {
        TreeMap treeMap = new TreeMap(ebo.c);
        for (er2 er2Var : lq5Var.c()) {
            Set<jq5> setD = lq5Var.d(er2Var);
            ArrayMap arrayMap = new ArrayMap();
            for (jq5 jq5Var : setD) {
                arrayMap.put(jq5Var, lq5Var.h(er2Var, jq5Var));
            }
            treeMap.put(er2Var, arrayMap);
        }
        return new zgl(treeMap);
    }

    public final void l(er2 er2Var, jq5 jq5Var, Object obj) {
        jq5 jq5Var2;
        TreeMap treeMap = this.b;
        Map map = (Map) treeMap.get(er2Var);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            treeMap.put(er2Var, arrayMap);
            arrayMap.put(jq5Var, obj);
            return;
        }
        jq5 jq5Var3 = (jq5) Collections.min(map.keySet());
        if (Objects.equals(map.get(jq5Var3), obj) || jq5Var3 != (jq5Var2 = jq5.REQUIRED) || jq5Var != jq5Var2) {
            map.put(jq5Var, obj);
            return;
        }
        StringBuilder sb = new StringBuilder("Option values conflicts: ");
        sb.append(er2Var.a);
        sb.append(", existing value (");
        sb.append(jq5Var3);
        Object obj2 = map.get(jq5Var3);
        sb.append(")=");
        sb.append(obj2);
        sb.append(", conflicting (");
        sb.append(jq5Var);
        sb.append(")=");
        sb.append(obj);
        throw new IllegalArgumentException(sb.toString());
    }

    public final void n(er2 er2Var, Object obj) {
        l(er2Var, e, obj);
    }
}
