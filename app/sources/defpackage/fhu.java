package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fhu implements sy0, xa0 {
    public final ae0 a;
    public final String b;
    public final Long c;
    public final ol0 d;
    public final am0 e;
    public final String f;
    public final kl0 g;
    public final Long h;

    public fhu(ae0 ae0Var, String str, Long l, ol0 ol0Var, am0 am0Var, String str2, kl0 kl0Var, Long l2, int i) {
        ae0Var = (i & 1) != 0 ? null : ae0Var;
        str = (i & 4) != 0 ? null : str;
        l = (i & 8) != 0 ? null : l;
        am0Var = (i & 32) != 0 ? null : am0Var;
        str2 = (i & 64) != 0 ? null : str2;
        l2 = (i & 256) != 0 ? null : l2;
        ol0Var.getClass();
        this.a = ae0Var;
        this.b = str;
        this.c = l;
        this.d = ol0Var;
        this.e = am0Var;
        this.f = str2;
        this.g = kl0Var;
        this.h = l2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        ae0 ae0Var = this.a;
        if (ae0Var != null) {
            linkedHashMapW.put("detailed card location", new sz0(ae0Var.getAnalyticsValue()));
        }
        String str = this.b;
        if (str != null) {
            u.C(str, "inspirational list type", linkedHashMapW);
        }
        Long l = this.c;
        if (l != null) {
            linkedHashMapW.put("map id", new jz0(l.longValue()));
        }
        linkedHashMapW.put("map type", new sz0(this.d.getAnalyticsValue()));
        am0 am0Var = this.e;
        if (am0Var != null) {
            linkedHashMapW.put("navigated from", new sz0(am0Var.getAnalyticsValue()));
        }
        String str2 = this.f;
        if (str2 != null) {
            u.C(str2, "park id", linkedHashMapW);
        }
        kl0 kl0Var = this.g;
        if (kl0Var != null) {
            linkedHashMapW.put("save location", new sz0(kl0Var.getAnalyticsValue()));
        }
        Long l2 = this.h;
        if (l2 != null) {
            linkedHashMapW.put("trail id", new jz0(l2.longValue()));
        }
        gb0Var.b("save clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("SaveClicked : ", sjk.e(new Pair("detailed_card_location", this.a), new Pair("has_community_insights", null), new Pair("inspirational_list_type", this.b), new Pair("map_id", this.c), new Pair("map_type", this.d), new Pair("navigated_from", this.e), new Pair(mcp.ParkIdAttributeKey, this.f), new Pair("save_location", this.g), new Pair("trail_id", this.h), new Pair("trail_page_type", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fhu)) {
            return false;
        }
        fhu fhuVar = (fhu) obj;
        return this.a == fhuVar.a && Intrinsics.f(this.b, fhuVar.b) && Intrinsics.f(this.c, fhuVar.c) && this.d == fhuVar.d && this.e == fhuVar.e && Intrinsics.f(this.f, fhuVar.f) && this.g == fhuVar.g && Intrinsics.f(this.h, fhuVar.h);
    }

    public final int hashCode() {
        ae0 ae0Var = this.a;
        int iHashCode = (ae0Var == null ? 0 : ae0Var.hashCode()) * 961;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.c;
        int iHashCode3 = (this.d.hashCode() + ((iHashCode2 + (l == null ? 0 : l.hashCode())) * 31)) * 31;
        am0 am0Var = this.e;
        int iHashCode4 = (iHashCode3 + (am0Var == null ? 0 : am0Var.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        kl0 kl0Var = this.g;
        int iHashCode6 = (iHashCode5 + (kl0Var == null ? 0 : kl0Var.hashCode())) * 31;
        Long l2 = this.h;
        return (iHashCode6 + (l2 != null ? l2.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "SaveClickedEvent(detailed_card_location=" + this.a + ", has_community_insights=null, inspirational_list_type=" + this.b + ", map_id=" + this.c + ", map_type=" + this.d + ", navigated_from=" + this.e + ", park_id=" + this.f + ", save_location=" + this.g + ", trail_id=" + this.h + ", trail_page_type=null)";
    }
}
