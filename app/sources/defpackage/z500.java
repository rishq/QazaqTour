package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z500 implements sy0, xa0 {
    public final Long a;

    public z500(Long l) {
        this.a = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("trail id", new jz0(this.a.longValue()));
        gb0Var.b("trail details write review clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailDetailsWriteReviewClicked : ", jg3.i(this.a, "trail_id"));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z500) && this.a.equals(((z500) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return coi.f(this.a, "TrailDetailsWriteReviewClickedEvent(trail_id=", ")");
    }
}
