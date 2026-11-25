package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qj implements sy0, xa0, kk3 {
    public final String a;
    public final double b;
    public final long c;
    public final long d;
    public final ed0 e;
    public final boolean f;
    public final double g;
    public final boolean h;
    public final boolean i;
    public final long j;
    public final String k;
    public final String l;

    public qj(String str, double d, long j, long j2, ed0 ed0Var, boolean z, double d2, boolean z2, boolean z3, long j3, String str2, String str3) {
        ed0Var.getClass();
        str2.getClass();
        this.a = str;
        this.b = d;
        this.c = j;
        this.d = j2;
        this.e = ed0Var;
        this.f = z;
        this.g = d2;
        this.h = z2;
        this.i = z3;
        this.j = j3;
        this.k = str2;
        this.l = str3;
    }

    @Override // defpackage.kk3
    public final void a(s0f s0fVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("activity_date", new sz0(this.a));
        linkedHashMap.put("activity_distance_miles", new wc0(this.b));
        linkedHashMap.put("activity_elevation_gain_feet", new jz0(this.c));
        linkedHashMap.put("activity_moving_time_duration_seconds", new jz0(this.d));
        linkedHashMap.put("activity_type", new sz0(this.e.getAnalyticsValue()));
        linkedHashMap.put("has_photos", new gc0(this.f));
        linkedHashMap.put("hours_since_activity_ended", new wc0(this.g));
        linkedHashMap.put("is_replay", new gc0(this.h));
        linkedHashMap.put("owned_by_user", new gc0(this.i));
        linkedHashMap.put("recap_run_time_seconds", new jz0(this.j));
        linkedHashMap.put("recording_id", new sz0(this.k));
        String str = this.l;
        if (str != null) {
            u.C(str, "trail_id", linkedHashMap);
        }
        ((xk3) ((wk3) s0fVar.c)).a("Activity_Recap_Start", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("activity date", new sz0(this.a));
        linkedHashMapW.put("activity distance miles", new wc0(this.b));
        linkedHashMapW.put("activity elevation gain feet", new jz0(this.c));
        linkedHashMapW.put("activity moving time duration seconds", new jz0(this.d));
        linkedHashMapW.put("activity type", new sz0(this.e.getAnalyticsValue()));
        linkedHashMapW.put("has photos", new gc0(this.f));
        linkedHashMapW.put("hours since activity ended", new wc0(this.g));
        linkedHashMapW.put("is replay", new gc0(this.h));
        linkedHashMapW.put("owned by user", new gc0(this.i));
        linkedHashMapW.put("recap run time seconds", new jz0(this.j));
        linkedHashMapW.put("recording id", new sz0(this.k));
        String str = this.l;
        if (str != null) {
            u.C(str, "trail id", linkedHashMapW);
        }
        gb0Var.b("activity recap start", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ActivityRecapStart : ", sjk.e(new Pair("activity_date", this.a), new Pair("activity_distance_miles", Double.valueOf(this.b)), new Pair("activity_elevation_gain_feet", Long.valueOf(this.c)), new Pair("activity_moving_time_duration_seconds", Long.valueOf(this.d)), new Pair("activity_type", this.e), new Pair("has_photos", Boolean.valueOf(this.f)), new Pair("hours_since_activity_ended", Double.valueOf(this.g)), new Pair("is_replay", Boolean.valueOf(this.h)), new Pair("owned_by_user", Boolean.valueOf(this.i)), new Pair("recap_run_time_seconds", Long.valueOf(this.j)), new Pair("recording_id", this.k), new Pair("trail_id", this.l)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qj)) {
            return false;
        }
        qj qjVar = (qj) obj;
        return this.a.equals(qjVar.a) && Double.compare(this.b, qjVar.b) == 0 && this.c == qjVar.c && this.d == qjVar.d && this.e == qjVar.e && this.f == qjVar.f && Double.compare(this.g, qjVar.g) == 0 && this.h == qjVar.h && this.i == qjVar.i && this.j == qjVar.j && Intrinsics.f(this.k, qjVar.k) && Intrinsics.f(this.l, qjVar.l);
    }

    public final int hashCode() {
        int iA = fbu.a(u.b(jg3.b(jg3.b(jg3.a(this.g, jg3.b((this.e.hashCode() + u.b(u.b(jg3.a(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, this.d)) * 31, 31, this.f), 31), 31, this.h), 31, this.i), 31, this.j), 31, this.k);
        String str = this.l;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActivityRecapStartEvent(activity_date=");
        sb.append(this.a);
        sb.append(", activity_distance_miles=");
        sb.append(this.b);
        u.B(this.c, ", activity_elevation_gain_feet=", ", activity_moving_time_duration_seconds=", sb);
        sb.append(this.d);
        sb.append(", activity_type=");
        sb.append(this.e);
        sb.append(", has_photos=");
        sb.append(this.f);
        sb.append(", hours_since_activity_ended=");
        sb.append(this.g);
        sb.append(", is_replay=");
        sb.append(this.h);
        sb.append(", owned_by_user=");
        sb.append(this.i);
        sb.append(", recap_run_time_seconds=");
        jg3.j(this.j, ", recording_id=", this.k, sb);
        return u.q(sb, ", trail_id=", this.l, ")");
    }
}
