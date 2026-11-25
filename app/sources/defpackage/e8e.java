package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e8e implements sy0, xa0 {
    public final wi0 a;
    public final Long b;
    public final Long c;

    public e8e(wi0 wi0Var, Long l, Long l2) {
        wi0Var.getClass();
        this.a = wi0Var;
        this.b = l;
        this.c = l2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("gallerysection", new sz0(this.a.getAnalyticsValue()));
        Long l = this.b;
        if (l != null) {
            linkedHashMapW.put("park id", new jz0(l.longValue()));
        }
        Long l2 = this.c;
        if (l2 != null) {
            linkedHashMapW.put("trail id", new jz0(l2.longValue()));
        }
        gb0Var.b("gallery exit full screen", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("GalleryExitFullScreen : ", sjk.e(new Pair("gallerysection", this.a), new Pair(mcp.ParkIdAttributeKey, this.b), new Pair("trail_id", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e8e)) {
            return false;
        }
        e8e e8eVar = (e8e) obj;
        return this.a == e8eVar.a && Intrinsics.f(this.b, e8eVar.b) && Intrinsics.f(this.c, e8eVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.c;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GalleryExitFullScreenEvent(gallerysection=");
        sb.append(this.a);
        sb.append(", park_id=");
        sb.append(this.b);
        sb.append(", trail_id=");
        return h18.m(sb, this.c, ")");
    }
}
