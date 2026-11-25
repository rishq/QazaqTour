package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ey2 implements sy0, xa0 {
    public final double a;
    public final long b;
    public final double c;
    public final long d;
    public final long e;
    public final String f;

    public ey2(double d, long j, double d2, long j2, long j3, String str) {
        this.a = d;
        this.b = j;
        this.c = d2;
        this.d = j2;
        this.e = j3;
        this.f = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("average speed", new wc0(this.a));
        linkedHashMapW.put("distance traveled", new jz0(this.b));
        linkedHashMapW.put("max speed", new wc0(this.c));
        linkedHashMapW.put("moving time", new jz0(this.d));
        linkedHashMapW.put("time elapsed", new jz0(this.e));
        String str = this.f;
        if (str != null) {
            u.C(str, "trail id", linkedHashMapW);
        }
        gb0Var.b("back to start notification shown", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("BackToStartNotificationShown : ", sjk.e(new Pair("average_speed", Double.valueOf(this.a)), new Pair("distance_traveled", Long.valueOf(this.b)), new Pair("max_speed", Double.valueOf(this.c)), new Pair("moving_time", Long.valueOf(this.d)), new Pair("time_elapsed", Long.valueOf(this.e)), new Pair("trail_id", this.f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ey2)) {
            return false;
        }
        ey2 ey2Var = (ey2) obj;
        return Double.compare(this.a, ey2Var.a) == 0 && this.b == ey2Var.b && Double.compare(this.c, ey2Var.c) == 0 && this.d == ey2Var.d && this.e == ey2Var.e && Intrinsics.f(this.f, ey2Var.f);
    }

    public final int hashCode() {
        int iB = u.b(u.b(jg3.a(this.c, u.b(Double.hashCode(this.a) * 31, 31, this.b), 31), 31, this.d), 31, this.e);
        String str = this.f;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbT = rr4.t("BackToStartNotificationShownEvent(average_speed=", this.a, ", distance_traveled=");
        sbT.append(this.b);
        jg3.o(sbT, ", max_speed=", this.c, ", moving_time=");
        sbT.append(this.d);
        u.B(this.e, ", time_elapsed=", ", trail_id=", sbT);
        return u.p(sbT, this.f, ")");
    }
}
