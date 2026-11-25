package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qce implements sy0, xa0 {
    public final wi0 a;
    public final aj0 b;
    public final Long c;
    public final aj0 d;
    public final Long e;

    public qce(wi0 wi0Var, aj0 aj0Var, Long l, aj0 aj0Var2, Long l2) {
        wi0Var.getClass();
        aj0Var.getClass();
        aj0Var2.getClass();
        this.a = wi0Var;
        this.b = aj0Var;
        this.c = l;
        this.d = aj0Var2;
        this.e = l2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("gallerysection", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("new view state", new sz0(this.b.getAnalyticsValue()));
        Long l = this.c;
        if (l != null) {
            linkedHashMapW.put("park id", new jz0(l.longValue()));
        }
        linkedHashMapW.put("previous view state", new sz0(this.d.getAnalyticsValue()));
        Long l2 = this.e;
        if (l2 != null) {
            linkedHashMapW.put("trail id", new jz0(l2.longValue()));
        }
        gb0Var.b("gallery view toggled", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("GalleryViewToggled : ", sjk.e(new Pair("gallerysection", this.a), new Pair("new_view_state", this.b), new Pair(mcp.ParkIdAttributeKey, this.c), new Pair("previous_view_state", this.d), new Pair("trail_id", this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qce)) {
            return false;
        }
        qce qceVar = (qce) obj;
        return this.a == qceVar.a && this.b == qceVar.b && Intrinsics.f(this.c, qceVar.c) && this.d == qceVar.d && Intrinsics.f(this.e, qceVar.e);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        Long l = this.c;
        int iHashCode2 = (this.d.hashCode() + ((iHashCode + (l == null ? 0 : l.hashCode())) * 31)) * 31;
        Long l2 = this.e;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GalleryViewToggledEvent(gallerysection=");
        sb.append(this.a);
        sb.append(", new_view_state=");
        sb.append(this.b);
        sb.append(", park_id=");
        sb.append(this.c);
        sb.append(", previous_view_state=");
        sb.append(this.d);
        sb.append(", trail_id=");
        return h18.m(sb, this.e, ")");
    }
}
