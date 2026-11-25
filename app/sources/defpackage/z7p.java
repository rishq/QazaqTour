package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z7p implements sy0, xa0 {
    public final long a;

    public z7p(long j) {
        this.a = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("park id", new jz0(this.a));
        gb0Var.b("park details hero image clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ParkDetailsHeroImageClicked : ", jg3.i(Long.valueOf(this.a), mcp.ParkIdAttributeKey));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z7p) && this.a == ((z7p) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return d6e.j(this.a, "ParkDetailsHeroImageClickedEvent(park_id=", ")");
    }
}
