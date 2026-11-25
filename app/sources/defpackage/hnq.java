package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hnq implements sy0, xa0 {
    public final Long a;
    public final qp0 b;
    public final sp0 c;

    public hnq(Long l, qp0 qp0Var, sp0 sp0Var) {
        this.a = l;
        this.b = qp0Var;
        this.c = sp0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("poi id", new jz0(this.a.longValue()));
        qp0 qp0Var = this.b;
        if (qp0Var != null) {
            linkedHashMapW.put("poi page location", new sz0(qp0Var.getAnalyticsValue()));
        }
        sp0 sp0Var = this.c;
        if (sp0Var != null) {
            linkedHashMapW.put("poi section", new sz0(sp0Var.getAnalyticsValue()));
        }
        gb0Var.b("poi page section tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("PoiPageSectionTapped : ", sjk.e(new Pair("poi_id", this.a), new Pair("poi_page_location", this.b), new Pair("poi_section", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hnq)) {
            return false;
        }
        hnq hnqVar = (hnq) obj;
        return this.a.equals(hnqVar.a) && this.b == hnqVar.b && this.c == hnqVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        qp0 qp0Var = this.b;
        int iHashCode2 = (iHashCode + (qp0Var == null ? 0 : qp0Var.hashCode())) * 31;
        sp0 sp0Var = this.c;
        return iHashCode2 + (sp0Var != null ? sp0Var.hashCode() : 0);
    }

    public final String toString() {
        return "PoiPageSectionTappedEvent(poi_id=" + this.a + ", poi_page_location=" + this.b + ", poi_section=" + this.c + ")";
    }
}
