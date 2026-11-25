package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class esg implements sy0, xa0 {
    public final Long a;
    public final String b;
    public final String c;
    public final wd0 d;

    public esg(Long l, String str, String str2, wd0 wd0Var) {
        this.a = l;
        this.b = str;
        this.c = str2;
        this.d = wd0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("item index", new jz0(this.a.longValue()));
        String str = this.b;
        if (str != null) {
            u.C(str, "item slug", linkedHashMapW);
        }
        String str2 = this.c;
        if (str2 != null) {
            u.C(str2, "item type", linkedHashMapW);
        }
        wd0 wd0Var = this.d;
        if (wd0Var != null) {
            linkedHashMapW.put("list location", new sz0(wd0Var.getAnalyticsValue()));
        }
        gb0Var.b("inspirational list viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("InspirationalListViewed : ", sjk.e(new Pair("item_index", this.a), new Pair("item_slug", this.b), new Pair("item_type", this.c), new Pair("list_location", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof esg)) {
            return false;
        }
        esg esgVar = (esg) obj;
        return this.a.equals(esgVar.a) && Intrinsics.f(this.b, esgVar.b) && Intrinsics.f(this.c, esgVar.c) && this.d == esgVar.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        wd0 wd0Var = this.d;
        return iHashCode3 + (wd0Var != null ? wd0Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbG = hza.g("InspirationalListViewedEvent(item_index=", this.a, ", item_slug=", this.b, ", item_type=");
        sbG.append(this.c);
        sbG.append(", list_location=");
        sbG.append(this.d);
        sbG.append(")");
        return sbG.toString();
    }
}
