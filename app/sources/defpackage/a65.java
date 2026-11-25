package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a65 implements sy0, xa0 {
    public final String a;
    public final String b;
    public final String c;
    public final af0 d;
    public final long e;
    public final String f;
    public final String g;
    public final String h;
    public final long i;
    public final long j;
    public final boolean k;
    public final Long l;
    public final String m;
    public final qf0 n;
    public final long o;

    public a65(String str, String str2, String str3, af0 af0Var, long j, String str4, String str5, String str6, long j2, long j3, boolean z, Long l, String str7, qf0 qf0Var, long j4) {
        str.getClass();
        str3.getClass();
        af0Var.getClass();
        str7.getClass();
        qf0Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = af0Var;
        this.e = j;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = j2;
        this.j = j3;
        this.k = z;
        this.l = l;
        this.m = str7;
        this.n = qf0Var;
        this.o = j4;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("comment id", new sz0(this.a));
        String str = this.b;
        if (str != null) {
            u.C(str, "comment owner user id", linkedHashMapW);
        }
        linkedHashMapW.put("comment text", new sz0(this.c));
        linkedHashMapW.put("feed location", new sz0(this.d.getAnalyticsValue()));
        linkedHashMapW.put("feed position", new jz0(this.e));
        String str2 = this.f;
        if (str2 != null) {
            u.C(str2, "feed search location", linkedHashMapW);
        }
        String str3 = this.g;
        if (str3 != null) {
            u.C(str3, "feed search location id", linkedHashMapW);
        }
        String str4 = this.h;
        if (str4 != null) {
            u.C(str4, "feed search location type", linkedHashMapW);
        }
        linkedHashMapW.put("num comments", new jz0(this.i));
        linkedHashMapW.put("num likes", new jz0(this.j));
        linkedHashMapW.put("owned by user", new gc0(this.k));
        linkedHashMapW.put("post content id", new jz0(this.l.longValue()));
        linkedHashMapW.put("post id", new sz0(this.m));
        linkedHashMapW.put("post type", new sz0(this.n.getAnalyticsValue()));
        linkedHashMapW.put("post user id", new jz0(this.o));
        gb0Var.b("community feed comment deleted", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunityFeedCommentDeleted : ", sjk.e(new Pair("comment_id", this.a), new Pair("comment_owner_user_id", this.b), new Pair("comment_text", this.c), new Pair("feed_location", this.d), new Pair("feed_position", Long.valueOf(this.e)), new Pair("feed_search_location", this.f), new Pair("feed_search_location_id", this.g), new Pair("feed_search_location_type", this.h), new Pair("num_comments", Long.valueOf(this.i)), new Pair("num_likes", Long.valueOf(this.j)), new Pair("owned_by_user", Boolean.valueOf(this.k)), new Pair("post_content_id", this.l), new Pair("post_id", this.m), new Pair("post_type", this.n), new Pair("post_user_id", Long.valueOf(this.o))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a65)) {
            return false;
        }
        a65 a65Var = (a65) obj;
        return Intrinsics.f(this.a, a65Var.a) && Intrinsics.f(this.b, a65Var.b) && Intrinsics.f(this.c, a65Var.c) && this.d == a65Var.d && this.e == a65Var.e && Intrinsics.f(this.f, a65Var.f) && Intrinsics.f(this.g, a65Var.g) && Intrinsics.f(this.h, a65Var.h) && this.i == a65Var.i && this.j == a65Var.j && this.k == a65Var.k && this.l.equals(a65Var.l) && Intrinsics.f(this.m, a65Var.m) && this.n == a65Var.n && this.o == a65Var.o;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iB = u.b((this.d.hashCode() + fbu.a((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c)) * 31, 31, this.e);
        String str2 = this.f;
        int iHashCode2 = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        return Long.hashCode(this.o) + ((this.n.hashCode() + fbu.a(coi.e(this.l, jg3.b(u.b(u.b((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31, 31, this.i), 31, this.j), 31, this.k), 31), 31, this.m)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("CommunityFeedCommentDeletedEvent(comment_id=", this.a, ", comment_owner_user_id=", this.b, ", comment_text=");
        sbW.append(this.c);
        sbW.append(", feed_location=");
        sbW.append(this.d);
        sbW.append(", feed_position=");
        jg3.j(this.e, ", feed_search_location=", this.f, sbW);
        rr4.B(sbW, ", feed_search_location_id=", this.g, ", feed_search_location_type=", this.h);
        u.B(this.i, ", num_comments=", ", num_likes=", sbW);
        sbW.append(this.j);
        sbW.append(", owned_by_user=");
        sbW.append(this.k);
        sbW.append(", post_content_id=");
        sbW.append(this.l);
        sbW.append(", post_id=");
        sbW.append(this.m);
        sbW.append(", post_type=");
        sbW.append(this.n);
        sbW.append(", post_user_id=");
        return d6e.r(sbW, ")", this.o);
    }
}
