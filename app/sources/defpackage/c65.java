package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c65 implements sy0, xa0 {
    public final String a;
    public final String b;
    public final af0 c;
    public final long d;
    public final String e;
    public final String f;
    public final String g;
    public final long h;
    public final long i;
    public final Long j;
    public final String k;
    public final qf0 l;
    public final long m;

    public c65(String str, String str2, af0 af0Var, long j, String str3, String str4, String str5, long j2, long j3, Long l, String str6, qf0 qf0Var, long j4) {
        str.getClass();
        str2.getClass();
        af0Var.getClass();
        str6.getClass();
        qf0Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = af0Var;
        this.d = j;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = j2;
        this.i = j3;
        this.j = l;
        this.k = str6;
        this.l = qf0Var;
        this.m = j4;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("comment id", new sz0(this.a));
        linkedHashMapW.put("comment text", new sz0(this.b));
        linkedHashMapW.put("feed location", new sz0(this.c.getAnalyticsValue()));
        linkedHashMapW.put("feed position", new jz0(this.d));
        String str = this.e;
        if (str != null) {
            u.C(str, "feed search location", linkedHashMapW);
        }
        String str2 = this.f;
        if (str2 != null) {
            u.C(str2, "feed search location id", linkedHashMapW);
        }
        String str3 = this.g;
        if (str3 != null) {
            u.C(str3, "feed search location type", linkedHashMapW);
        }
        linkedHashMapW.put("num comments", new jz0(this.h));
        linkedHashMapW.put("num likes", new jz0(this.i));
        linkedHashMapW.put("post content id", new jz0(this.j.longValue()));
        linkedHashMapW.put("post id", new sz0(this.k));
        linkedHashMapW.put("post type", new sz0(this.l.getAnalyticsValue()));
        linkedHashMapW.put("post user id", new jz0(this.m));
        gb0Var.b("community feed comment posted", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunityFeedCommentPosted : ", sjk.e(new Pair("comment_id", this.a), new Pair("comment_text", this.b), new Pair("feed_location", this.c), new Pair("feed_position", Long.valueOf(this.d)), new Pair("feed_search_location", this.e), new Pair("feed_search_location_id", this.f), new Pair("feed_search_location_type", this.g), new Pair("num_comments", Long.valueOf(this.h)), new Pair("num_likes", Long.valueOf(this.i)), new Pair("post_content_id", this.j), new Pair("post_id", this.k), new Pair("post_type", this.l), new Pair("post_user_id", Long.valueOf(this.m))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c65)) {
            return false;
        }
        c65 c65Var = (c65) obj;
        return Intrinsics.f(this.a, c65Var.a) && Intrinsics.f(this.b, c65Var.b) && this.c == c65Var.c && this.d == c65Var.d && Intrinsics.f(this.e, c65Var.e) && Intrinsics.f(this.f, c65Var.f) && Intrinsics.f(this.g, c65Var.g) && this.h == c65Var.h && this.i == c65Var.i && this.j.equals(c65Var.j) && Intrinsics.f(this.k, c65Var.k) && this.l == c65Var.l && this.m == c65Var.m;
    }

    public final int hashCode() {
        int iB = u.b((this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b)) * 31, 31, this.d);
        String str = this.e;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        return Long.hashCode(this.m) + ((this.l.hashCode() + fbu.a(coi.e(this.j, u.b(u.b((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.h), 31, this.i), 31), 31, this.k)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("CommunityFeedCommentPostedEvent(comment_id=", this.a, ", comment_text=", this.b, ", feed_location=");
        sbW.append(this.c);
        sbW.append(", feed_position=");
        sbW.append(this.d);
        rr4.B(sbW, ", feed_search_location=", this.e, ", feed_search_location_id=", this.f);
        cy3.s(sbW, ", feed_search_location_type=", this.g, ", num_comments=");
        sbW.append(this.h);
        u.B(this.i, ", num_likes=", ", post_content_id=", sbW);
        h18.s(sbW, this.j, ", post_id=", this.k, ", post_type=");
        sbW.append(this.l);
        sbW.append(", post_user_id=");
        sbW.append(this.m);
        sbW.append(")");
        return sbW.toString();
    }
}
