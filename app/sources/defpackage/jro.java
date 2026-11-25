package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jro implements sy0, xa0 {
    public final Long a;
    public final up0 b;

    public jro(Long l, up0 up0Var) {
        this.a = l;
        this.b = up0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("poi id", new jz0(this.a.longValue()));
        up0 up0Var = this.b;
        if (up0Var != null) {
            linkedHashMapW.put("poi type", new sz0(up0Var.getAnalyticsValue()));
        }
        gb0Var.b("poi drawer expanded", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("POIDrawerExpanded : ", sjk.e(new Pair("poi_id", this.a), new Pair("poi_type", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jro)) {
            return false;
        }
        jro jroVar = (jro) obj;
        return this.a.equals(jroVar.a) && this.b == jroVar.b;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        up0 up0Var = this.b;
        return iHashCode + (up0Var == null ? 0 : up0Var.hashCode());
    }

    public final String toString() {
        return "POIDrawerExpandedEvent(poi_id=" + this.a + ", poi_type=" + this.b + ")";
    }
}
