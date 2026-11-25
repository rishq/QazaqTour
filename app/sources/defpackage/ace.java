package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ace implements sy0, xa0 {
    public final Long a;
    public final Long b;
    public final long c;
    public final yi0 d;
    public final Boolean e;
    public final Long f;

    public ace(Long l, Long l2, long j, yi0 yi0Var, Boolean bool, Long l3, int i) {
        l = (i & 1) != 0 ? null : l;
        l2 = (i & 2) != 0 ? null : l2;
        l3 = (i & 32) != 0 ? null : l3;
        yi0Var.getClass();
        this.a = l;
        this.b = l2;
        this.c = j;
        this.d = yi0Var;
        this.e = bool;
        this.f = l3;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Long l = this.a;
        if (l != null) {
            linkedHashMapW.put("custom route id", new jz0(l.longValue()));
        }
        Long l2 = this.b;
        if (l2 != null) {
            linkedHashMapW.put("park id", new jz0(l2.longValue()));
        }
        linkedHashMapW.put("photo nodes", new jz0(this.c));
        linkedHashMapW.put("source", new sz0(this.d.getAnalyticsValue()));
        linkedHashMapW.put("tour obscured", new gc0(this.e.booleanValue()));
        Long l3 = this.f;
        if (l3 != null) {
            linkedHashMapW.put("trail id", new jz0(l3.longValue()));
        }
        gb0Var.b("gallery tour elevation graph tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("GalleryTourElevationGraphTapped : ", sjk.e(new Pair("custom_route_id", this.a), new Pair(mcp.ParkIdAttributeKey, this.b), new Pair("photo_nodes", Long.valueOf(this.c)), new Pair("source", this.d), new Pair("tour_obscured", this.e), new Pair("trail_id", this.f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ace)) {
            return false;
        }
        ace aceVar = (ace) obj;
        return Intrinsics.f(this.a, aceVar.a) && Intrinsics.f(this.b, aceVar.b) && this.c == aceVar.c && this.d == aceVar.d && this.e.equals(aceVar.e) && Intrinsics.f(this.f, aceVar.f);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.b;
        int iC = cy3.c(this.e, (this.d.hashCode() + u.b((iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31, 31, this.c)) * 31, 31);
        Long l3 = this.f;
        return iC + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbD = phd.d("GalleryTourElevationGraphTappedEvent(custom_route_id=", this.a, ", park_id=", this.b, ", photo_nodes=");
        sbD.append(this.c);
        sbD.append(", source=");
        sbD.append(this.d);
        sbD.append(", tour_obscured=");
        sbD.append(this.e);
        sbD.append(", trail_id=");
        sbD.append(this.f);
        sbD.append(")");
        return sbD.toString();
    }
}
