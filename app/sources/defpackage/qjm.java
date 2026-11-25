package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qjm implements sy0, xa0 {
    public final double a;
    public final long b;
    public final Long c;
    public final double d;
    public final long e;
    public final cm0 f;
    public final long g;

    public qjm(double d, long j, Long l, double d2, long j2, cm0 cm0Var, long j3) {
        this.a = d;
        this.b = j;
        this.c = l;
        this.d = d2;
        this.e = j2;
        this.f = cm0Var;
        this.g = j3;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("average speed", new wc0(this.a));
        linkedHashMapW.put("distance traveled", new jz0(this.b));
        linkedHashMapW.put("map loaded", new jz0(this.c.longValue()));
        linkedHashMapW.put("max speed", new wc0(this.d));
        linkedHashMapW.put("moving time", new jz0(this.e));
        cm0 cm0Var = this.f;
        if (cm0Var != null) {
            linkedHashMapW.put("navigator controls location", new sz0(cm0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("time elapsed", new jz0(this.g));
        gb0Var.b("navigator recording deleted", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorRecordingDeleted : ", sjk.e(new Pair("average_speed", Double.valueOf(this.a)), new Pair("distance_traveled", Long.valueOf(this.b)), new Pair("map_loaded", this.c), new Pair("max_speed", Double.valueOf(this.d)), new Pair("moving_time", Long.valueOf(this.e)), new Pair("navigator_controls_location", this.f), new Pair("time_elapsed", Long.valueOf(this.g))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qjm)) {
            return false;
        }
        qjm qjmVar = (qjm) obj;
        return Double.compare(this.a, qjmVar.a) == 0 && this.b == qjmVar.b && this.c.equals(qjmVar.c) && Double.compare(this.d, qjmVar.d) == 0 && this.e == qjmVar.e && this.f == qjmVar.f && this.g == qjmVar.g;
    }

    public final int hashCode() {
        int iB = u.b(jg3.a(this.d, coi.e(this.c, u.b(Double.hashCode(this.a) * 31, 31, this.b), 31), 31), 31, this.e);
        cm0 cm0Var = this.f;
        return Long.hashCode(this.g) + ((iB + (cm0Var == null ? 0 : cm0Var.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbT = rr4.t("NavigatorRecordingDeletedEvent(average_speed=", this.a, ", distance_traveled=");
        sbT.append(this.b);
        sbT.append(", map_loaded=");
        sbT.append(this.c);
        jg3.o(sbT, ", max_speed=", this.d, ", moving_time=");
        sbT.append(this.e);
        sbT.append(", navigator_controls_location=");
        sbT.append(this.f);
        return hza.c(this.g, ", time_elapsed=", ")", sbT);
    }
}
