package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s75 implements sy0, xa0 {
    public final af0 a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final boolean f;
    public final Long g;
    public final Long h;
    public final Long i;
    public final String j;
    public final qf0 k;
    public final Long l;
    public final Boolean m;
    public final uf0 n;

    public s75(af0 af0Var, long j, String str, String str2, String str3, boolean z, Long l, Long l2, Long l3, String str4, qf0 qf0Var, Long l4, Boolean bool, uf0 uf0Var) {
        af0Var.getClass();
        str4.getClass();
        qf0Var.getClass();
        uf0Var.getClass();
        this.a = af0Var;
        this.b = j;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = z;
        this.g = l;
        this.h = l2;
        this.i = l3;
        this.j = str4;
        this.k = qf0Var;
        this.l = l4;
        this.m = bool;
        this.n = uf0Var;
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
        linkedHashMapW.put("is removed", new gc0(this.f));
        linkedHashMapW.put("num comments", new jz0(this.g.longValue()));
        linkedHashMapW.put("num likes", new jz0(this.h.longValue()));
        linkedHashMapW.put("post content id", new jz0(this.i.longValue()));
        linkedHashMapW.put("post id", new sz0(this.j));
        linkedHashMapW.put("post type", new sz0(this.k.getAnalyticsValue()));
        linkedHashMapW.put("post user id", new jz0(this.l.longValue()));
        linkedHashMapW.put("pro badge displayed", new gc0(this.m.booleanValue()));
        linkedHashMapW.put("reaction type", new sz0(this.n.getAnalyticsValue()));
        gb0Var.b("community feed react clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunityFeedReactClicked : ", sjk.e(new Pair("feed_location", this.a), new Pair("feed_position", Long.valueOf(this.b)), new Pair("feed_search_location", this.c), new Pair("feed_search_location_id", this.d), new Pair("feed_search_location_type", this.e), new Pair("is_removed", Boolean.valueOf(this.f)), new Pair("num_comments", this.g), new Pair("num_likes", this.h), new Pair("post_content_id", this.i), new Pair("post_id", this.j), new Pair("post_type", this.k), new Pair("post_user_id", this.l), new Pair("pro_badge_displayed", this.m), new Pair("reaction_type", this.n)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s75)) {
            return false;
        }
        s75 s75Var = (s75) obj;
        return this.a == s75Var.a && this.b == s75Var.b && Intrinsics.f(this.c, s75Var.c) && Intrinsics.f(this.d, s75Var.d) && Intrinsics.f(this.e, s75Var.e) && this.f == s75Var.f && this.g.equals(s75Var.g) && this.h.equals(s75Var.h) && this.i.equals(s75Var.i) && Intrinsics.f(this.j, s75Var.j) && this.k == s75Var.k && this.l.equals(s75Var.l) && this.m.equals(s75Var.m) && this.n == s75Var.n;
    }

    public final int hashCode() {
        int iB = u.b(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        return this.n.hashCode() + cy3.c(this.m, coi.e(this.l, (this.k.hashCode() + fbu.a(coi.e(this.i, coi.e(this.h, coi.e(this.g, jg3.b((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.f), 31), 31), 31), 31, this.j)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommunityFeedReactClickedEvent(feed_location=");
        sb.append(this.a);
        sb.append(", feed_position=");
        sb.append(this.b);
        rr4.B(sb, ", feed_search_location=", this.c, ", feed_search_location_id=", this.d);
        sb.append(", feed_search_location_type=");
        sb.append(this.e);
        sb.append(", is_removed=");
        sb.append(this.f);
        sb.append(", num_comments=");
        sb.append(this.g);
        sb.append(", num_likes=");
        sb.append(this.h);
        sb.append(", post_content_id=");
        sb.append(this.i);
        sb.append(", post_id=");
        sb.append(this.j);
        sb.append(", post_type=");
        sb.append(this.k);
        sb.append(", post_user_id=");
        sb.append(this.l);
        sb.append(", pro_badge_displayed=");
        sb.append(this.m);
        sb.append(", reaction_type=");
        sb.append(this.n);
        sb.append(")");
        return sb.toString();
    }
}
