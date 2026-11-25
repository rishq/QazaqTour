package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gpz implements sy0, xa0 {
    public final long a;
    public final wi0 b;
    public final aj0 c;
    public final am0 d;
    public final kw0 e;
    public final long f;

    public gpz(long j, wi0 wi0Var, aj0 aj0Var, am0 am0Var, kw0 kw0Var, long j2, int i) {
        wi0Var = (i & 2) != 0 ? null : wi0Var;
        aj0Var = (i & 4) != 0 ? null : aj0Var;
        am0Var = (i & 8) != 0 ? null : am0Var;
        kw0Var.getClass();
        this.a = j;
        this.b = wi0Var;
        this.c = aj0Var;
        this.d = am0Var;
        this.e = kw0Var;
        this.f = j2;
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
        am0 am0Var = this.d;
        if (am0Var != null) {
            linkedHashMapW.put("navigated from", new sz0(am0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("source", new sz0(this.e.getAnalyticsValue()));
        linkedHashMapW.put("trail id", new jz0(this.f));
        gb0Var.b("trail details distinct trail photos viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailDetailsDistinctTrailPhotosViewed : ", sjk.e(new Pair("distinct_photos_viewed", Long.valueOf(this.a)), new Pair("gallerysection", this.b), new Pair("galleryviewtype", this.c), new Pair("navigated_from", this.d), new Pair("source", this.e), new Pair("trail_id", Long.valueOf(this.f)), new Pair("trail_page_type", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gpz)) {
            return false;
        }
        gpz gpzVar = (gpz) obj;
        return this.a == gpzVar.a && this.b == gpzVar.b && this.c == gpzVar.c && this.d == gpzVar.d && this.e == gpzVar.e && this.f == gpzVar.f;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        wi0 wi0Var = this.b;
        int iHashCode2 = (iHashCode + (wi0Var == null ? 0 : wi0Var.hashCode())) * 31;
        aj0 aj0Var = this.c;
        int iHashCode3 = (iHashCode2 + (aj0Var == null ? 0 : aj0Var.hashCode())) * 31;
        am0 am0Var = this.d;
        return u.b((this.e.hashCode() + ((iHashCode3 + (am0Var != null ? am0Var.hashCode() : 0)) * 31)) * 31, 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrailDetailsDistinctTrailPhotosViewedEvent(distinct_photos_viewed=");
        sb.append(this.a);
        sb.append(", gallerysection=");
        sb.append(this.b);
        sb.append(", galleryviewtype=");
        sb.append(this.c);
        sb.append(", navigated_from=");
        sb.append(this.d);
        sb.append(", source=");
        sb.append(this.e);
        sb.append(", trail_id=");
        return d6e.r(sb, ", trail_page_type=null)", this.f);
    }
}
