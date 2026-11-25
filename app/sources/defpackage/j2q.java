package defpackage;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class j2q implements Serializable {
    public final HashMap b;

    public j2q(HashMap map) {
        HashMap map2 = new HashMap();
        this.b = map2;
        map2.putAll(map);
    }

    private final Object writeReplace() throws ObjectStreamException {
        if (qp6.a.contains(this)) {
            return null;
        }
        try {
            return new i2q(this.b);
        } catch (Throwable th) {
            qp6.a(this, th);
            return null;
        }
    }

    public final void a(y6 y6Var, List list) {
        HashMap map = this.b;
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            list.getClass();
            if (!map.containsKey(y6Var)) {
                map.put(y6Var, new ArrayList(list));
                return;
            }
            List list2 = (List) map.get(y6Var);
            if (list2 == null) {
                return;
            }
            list2.addAll(list);
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }

    public j2q() {
        this.b = new HashMap();
    }
}
