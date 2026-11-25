package defpackage;

import com.appsflyer.AdRevenueScheme;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i0t implements sy0, xa0 {
    public final String a;
    public final String b;
    public final Long c;
    public final gd0 d;

    public i0t(String str, String str2, Long l, gd0 gd0Var) {
        gd0Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = l;
        this.d = gd0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "adunitpath", linkedHashMapW);
        }
        String str2 = this.b;
        if (str2 != null) {
            u.C(str2, "advertiser", linkedHashMapW);
        }
        Long l = this.c;
        if (l != null) {
            linkedHashMapW.put("advertiser id", new jz0(l.longValue()));
        }
        linkedHashMapW.put("location", new sz0(this.d.getAnalyticsValue()));
        gb0Var.b("remove ad clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("RemoveAdClicked : ", sjk.e(new Pair(AdRevenueScheme.AD_TYPE, null), new Pair("adunitpath", this.a), new Pair("advertiser", this.b), new Pair("advertiser_id", this.c), new Pair("location", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0t)) {
            return false;
        }
        i0t i0tVar = (i0t) obj;
        return Intrinsics.f(this.a, i0tVar.a) && Intrinsics.f(this.b, i0tVar.b) && Intrinsics.f(this.c, i0tVar.c) && this.d == i0tVar.d;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.c;
        return this.d.hashCode() + ((iHashCode2 + (l != null ? l.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("RemoveAdClickedEvent(ad_type=null, adunitpath=", this.a, ", advertiser=", this.b, ", advertiser_id=");
        sbW.append(this.c);
        sbW.append(", location=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
