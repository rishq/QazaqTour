package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cab implements sy0, xa0 {
    public final mi0 a;
    public final Long b;
    public final es0 c;

    public cab(mi0 mi0Var, Long l, es0 es0Var) {
        mi0Var.getClass();
        es0Var.getClass();
        this.a = mi0Var;
        this.b = l;
        this.c = es0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("filter chip", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("filter chip index", new jz0(this.b.longValue()));
        linkedHashMapW.put("search origin", new sz0(this.c.getAnalyticsValue()));
        gb0Var.b("explore filter chip tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ExploreFilterChipTapped : ", sjk.e(new Pair("filter_chip", this.a), new Pair("filter_chip_index", this.b), new Pair("search_origin", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cab)) {
            return false;
        }
        cab cabVar = (cab) obj;
        return this.a == cabVar.a && this.b.equals(cabVar.b) && this.c == cabVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + coi.e(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "ExploreFilterChipTappedEvent(filter_chip=" + this.a + ", filter_chip_index=" + this.b + ", search_origin=" + this.c + ")";
    }
}
