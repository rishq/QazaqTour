package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d65 implements sy0, xa0 {
    public final af0 a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final Long f;
    public final Long g;
    public final long h;
    public final of0 i;
    public final String j;
    public final qf0 k;
    public final Long l;
    public final Boolean m;

    public d65(af0 af0Var, long j, String str, String str2, String str3, Long l, Long l2, long j2, of0 of0Var, String str4, qf0 qf0Var, Long l3, Boolean bool) {
        af0Var.getClass();
        of0Var.getClass();
        str4.getClass();
        qf0Var.getClass();
        this.a = af0Var;
        this.b = j;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = l;
        this.g = l2;
        this.h = j2;
        this.i = of0Var;
        this.j = str4;
        this.k = qf0Var;
        this.l = l3;
        this.m = bool;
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
        linkedHashMapW.put("post content id", new jz0(this.h));
        linkedHashMapW.put("post content type", new sz0(this.i.getAnalyticsValue()));
        linkedHashMapW.put("post id", new sz0(this.j));
        linkedHashMapW.put("post type", new sz0(this.k.getAnalyticsValue()));
        linkedHashMapW.put("post user id", new jz0(this.l.longValue()));
        linkedHashMapW.put("pro badge displayed", new gc0(this.m.booleanValue()));
        gb0Var.b("community feed download clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunityFeedDownloadClicked : ", sjk.e(new Pair("feed_location", this.a), new Pair("feed_position", Long.valueOf(this.b)), new Pair("feed_search_location", this.c), new Pair("feed_search_location_id", this.d), new Pair("feed_search_location_type", this.e), new Pair("num_comments", this.f), new Pair("num_likes", this.g), new Pair("post_content_id", Long.valueOf(this.h)), new Pair("post_content_type", this.i), new Pair("post_id", this.j), new Pair("post_type", this.k), new Pair("post_user_id", this.l), new Pair("pro_badge_displayed", this.m)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d65)) {
            return false;
        }
        d65 d65Var = (d65) obj;
        return this.a == d65Var.a && this.b == d65Var.b && Intrinsics.f(this.c, d65Var.c) && Intrinsics.f(this.d, d65Var.d) && Intrinsics.f(this.e, d65Var.e) && this.f.equals(d65Var.f) && this.g.equals(d65Var.g) && this.h == d65Var.h && this.i == d65Var.i && Intrinsics.f(this.j, d65Var.j) && this.k == d65Var.k && this.l.equals(d65Var.l) && this.m.equals(d65Var.m);
    }

    public final int hashCode() {
        int iB = u.b(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        return this.m.hashCode() + coi.e(this.l, (this.k.hashCode() + fbu.a((this.i.hashCode() + u.b(coi.e(this.g, coi.e(this.f, (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31), 31), 31, this.h)) * 31, 31, this.j)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommunityFeedDownloadClickedEvent(feed_location=");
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
        sb.append(", post_content_type=");
        sb.append(this.i);
        sb.append(", post_id=");
        sb.append(this.j);
        sb.append(", post_type=");
        sb.append(this.k);
        sb.append(", post_user_id=");
        sb.append(this.l);
        sb.append(", pro_badge_displayed=");
        sb.append(this.m);
        sb.append(")");
        return sb.toString();
    }
}
