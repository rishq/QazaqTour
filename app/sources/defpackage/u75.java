package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u75 implements sy0, xa0 {
    public final af0 a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final Long f;
    public final Long g;
    public final Long h;
    public final String i;
    public final qf0 j;
    public final Long k;
    public final Boolean l;
    public final uf0 m;

    public u75(af0 af0Var, long j, String str, String str2, String str3, Long l, Long l2, Long l3, String str4, qf0 qf0Var, Long l4, Boolean bool, uf0 uf0Var) {
        af0Var.getClass();
        str4.getClass();
        qf0Var.getClass();
        this.a = af0Var;
        this.b = j;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = l;
        this.g = l2;
        this.h = l3;
        this.i = str4;
        this.j = qf0Var;
        this.k = l4;
        this.l = bool;
        this.m = uf0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("feed location", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("feed position", new jz0(this.b));
        String str = this.c;
        if (str != null) {
            u.C(str, "feed search location", linkedHashMapW);
        }
        String str2 = this.d;
        if (str2 != null) {
            u.C(str2, "feed search location id", linkedHashMapW);
        }
        String str3 = this.e;
        if (str3 != null) {
            u.C(str3, "feed search location type", linkedHashMapW);
        }
        linkedHashMapW.put("num comments", new jz0(this.f.longValue()));
        linkedHashMapW.put("num likes", new jz0(this.g.longValue()));
        linkedHashMapW.put("post content id", new jz0(this.h.longValue()));
        linkedHashMapW.put("post id", new sz0(this.i));
        linkedHashMapW.put("post type", new sz0(this.j.getAnalyticsValue()));
        linkedHashMapW.put("post user id", new jz0(this.k.longValue()));
        linkedHashMapW.put("pro badge displayed", new gc0(this.l.booleanValue()));
        linkedHashMapW.put("reaction type", new sz0(this.m.getAnalyticsValue()));
        gb0Var.b("community feed react list viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunityFeedReactListViewed : ", sjk.e(new Pair("feed_location", this.a), new Pair("feed_position", Long.valueOf(this.b)), new Pair("feed_search_location", this.c), new Pair("feed_search_location_id", this.d), new Pair("feed_search_location_type", this.e), new Pair("num_comments", this.f), new Pair("num_likes", this.g), new Pair("post_content_id", this.h), new Pair("post_id", this.i), new Pair("post_type", this.j), new Pair("post_user_id", this.k), new Pair("pro_badge_displayed", this.l), new Pair("reaction_type", this.m)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u75)) {
            return false;
        }
        u75 u75Var = (u75) obj;
        return this.a == u75Var.a && this.b == u75Var.b && Intrinsics.f(this.c, u75Var.c) && Intrinsics.f(this.d, u75Var.d) && Intrinsics.f(this.e, u75Var.e) && this.f.equals(u75Var.f) && this.g.equals(u75Var.g) && this.h.equals(u75Var.h) && Intrinsics.f(this.i, u75Var.i) && this.j == u75Var.j && this.k.equals(u75Var.k) && this.l.equals(u75Var.l) && this.m == u75Var.m;
    }

    public final int hashCode() {
        int iB = u.b(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        return this.m.hashCode() + cy3.c(this.l, coi.e(this.k, (this.j.hashCode() + fbu.a(coi.e(this.h, coi.e(this.g, coi.e(this.f, (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31), 31), 31), 31, this.i)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommunityFeedReactListViewedEvent(feed_location=");
        sb.append(this.a);
        sb.append(", feed_position=");
        sb.append(this.b);
        rr4.B(sb, ", feed_search_location=", this.c, ", feed_search_location_id=", this.d);
        sb.append(", feed_search_location_type=");
        sb.append(this.e);
        sb.append(", num_comments=");
        sb.append(this.f);
        sb.append(", num_likes=");
        sb.append(this.g);
        sb.append(", post_content_id=");
        sb.append(this.h);
        sb.append(", post_id=");
        sb.append(this.i);
        sb.append(", post_type=");
        sb.append(this.j);
        sb.append(", post_user_id=");
        sb.append(this.k);
        sb.append(", pro_badge_displayed=");
        sb.append(this.l);
        sb.append(", reaction_type=");
        sb.append(this.m);
        sb.append(")");
        return sb.toString();
    }
}
