package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r75 implements sy0, xa0 {
    public final af0 a;
    public final long b;
    public final String c;
    public final qf0 d;
    public final Long e;
    public final Double f;

    public r75(af0 af0Var, long j, String str, qf0 qf0Var, Long l, Double d) {
        af0Var.getClass();
        str.getClass();
        qf0Var.getClass();
        this.a = af0Var;
        this.b = j;
        this.c = str;
        this.d = qf0Var;
        this.e = l;
        this.f = d;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("feed location", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("feed position", new jz0(this.b));
        linkedHashMapW.put("post id", new sz0(this.c));
        linkedHashMapW.put("post type", new sz0(this.d.getAnalyticsValue()));
        linkedHashMapW.put("post user id", new jz0(this.e.longValue()));
        linkedHashMapW.put("total display time", new wc0(this.f.doubleValue()));
        gb0Var.b("community feed post exited display", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunityFeedPostExitedDisplay : ", sjk.e(new Pair("feed_location", this.a), new Pair("feed_position", Long.valueOf(this.b)), new Pair("post_id", this.c), new Pair("post_type", this.d), new Pair("post_user_id", this.e), new Pair("total_display_time", this.f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r75)) {
            return false;
        }
        r75 r75Var = (r75) obj;
        return this.a == r75Var.a && this.b == r75Var.b && Intrinsics.f(this.c, r75Var.c) && this.d == r75Var.d && this.e.equals(r75Var.e) && this.f.equals(r75Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + coi.e(this.e, (this.d.hashCode() + fbu.a(u.b(this.a.hashCode() * 31, 31, this.b), 31, this.c)) * 31, 31);
    }

    public final String toString() {
        return "CommunityFeedPostExitedDisplayEvent(feed_location=" + this.a + ", feed_position=" + this.b + ", post_id=" + this.c + ", post_type=" + this.d + ", post_user_id=" + this.e + ", total_display_time=" + this.f + ")";
    }
}
