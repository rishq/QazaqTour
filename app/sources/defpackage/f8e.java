package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f8e implements sy0, xa0 {
    public final Long a;
    public final wi0 b;
    public final aj0 c;
    public final Long d;
    public final Long e;

    public f8e(Long l, wi0 wi0Var, aj0 aj0Var, Long l2, Long l3, int i) {
        l = (i & 1) != 0 ? null : l;
        l2 = (i & 8) != 0 ? null : l2;
        l3 = (i & 16) != 0 ? null : l3;
        wi0Var.getClass();
        aj0Var.getClass();
        this.a = l;
        this.b = wi0Var;
        this.c = aj0Var;
        this.d = l2;
        this.e = l3;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Long l = this.a;
        if (l != null) {
            linkedHashMapW.put("custom route id", new jz0(l.longValue()));
        }
        linkedHashMapW.put("gallerysection", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("galleryviewtype", new sz0(this.c.getAnalyticsValue()));
        Long l2 = this.d;
        if (l2 != null) {
            linkedHashMapW.put("park id", new jz0(l2.longValue()));
        }
        Long l3 = this.e;
        if (l3 != null) {
            linkedHashMapW.put("trail id", new jz0(l3.longValue()));
        }
        gb0Var.b("gallery exit tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("GalleryExitTapped : ", sjk.e(new Pair("custom_route_id", this.a), new Pair("gallerysection", this.b), new Pair("galleryviewtype", this.c), new Pair(mcp.ParkIdAttributeKey, this.d), new Pair("trail_id", this.e), new Pair("trail_page_type", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f8e)) {
            return false;
        }
        f8e f8eVar = (f8e) obj;
        return Intrinsics.f(this.a, f8eVar.a) && this.b == f8eVar.b && this.c == f8eVar.c && Intrinsics.f(this.d, f8eVar.d) && Intrinsics.f(this.e, f8eVar.e);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + ((l == null ? 0 : l.hashCode()) * 31)) * 31)) * 31;
        Long l2 = this.d;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.e;
        return (iHashCode2 + (l3 != null ? l3.hashCode() : 0)) * 31;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GalleryExitTappedEvent(custom_route_id=");
        sb.append(this.a);
        sb.append(", gallerysection=");
        sb.append(this.b);
        sb.append(", galleryviewtype=");
        sb.append(this.c);
        sb.append(", park_id=");
        sb.append(this.d);
        sb.append(", trail_id=");
        return h18.m(sb, this.e, ", trail_page_type=null)");
    }
}
