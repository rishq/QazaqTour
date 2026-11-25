package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j65 implements sy0, xa0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public j65(String str, String str2, String str3, String str4) {
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "feed search location", linkedHashMapW);
        }
        String str2 = this.b;
        if (str2 != null) {
            u.C(str2, "feed search location id", linkedHashMapW);
        }
        String str3 = this.c;
        if (str3 != null) {
            u.C(str3, "feed search location type", linkedHashMapW);
        }
        linkedHashMapW.put("message type", new sz0(this.d));
        gb0Var.b("community feed message shown", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunityFeedMessageShown : ", sjk.e(new Pair("feed_search_location", this.a), new Pair("feed_search_location_id", this.b), new Pair("feed_search_location_type", this.c), new Pair("message_type", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j65)) {
            return false;
        }
        j65 j65Var = (j65) obj;
        return Intrinsics.f(this.a, j65Var.a) && Intrinsics.f(this.b, j65Var.b) && Intrinsics.f(this.c, j65Var.c) && Intrinsics.f(this.d, j65Var.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        return this.d.hashCode() + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return rr4.r(rr4.w("CommunityFeedMessageShownEvent(feed_search_location=", this.a, ", feed_search_location_id=", this.b, ", feed_search_location_type="), this.c, ", message_type=", this.d, ")");
    }
}
