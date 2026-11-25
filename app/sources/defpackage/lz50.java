package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class lz50 {
    public static b140 a(Object obj) {
        if (obj == null) {
            return b140.q1;
        }
        if (obj instanceof String) {
            return new j240((String) obj);
        }
        if (obj instanceof Double) {
            return new ow30((Double) obj);
        }
        if (obj instanceof Long) {
            return new ow30(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new ow30(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new dv30((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                k530.l("Invalid value type");
                return null;
            }
            cu30 cu30Var = new cu30();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                cu30Var.p(a(it.next()));
            }
            return cu30Var;
        }
        p040 p040Var = new p040();
        Map map = (Map) obj;
        for (Object string : map.keySet()) {
            b140 b140VarA = a(map.get(string));
            if (string != null) {
                if (!(string instanceof String)) {
                    string = string.toString();
                }
                p040Var.u((String) string, b140VarA);
            }
        }
        return p040Var;
    }

    public static b140 b(n760 n760Var) {
        if (n760Var == null) {
            return b140.p1;
        }
        int i = un60.a[n760Var.n().ordinal()];
        if (i == 1) {
            return n760Var.u() ? new j240(n760Var.p()) : b140.w1;
        }
        if (i == 2) {
            return n760Var.t() ? new ow30(Double.valueOf(n760Var.m())) : new ow30(null);
        }
        if (i == 3) {
            return n760Var.s() ? new dv30(Boolean.valueOf(n760Var.r())) : new dv30(null);
        }
        if (i != 4) {
            if (i != 5) {
                k530.f("Invalid entity: ".concat(String.valueOf(n760Var)));
                return null;
            }
            k530.l("Unknown type found. Cannot convert entity");
            return null;
        }
        List listQ = n760Var.q();
        ArrayList arrayList = new ArrayList();
        Iterator it = listQ.iterator();
        while (it.hasNext()) {
            arrayList.add(b((n760) it.next()));
        }
        return new c340(n760Var.o(), arrayList);
    }

    public static final void c(StringBuilder sb, Iterator it, String str) {
        try {
            if (it.hasNext()) {
                Object next = it.next();
                Objects.requireNonNull(next);
                sb.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                while (it.hasNext()) {
                    sb.append((CharSequence) str);
                    Object next2 = it.next();
                    Objects.requireNonNull(next2);
                    sb.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                }
            }
        } catch (IOException e) {
            k530.h(e);
        }
    }
}
