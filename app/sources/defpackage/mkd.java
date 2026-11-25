package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mkd implements sy0, xa0 {
    public final Long a;
    public final double b;
    public final si0 c;
    public final Long d;

    public mkd(Long l, double d, si0 si0Var, Long l2) {
        si0Var.getClass();
        this.a = l;
        this.b = d;
        this.c = si0Var;
        this.d = l2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Long l = this.a;
        if (l != null) {
            linkedHashMapW.put("custom route id", new jz0(l.longValue()));
        }
        linkedHashMapW.put("percent complete", new wc0(this.b));
        linkedHashMapW.put("source", new sz0(this.c.getAnalyticsValue()));
        linkedHashMapW.put("trail id", new jz0(this.d.longValue()));
        gb0Var.b("flyover pause button tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("FlyoverPauseButtonTapped : ", sjk.e(new Pair("custom_route_id", this.a), new Pair("percent_complete", Double.valueOf(this.b)), new Pair("source", this.c), new Pair("trail_id", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mkd)) {
            return false;
        }
        mkd mkdVar = (mkd) obj;
        return Intrinsics.f(this.a, mkdVar.a) && Double.compare(this.b, mkdVar.b) == 0 && this.c == mkdVar.c && this.d.equals(mkdVar.d);
    }

    public final int hashCode() {
        Long l = this.a;
        return this.d.hashCode() + ((this.c.hashCode() + jg3.a(this.b, (l == null ? 0 : l.hashCode()) * 31, 31)) * 31);
    }

    public final String toString() {
        return "FlyoverPauseButtonTappedEvent(custom_route_id=" + this.a + ", percent_complete=" + this.b + ", source=" + this.c + ", trail_id=" + this.d + ")";
    }
}
