package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class oj implements sy0, xa0 {
    public final String a;
    public final double b;
    public final long c;
    public final long d;
    public final ed0 e;
    public final boolean f;
    public final boolean g;
    public final qq0 h;
    public final boolean i;
    public final long j;
    public final long k;
    public final String l;
    public final String m;
    public final boolean n;

    public oj(String str, double d, long j, long j2, ed0 ed0Var, boolean z, boolean z2, qq0 qq0Var, boolean z3, long j3, long j4, String str2, String str3, boolean z4) {
        ed0Var.getClass();
        qq0Var.getClass();
        str2.getClass();
        this.a = str;
        this.b = d;
        this.c = j;
        this.d = j2;
        this.e = ed0Var;
        this.f = z;
        this.g = z2;
        this.h = qq0Var;
        this.i = z3;
        this.j = j3;
        this.k = j4;
        this.l = str2;
        this.m = str3;
        this.n = z4;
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
        linkedHashMapW.put("is replay", new gc0(this.g));
        linkedHashMapW.put("last page seen", new sz0(this.h.getAnalyticsValue()));
        linkedHashMapW.put("owned by user", new gc0(this.i));
        linkedHashMapW.put("recap run time seconds", new jz0(this.j));
        linkedHashMapW.put("recap viewing time seconds", new jz0(this.k));
        linkedHashMapW.put("recording id", new sz0(this.l));
        String str = this.m;
        if (str != null) {
            u.C(str, "trail id", linkedHashMapW);
        }
        linkedHashMapW.put("viewed full recap", new gc0(this.n));
        gb0Var.b("activity recap end", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ActivityRecapEnd : ", sjk.e(new Pair("activity_date", this.a), new Pair("activity_distance_miles", Double.valueOf(this.b)), new Pair("activity_elevation_gain_feet", Long.valueOf(this.c)), new Pair("activity_moving_time_duration_seconds", Long.valueOf(this.d)), new Pair("activity_type", this.e), new Pair("has_photos", Boolean.valueOf(this.f)), new Pair("is_replay", Boolean.valueOf(this.g)), new Pair("last_page_seen", this.h), new Pair("owned_by_user", Boolean.valueOf(this.i)), new Pair("recap_run_time_seconds", Long.valueOf(this.j)), new Pair("recap_viewing_time_seconds", Long.valueOf(this.k)), new Pair("recording_id", this.l), new Pair("trail_id", this.m), new Pair("viewed_full_recap", Boolean.valueOf(this.n))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oj)) {
            return false;
        }
        oj ojVar = (oj) obj;
        return this.a.equals(ojVar.a) && Double.compare(this.b, ojVar.b) == 0 && this.c == ojVar.c && this.d == ojVar.d && this.e == ojVar.e && this.f == ojVar.f && this.g == ojVar.g && this.h == ojVar.h && this.i == ojVar.i && this.j == ojVar.j && this.k == ojVar.k && Intrinsics.f(this.l, ojVar.l) && Intrinsics.f(this.m, ojVar.m) && this.n == ojVar.n;
    }

    public final int hashCode() {
        int iA = fbu.a(u.b(u.b(jg3.b((this.h.hashCode() + jg3.b(jg3.b((this.e.hashCode() + u.b(u.b(jg3.a(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, this.d)) * 31, 31, this.f), 31, this.g)) * 31, 31, this.i), 31, this.j), 31, this.k), 31, this.l);
        String str = this.m;
        return Boolean.hashCode(this.n) + ((iA + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActivityRecapEndEvent(activity_date=");
        sb.append(this.a);
        sb.append(", activity_distance_miles=");
        sb.append(this.b);
        u.B(this.c, ", activity_elevation_gain_feet=", ", activity_moving_time_duration_seconds=", sb);
        sb.append(this.d);
        sb.append(", activity_type=");
        sb.append(this.e);
        hza.k(", has_photos=", ", is_replay=", sb, this.f, this.g);
        sb.append(", last_page_seen=");
        sb.append(this.h);
        sb.append(", owned_by_user=");
        sb.append(this.i);
        u.B(this.j, ", recap_run_time_seconds=", ", recap_viewing_time_seconds=", sb);
        jg3.j(this.k, ", recording_id=", this.l, sb);
        sb.append(", trail_id=");
        sb.append(this.m);
        sb.append(", viewed_full_recap=");
        sb.append(this.n);
        sb.append(")");
        return sb.toString();
    }
}
