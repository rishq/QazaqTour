package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y4s implements sy0, xa0 {
    public final long a;

    public y4s(long j) {
        this.a = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("number of trails shown", new jz0(this.a));
        gb0Var.b("recently viewed trail pill viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("RecentlyViewedTrailPillViewed : ", jg3.i(Long.valueOf(this.a), "number_of_trails_shown"));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y4s) && this.a == ((y4s) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return d6e.j(this.a, "RecentlyViewedTrailPillViewedEvent(number_of_trails_shown=", ")");
    }
}
