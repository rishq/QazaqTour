package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w7p implements sy0, xa0 {
    public final long a;
    public final wi0 b;
    public final aj0 c;
    public final long d;
    public final wo0 e;

    public w7p(long j, wi0 wi0Var, aj0 aj0Var, long j2, wo0 wo0Var, int i) {
        wi0Var = (i & 2) != 0 ? null : wi0Var;
        aj0Var = (i & 4) != 0 ? null : aj0Var;
        wo0Var.getClass();
        this.a = j;
        this.b = wi0Var;
        this.c = aj0Var;
        this.d = j2;
        this.e = wo0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("distinct photos viewed", new jz0(this.a));
        wi0 wi0Var = this.b;
        if (wi0Var != null) {
            linkedHashMapW.put("gallerysection", new sz0(wi0Var.getAnalyticsValue()));
        }
        aj0 aj0Var = this.c;
        if (aj0Var != null) {
            linkedHashMapW.put("galleryviewtype", new sz0(aj0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("park id", new jz0(this.d));
        linkedHashMapW.put("source", new sz0(this.e.getAnalyticsValue()));
        gb0Var.b("park details distinct photos viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ParkDetailsDistinctPhotosViewed : ", sjk.e(new Pair("distinct_photos_viewed", Long.valueOf(this.a)), new Pair("gallerysection", this.b), new Pair("galleryviewtype", this.c), new Pair(mcp.ParkIdAttributeKey, Long.valueOf(this.d)), new Pair("source", this.e), new Pair("trail_id", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w7p)) {
            return false;
        }
        w7p w7pVar = (w7p) obj;
        return this.a == w7pVar.a && this.b == w7pVar.b && this.c == w7pVar.c && this.d == w7pVar.d && this.e == w7pVar.e;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        wi0 wi0Var = this.b;
        int iHashCode2 = (iHashCode + (wi0Var == null ? 0 : wi0Var.hashCode())) * 31;
        aj0 aj0Var = this.c;
        return (this.e.hashCode() + u.b((iHashCode2 + (aj0Var != null ? aj0Var.hashCode() : 0)) * 31, 31, this.d)) * 31;
    }

    public final String toString() {
        return "ParkDetailsDistinctPhotosViewedEvent(distinct_photos_viewed=" + this.a + ", gallerysection=" + this.b + ", galleryviewtype=" + this.c + ", park_id=" + this.d + ", source=" + this.e + ", trail_id=null)";
    }
}
