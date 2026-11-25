package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k65 implements sy0, xa0 {
    public final af0 a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;
    public final long g;
    public final long h;
    public final List i;

    public k65(af0 af0Var, String str, String str2, String str3, String str4, long j, long j2, long j3, List list) {
        af0Var.getClass();
        list.getClass();
        this.a = af0Var;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = j;
        this.g = j2;
        this.h = j3;
        this.i = list;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("feed location", new sz0(this.a.getAnalyticsValue()));
        String str = this.b;
        if (str != null) {
            u.C(str, "feed search location", linkedHashMapW);
        }
        String str2 = this.c;
        if (str2 != null) {
            u.C(str2, "feed search location id", linkedHashMapW);
        }
        String str3 = this.d;
        if (str3 != null) {
            u.C(str3, "feed search location type", linkedHashMapW);
        }
        String str4 = this.e;
        if (str4 != null) {
            u.C(str4, "feed user id", linkedHashMapW);
        }
        linkedHashMapW.put("max items", new jz0(this.f));
        linkedHashMapW.put("page item count", new jz0(this.g));
        linkedHashMapW.put("page position", new jz0(this.h));
        linkedHashMapW.put("sections list", new ez0(this.i));
        gb0Var.b("community feed page loaded", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunityFeedPageLoaded : ", sjk.e(new Pair("feed_location", this.a), new Pair("feed_search_location", this.b), new Pair("feed_search_location_id", this.c), new Pair("feed_search_location_type", this.d), new Pair("feed_user_id", this.e), new Pair("max_items", Long.valueOf(this.f)), new Pair("page_item_count", Long.valueOf(this.g)), new Pair("page_position", Long.valueOf(this.h)), new Pair("sections_list", this.i)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k65)) {
            return false;
        }
        k65 k65Var = (k65) obj;
        return this.a == k65Var.a && Intrinsics.f(this.b, k65Var.b) && Intrinsics.f(this.c, k65Var.c) && Intrinsics.f(this.d, k65Var.d) && Intrinsics.f(this.e, k65Var.e) && this.f == k65Var.f && this.g == k65Var.g && this.h == k65Var.h && Intrinsics.f(this.i, k65Var.i);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        return this.i.hashCode() + u.b(u.b(u.b((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31, 31, this.f), 31, this.g), 31, this.h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommunityFeedPageLoadedEvent(feed_location=");
        sb.append(this.a);
        sb.append(", feed_search_location=");
        sb.append(this.b);
        sb.append(", feed_search_location_id=");
        rr4.B(sb, this.c, ", feed_search_location_type=", this.d, ", feed_user_id=");
        sh5.t(this.f, this.e, ", max_items=", sb);
        u.B(this.g, ", page_item_count=", ", page_position=", sb);
        sb.append(this.h);
        sb.append(", sections_list=");
        sb.append(this.i);
        sb.append(")");
        return sb.toString();
    }
}
