package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ujd implements sy0, xa0 {
    public final boolean a;
    public final double b;
    public final si0 c;
    public final Long d;

    public ujd(boolean z, double d, si0 si0Var, Long l) {
        si0Var.getClass();
        this.a = z;
        this.b = d;
        this.c = si0Var;
        this.d = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("is paused", new gc0(this.a));
        linkedHashMapW.put("percent complete", new wc0(this.b));
        linkedHashMapW.put("source", new sz0(this.c.getAnalyticsValue()));
        linkedHashMapW.put("trail id", new jz0(this.d.longValue()));
        gb0Var.b("flyover close button tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("FlyoverCloseButtonTapped : ", sjk.e(new Pair("custom_route_id", null), new Pair("is_paused", Boolean.valueOf(this.a)), new Pair("percent_complete", Double.valueOf(this.b)), new Pair("source", this.c), new Pair("trail_id", this.d), new Pair("trail_page_type", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ujd)) {
            return false;
        }
        ujd ujdVar = (ujd) obj;
        return this.a == ujdVar.a && Double.compare(this.b, ujdVar.b) == 0 && this.c == ujdVar.c && this.d.equals(ujdVar.d);
    }

    public final int hashCode() {
        return coi.e(this.d, (this.c.hashCode() + jg3.a(this.b, Boolean.hashCode(this.a) * 31, 31)) * 31, 31);
    }

    public final String toString() {
        return "FlyoverCloseButtonTappedEvent(custom_route_id=null, is_paused=" + this.a + ", percent_complete=" + this.b + ", source=" + this.c + ", trail_id=" + this.d + ", trail_page_type=null)";
    }
}
