package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ldp implements sy0, xa0 {
    public final Long a;

    public ldp(Long l) {
        this.a = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("park id", new jz0(this.a.longValue()));
        gb0Var.b("park fees drawer viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ParkFeesDrawerViewed : ", jg3.i(this.a, mcp.ParkIdAttributeKey));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ldp) && this.a.equals(((ldp) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return coi.f(this.a, "ParkFeesDrawerViewedEvent(park_id=", ")");
    }
}
