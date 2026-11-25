package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ucm implements sy0, xa0 {
    public final Long a;
    public final long b;

    public ucm(Long l, long j) {
        this.a = l;
        this.b = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("num climbs on trail", new jz0(this.a.longValue()));
        linkedHashMapW.put("trail id", new jz0(this.b));
        gb0Var.b("navigator elevation graph tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorElevationGraphTapped : ", sjk.e(new Pair("navigator_route_display_mode", null), new Pair("num_climbs_on_trail", this.a), new Pair("segment_index", null), new Pair("trail_id", Long.valueOf(this.b))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ucm)) {
            return false;
        }
        ucm ucmVar = (ucm) obj;
        return this.a.equals(ucmVar.a) && this.b == ucmVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 961);
    }

    public final String toString() {
        return "NavigatorElevationGraphTappedEvent(navigator_route_display_mode=null, num_climbs_on_trail=" + this.a + ", segment_index=null, trail_id=" + this.b + ")";
    }
}
