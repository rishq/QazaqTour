package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p75 implements sy0, xa0 {
    public final af0 a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;
    public final long g;
    public final long h;
    public final String i;
    public final long j;
    public final of0 k;
    public final String l;
    public final qf0 m;
    public final long n;

    public p75(af0 af0Var, long j, String str, String str2, String str3, long j2, long j3, long j4, String str4, long j5, of0 of0Var, String str5, qf0 qf0Var, long j6) {
        af0Var.getClass();
        str4.getClass();
        of0Var.getClass();
        str5.getClass();
        qf0Var.getClass();
        this.a = af0Var;
        this.b = j;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = j2;
        this.g = j3;
        this.h = j4;
        this.i = str4;
        this.j = j5;
        this.k = of0Var;
        this.l = str5;
        this.m = qf0Var;
        this.n = j6;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("feed location", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("feed position", new jz0(this.b));
        u.C(this.c, "feed search location", linkedHashMapW);
        u.C(this.d, "feed search location id", linkedHashMapW);
        linkedHashMapW.put("feed search location type", new sz0(this.e));
        linkedHashMapW.put("num comments", new jz0(this.f));
        linkedHashMapW.put("num likes", new jz0(this.g));
        linkedHashMapW.put("num post content", new jz0(this.h));
        linkedHashMapW.put("post content id", new sz0(this.i));
        linkedHashMapW.put("post content position", new jz0(this.j));
        linkedHashMapW.put("post content type", new sz0(this.k.getAnalyticsValue()));
        linkedHashMapW.put("post id", new sz0(this.l));
        linkedHashMapW.put("post type", new sz0(this.m.getAnalyticsValue()));
        linkedHashMapW.put("post user id", new jz0(this.n));
        gb0Var.b("community feed post content swiped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunityFeedPostContentSwiped : ", sjk.e(new Pair("feed_location", this.a), new Pair("feed_position", Long.valueOf(this.b)), new Pair("feed_search_location", this.c), new Pair("feed_search_location_id", this.d), new Pair("feed_search_location_type", this.e), new Pair("num_comments", Long.valueOf(this.f)), new Pair("num_likes", Long.valueOf(this.g)), new Pair("num_post_content", Long.valueOf(this.h)), new Pair("post_content_id", this.i), new Pair("post_content_position", Long.valueOf(this.j)), new Pair("post_content_type", this.k), new Pair("post_id", this.l), new Pair("post_type", this.m), new Pair("post_user_id", Long.valueOf(this.n))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p75)) {
            return false;
        }
        p75 p75Var = (p75) obj;
        return this.a == p75Var.a && this.b == p75Var.b && this.c.equals(p75Var.c) && this.d.equals(p75Var.d) && this.e.equals(p75Var.e) && this.f == p75Var.f && this.g == p75Var.g && this.h == p75Var.h && Intrinsics.f(this.i, p75Var.i) && this.j == p75Var.j && this.k == p75Var.k && Intrinsics.f(this.l, p75Var.l) && this.m == p75Var.m && this.n == p75Var.n;
    }

    public final int hashCode() {
        return Long.hashCode(this.n) + ((this.m.hashCode() + fbu.a((this.k.hashCode() + u.b(fbu.a(u.b(u.b(u.b(fbu.a(fbu.a(fbu.a(u.b(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j)) * 31, 31, this.l)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommunityFeedPostContentSwipedEvent(feed_location=");
        sb.append(this.a);
        sb.append(", feed_position=");
        sb.append(this.b);
        rr4.B(sb, ", feed_search_location=", this.c, ", feed_search_location_id=", this.d);
        cy3.s(sb, ", feed_search_location_type=", this.e, ", num_comments=");
        sb.append(this.f);
        u.B(this.g, ", num_likes=", ", num_post_content=", sb);
        jg3.j(this.h, ", post_content_id=", this.i, sb);
        u.B(this.j, ", post_content_position=", ", post_content_type=", sb);
        sb.append(this.k);
        sb.append(", post_id=");
        sb.append(this.l);
        sb.append(", post_type=");
        sb.append(this.m);
        sb.append(", post_user_id=");
        sb.append(this.n);
        sb.append(")");
        return sb.toString();
    }
}
