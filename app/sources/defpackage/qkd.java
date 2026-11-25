package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qkd implements sy0, xa0 {
    public final ww0 a;
    public final Long b;
    public final si0 c;
    public final Long d;

    public qkd(ww0 ww0Var, Long l, si0 si0Var, Long l2, int i) {
        l = (i & 2) != 0 ? null : l;
        si0Var.getClass();
        this.a = ww0Var;
        this.b = l;
        this.c = si0Var;
        this.d = l2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        ww0 ww0Var = this.a;
        if (ww0Var != null) {
            linkedHashMapW.put("cta text", new sz0(ww0Var.getAnalyticsValue()));
        }
        Long l = this.b;
        if (l != null) {
            linkedHashMapW.put("custom route id", new jz0(l.longValue()));
        }
        linkedHashMapW.put("source", new sz0(this.c.getAnalyticsValue()));
        linkedHashMapW.put("trail id", new jz0(this.d.longValue()));
        gb0Var.b("flyover start button tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("FlyoverStartButtonTapped : ", sjk.e(new Pair("cta_text", this.a), new Pair("custom_route_id", this.b), new Pair("eligibility", null), new Pair("source", this.c), new Pair("trail_id", this.d), new Pair("trail_page_type", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qkd)) {
            return false;
        }
        qkd qkdVar = (qkd) obj;
        return this.a == qkdVar.a && Intrinsics.f(this.b, qkdVar.b) && this.c == qkdVar.c && this.d.equals(qkdVar.d);
    }

    public final int hashCode() {
        ww0 ww0Var = this.a;
        int iHashCode = (ww0Var == null ? 0 : ww0Var.hashCode()) * 31;
        Long l = this.b;
        return coi.e(this.d, (this.c.hashCode() + ((iHashCode + (l != null ? l.hashCode() : 0)) * 961)) * 31, 31);
    }

    public final String toString() {
        return "FlyoverStartButtonTappedEvent(cta_text=" + this.a + ", custom_route_id=" + this.b + ", eligibility=null, source=" + this.c + ", trail_id=" + this.d + ", trail_page_type=null)";
    }
}
