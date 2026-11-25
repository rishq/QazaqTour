package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rnq implements sy0, xa0 {
    public final Boolean a;
    public final Long b;
    public final qp0 c;
    public final sp0 d;

    public rnq(Boolean bool, Long l, qp0 qp0Var, sp0 sp0Var) {
        this.a = bool;
        this.b = l;
        this.c = qp0Var;
        this.d = sp0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("has description", new gc0(this.a.booleanValue()));
        linkedHashMapW.put("poi id", new jz0(this.b.longValue()));
        qp0 qp0Var = this.c;
        if (qp0Var != null) {
            linkedHashMapW.put("poi page entry point", new sz0(qp0Var.getAnalyticsValue()));
        }
        sp0 sp0Var = this.d;
        if (sp0Var != null) {
            linkedHashMapW.put("poi section", new sz0(sp0Var.getAnalyticsValue()));
        }
        gb0Var.b("poi page section viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("PoiPageSectionViewed : ", sjk.e(new Pair("has_description", this.a), new Pair("has_metadata", null), new Pair("poi_id", this.b), new Pair("poi_page_entry_point", this.c), new Pair("poi_section", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rnq)) {
            return false;
        }
        rnq rnqVar = (rnq) obj;
        return this.a.equals(rnqVar.a) && this.b.equals(rnqVar.b) && this.c == rnqVar.c && this.d == rnqVar.d;
    }

    public final int hashCode() {
        int iE = coi.e(this.b, this.a.hashCode() * 961, 31);
        qp0 qp0Var = this.c;
        int iHashCode = (iE + (qp0Var == null ? 0 : qp0Var.hashCode())) * 31;
        sp0 sp0Var = this.d;
        return iHashCode + (sp0Var != null ? sp0Var.hashCode() : 0);
    }

    public final String toString() {
        return "PoiPageSectionViewedEvent(has_description=" + this.a + ", has_metadata=null, poi_id=" + this.b + ", poi_page_entry_point=" + this.c + ", poi_section=" + this.d + ")";
    }
}
