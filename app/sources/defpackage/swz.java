package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class swz implements sy0, xa0 {
    public final Long a;
    public final long b;

    public swz(Long l, long j) {
        this.a = l;
        this.b = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("num pois", new jz0(this.a.longValue()));
        linkedHashMapW.put("trail id", new jz0(this.b));
        gb0Var.b("trail details poi list viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailDetailsPOIListViewed : ", sjk.e(new Pair("num_pois", this.a), new Pair("trail_id", Long.valueOf(this.b))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof swz)) {
            return false;
        }
        swz swzVar = (swz) obj;
        return this.a.equals(swzVar.a) && this.b == swzVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TrailDetailsPOIListViewedEvent(num_pois=" + this.a + ", trail_id=" + this.b + ")";
    }
}
