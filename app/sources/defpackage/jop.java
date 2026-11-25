package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jop implements sy0, xa0 {
    public final Long a;
    public final Long b;

    public jop(Long l, Long l2) {
        this.a = l;
        this.b = l2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Long l = this.a;
        if (l != null) {
            linkedHashMapW.put("park id", new jz0(l.longValue()));
        }
        linkedHashMapW.put("trail id", new jz0(this.b.longValue()));
        gb0Var.b("parks trails tour link clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ParksTrailsTourLinkClicked : ", sjk.e(new Pair(mcp.ParkIdAttributeKey, this.a), new Pair("trail_id", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jop)) {
            return false;
        }
        jop jopVar = (jop) obj;
        return Intrinsics.f(this.a, jopVar.a) && this.b.equals(jopVar.b);
    }

    public final int hashCode() {
        Long l = this.a;
        return this.b.hashCode() + ((l == null ? 0 : l.hashCode()) * 31);
    }

    public final String toString() {
        return "ParksTrailsTourLinkClickedEvent(park_id=" + this.a + ", trail_id=" + this.b + ")";
    }
}
