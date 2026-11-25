package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q56 {
    public final Map a;

    public q56(Map map) {
        this.a = map;
    }

    public final d26 a(d26 d26Var) {
        d26Var.getClass();
        List list = (List) this.a.get(Long.valueOf(d26Var.getUserRemoteId()));
        if (list != null) {
            Iterator it = list.iterator();
            d26 d26VarCopyWithUpdate = d26Var;
            while (it.hasNext()) {
                d26VarCopyWithUpdate = d26VarCopyWithUpdate.copyWithUpdate((f36) it.next());
            }
            if (d26VarCopyWithUpdate != null) {
                return d26VarCopyWithUpdate;
            }
        }
        return d26Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q56) && this.a.equals(((q56) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ConnectionsUpdateMap(updateMap=" + this.a + ")";
    }
}
