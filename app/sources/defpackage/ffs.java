package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ffs implements sy0, xa0 {
    public final double a;
    public final long b;
    public final String c;
    public final double d;
    public final long e;
    public final long f;
    public final Long g;

    public ffs(double d, long j, String str, double d2, long j2, long j3, Long l) {
        str.getClass();
        this.a = d;
        this.b = j;
        this.c = str;
        this.d = d2;
        this.e = j2;
        this.f = j3;
        this.g = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("average speed", new wc0(this.a));
        linkedHashMapW.put("distance traveled", new jz0(this.b));
        linkedHashMapW.put("map id", new sz0(this.c));
        linkedHashMapW.put("max speed", new wc0(this.d));
        linkedHashMapW.put("moving time", new jz0(this.e));
        linkedHashMapW.put("time elapsed", new jz0(this.f));
        linkedHashMapW.put("trail id", new jz0(this.g.longValue()));
        gb0Var.b("recording details viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("RecordingDetailsViewed : ", sjk.e(new Pair("average_speed", Double.valueOf(this.a)), new Pair("distance_traveled", Long.valueOf(this.b)), new Pair("heart_rate_available", null), new Pair("map_id", this.c), new Pair("max_speed", Double.valueOf(this.d)), new Pair("moving_time", Long.valueOf(this.e)), new Pair("time_elapsed", Long.valueOf(this.f)), new Pair("trail_id", this.g)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ffs)) {
            return false;
        }
        ffs ffsVar = (ffs) obj;
        return Double.compare(this.a, ffsVar.a) == 0 && this.b == ffsVar.b && Intrinsics.f(this.c, ffsVar.c) && Double.compare(this.d, ffsVar.d) == 0 && this.e == ffsVar.e && this.f == ffsVar.f && this.g.equals(ffsVar.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + u.b(u.b(jg3.a(this.d, fbu.a(u.b(Double.hashCode(this.a) * 31, 961, this.b), 31, this.c), 31), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sbT = rr4.t("RecordingDetailsViewedEvent(average_speed=", this.a, ", distance_traveled=");
        jg3.j(this.b, ", heart_rate_available=null, map_id=", this.c, sbT);
        jg3.o(sbT, ", max_speed=", this.d, ", moving_time=");
        sbT.append(this.e);
        u.B(this.f, ", time_elapsed=", ", trail_id=", sbT);
        return h18.m(sbT, this.g, ")");
    }
}
