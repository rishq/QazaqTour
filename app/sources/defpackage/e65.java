package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e65 implements sy0, xa0 {
    public final af0 a;
    public final String b;
    public final String c;
    public final String d;
    public final double e;

    public e65(af0 af0Var, String str, String str2, String str3, double d) {
        this.a = af0Var;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = d;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        af0 af0Var = this.a;
        if (af0Var != null) {
            linkedHashMapW.put("feed location", new sz0(af0Var.getAnalyticsValue()));
        }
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
        linkedHashMapW.put("total display time", new wc0(this.e));
        gb0Var.b("community feed exited", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunityFeedExited : ", sjk.e(new Pair("feed_location", this.a), new Pair("feed_search_location", this.b), new Pair("feed_search_location_id", this.c), new Pair("feed_search_location_type", this.d), new Pair("max_scroll_depth", null), new Pair("total_display_time", Double.valueOf(this.e))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e65)) {
            return false;
        }
        e65 e65Var = (e65) obj;
        return this.a == e65Var.a && Intrinsics.f(this.b, e65Var.b) && Intrinsics.f(this.c, e65Var.c) && Intrinsics.f(this.d, e65Var.d) && Double.compare(this.e, e65Var.e) == 0;
    }

    public final int hashCode() {
        af0 af0Var = this.a;
        int iHashCode = (af0Var == null ? 0 : af0Var.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        return Double.hashCode(this.e) + ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 961);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommunityFeedExitedEvent(feed_location=");
        sb.append(this.a);
        sb.append(", feed_search_location=");
        sb.append(this.b);
        sb.append(", feed_search_location_id=");
        rr4.B(sb, this.c, ", feed_search_location_type=", this.d, ", max_scroll_depth=null, total_display_time=");
        return d6e.f(this.e, ")", sb);
    }
}
