package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bud implements sy0, xa0 {
    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("free cached map eligible", new gc0(false));
        gb0Var.b("forced offline transitioned", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ForcedOfflineTransitioned : ", rjk.b(new Pair("free_cached_map_eligible", Boolean.FALSE)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bud)) {
            return false;
        }
        Object obj2 = Boolean.FALSE;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return Boolean.FALSE.hashCode();
    }

    public final String toString() {
        return "ForcedOfflineTransitionedEvent(free_cached_map_eligible=" + Boolean.FALSE + ")";
    }
}
