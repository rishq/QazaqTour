package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lkd implements sy0, xa0 {
    public final double a;
    public final double b;
    public final double c;
    public final Long d;
    public final double e;
    public final si0 f;
    public final Long g;
    public final double h;

    public lkd(double d, double d2, double d3, Long l, double d4, si0 si0Var, Long l2, double d5) {
        si0Var.getClass();
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = l;
        this.e = d4;
        this.f = si0Var;
        this.g = l2;
        this.h = d5;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("bearing", new wc0(this.a));
        linkedHashMapW.put("center lat", new wc0(this.b));
        linkedHashMapW.put("center lng", new wc0(this.c));
        Long l = this.d;
        if (l != null) {
            linkedHashMapW.put("custom route id", new jz0(l.longValue()));
        }
        linkedHashMapW.put("pitch", new wc0(this.e));
        linkedHashMapW.put("source", new sz0(this.f.getAnalyticsValue()));
        linkedHashMapW.put("trail id", new jz0(this.g.longValue()));
        linkedHashMapW.put("zoom", new wc0(this.h));
        gb0Var.b("flyover map interaction started", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("FlyoverMapInteractionStarted : ", sjk.e(new Pair("bearing", Double.valueOf(this.a)), new Pair("center_lat", Double.valueOf(this.b)), new Pair("center_lng", Double.valueOf(this.c)), new Pair("custom_route_id", this.d), new Pair("pitch", Double.valueOf(this.e)), new Pair("source", this.f), new Pair("trail_id", this.g), new Pair("zoom", Double.valueOf(this.h))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lkd)) {
            return false;
        }
        lkd lkdVar = (lkd) obj;
        return Double.compare(this.a, lkdVar.a) == 0 && Double.compare(this.b, lkdVar.b) == 0 && Double.compare(this.c, lkdVar.c) == 0 && Intrinsics.f(this.d, lkdVar.d) && Double.compare(this.e, lkdVar.e) == 0 && this.f == lkdVar.f && this.g.equals(lkdVar.g) && Double.compare(this.h, lkdVar.h) == 0;
    }

    public final int hashCode() {
        int iA = jg3.a(this.c, jg3.a(this.b, Double.hashCode(this.a) * 31, 31), 31);
        Long l = this.d;
        return Double.hashCode(this.h) + coi.e(this.g, (this.f.hashCode() + jg3.a(this.e, (iA + (l == null ? 0 : l.hashCode())) * 31, 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbT = rr4.t("FlyoverMapInteractionStartedEvent(bearing=", this.a, ", center_lat=");
        sbT.append(this.b);
        jg3.o(sbT, ", center_lng=", this.c, ", custom_route_id=");
        sbT.append(this.d);
        sbT.append(", pitch=");
        sbT.append(this.e);
        sbT.append(", source=");
        sbT.append(this.f);
        sbT.append(", trail_id=");
        sbT.append(this.g);
        return coi.l(sbT, ", zoom=", this.h, ")");
    }
}
