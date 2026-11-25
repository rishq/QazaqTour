package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i65 implements sy0, xa0 {
    public final double a;
    public final af0 b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public i65(double d, af0 af0Var, String str, String str2, String str3, String str4) {
        this.a = d;
        this.b = af0Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("duration", new wc0(this.a));
        linkedHashMapW.put("feed location", new sz0(this.b.getAnalyticsValue()));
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
        u.C(this.f, "feed user id", linkedHashMapW);
        gb0Var.b("community feed load time", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunityFeedLoadTime : ", sjk.e(new Pair("duration", Double.valueOf(this.a)), new Pair("feed_location", this.b), new Pair("feed_search_location", this.c), new Pair("feed_search_location_id", this.d), new Pair("feed_search_location_type", this.e), new Pair("feed_type", null), new Pair("feed_user_id", this.f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i65)) {
            return false;
        }
        i65 i65Var = (i65) obj;
        return Double.compare(this.a, i65Var.a) == 0 && this.b == i65Var.b && Intrinsics.f(this.c, i65Var.c) && Intrinsics.f(this.d, i65Var.d) && Intrinsics.f(this.e, i65Var.e) && this.f.equals(i65Var.f);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Double.hashCode(this.a) * 31)) * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        return this.f.hashCode() + ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 961);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommunityFeedLoadTimeEvent(duration=");
        sb.append(this.a);
        sb.append(", feed_location=");
        sb.append(this.b);
        rr4.B(sb, ", feed_search_location=", this.c, ", feed_search_location_id=", this.d);
        rr4.B(sb, ", feed_search_location_type=", this.e, ", feed_type=null, feed_user_id=", this.f);
        sb.append(")");
        return sb.toString();
    }
}
