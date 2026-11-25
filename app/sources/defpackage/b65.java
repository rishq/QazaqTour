package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b65 implements sy0, xa0 {
    public final af0 a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;
    public final long g;
    public final Long h;
    public final String i;
    public final qf0 j;
    public final long k;

    public b65(af0 af0Var, long j, String str, String str2, String str3, long j2, long j3, Long l, String str4, qf0 qf0Var, long j4) {
        af0Var.getClass();
        str4.getClass();
        qf0Var.getClass();
        this.a = af0Var;
        this.b = j;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = j2;
        this.g = j3;
        this.h = l;
        this.i = str4;
        this.j = qf0Var;
        this.k = j4;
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
        linkedHashMapW.put("num comments", new jz0(this.f));
        linkedHashMapW.put("num likes", new jz0(this.g));
        linkedHashMapW.put("post content id", new jz0(this.h.longValue()));
        linkedHashMapW.put("post id", new sz0(this.i));
        linkedHashMapW.put("post type", new sz0(this.j.getAnalyticsValue()));
        linkedHashMapW.put("post user id", new jz0(this.k));
        gb0Var.b("community feed comment list viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunityFeedCommentListViewed : ", sjk.e(new Pair("feed_location", this.a), new Pair("feed_position", Long.valueOf(this.b)), new Pair("feed_search_location", this.c), new Pair("feed_search_location_id", this.d), new Pair("feed_search_location_type", this.e), new Pair("num_comments", Long.valueOf(this.f)), new Pair("num_likes", Long.valueOf(this.g)), new Pair("post_content_id", this.h), new Pair("post_id", this.i), new Pair("post_type", this.j), new Pair("post_user_id", Long.valueOf(this.k))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b65)) {
            return false;
        }
        b65 b65Var = (b65) obj;
        return this.a == b65Var.a && this.b == b65Var.b && Intrinsics.f(this.c, b65Var.c) && Intrinsics.f(this.d, b65Var.d) && Intrinsics.f(this.e, b65Var.e) && this.f == b65Var.f && this.g == b65Var.g && this.h.equals(b65Var.h) && Intrinsics.f(this.i, b65Var.i) && this.j == b65Var.j && this.k == b65Var.k;
    }

    public final int hashCode() {
        int iB = u.b(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        return Long.hashCode(this.k) + ((this.j.hashCode() + fbu.a(coi.e(this.h, u.b(u.b((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.f), 31, this.g), 31), 31, this.i)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommunityFeedCommentListViewedEvent(feed_location=");
        sb.append(this.a);
        sb.append(", feed_position=");
        sb.append(this.b);
        rr4.B(sb, ", feed_search_location=", this.c, ", feed_search_location_id=", this.d);
        cy3.s(sb, ", feed_search_location_type=", this.e, ", num_comments=");
        sb.append(this.f);
        u.B(this.g, ", num_likes=", ", post_content_id=", sb);
        h18.s(sb, this.h, ", post_id=", this.i, ", post_type=");
        sb.append(this.j);
        sb.append(", post_user_id=");
        sb.append(this.k);
        sb.append(")");
        return sb.toString();
    }
}
