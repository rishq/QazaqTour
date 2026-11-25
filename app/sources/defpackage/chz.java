package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class chz implements sy0, xa0, w2d {
    public final ov0 a;
    public final ae0 b;
    public final wi0 c;
    public final String d;
    public final String e;
    public final String f;
    public final am0 g;
    public final String h;
    public final Long i;
    public final cv0 j;
    public final String k;

    public chz(ov0 ov0Var, ae0 ae0Var, wi0 wi0Var, String str, String str2, String str3, am0 am0Var, String str4, Long l, cv0 cv0Var, String str5, int i) {
        ov0Var = (i & 2) != 0 ? null : ov0Var;
        ae0Var = (i & 4) != 0 ? null : ae0Var;
        wi0Var = (i & 8) != 0 ? null : wi0Var;
        str = (i & 32) != 0 ? null : str;
        str2 = (i & 64) != 0 ? null : str2;
        str3 = (i & 128) != 0 ? null : str3;
        am0Var = (i & 256) != 0 ? null : am0Var;
        str4 = (i & 512) != 0 ? null : str4;
        l = (i & 1024) != 0 ? null : l;
        cv0Var = (i & 131072) != 0 ? null : cv0Var;
        str5.getClass();
        this.a = ov0Var;
        this.b = ae0Var;
        this.c = wi0Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = am0Var;
        this.h = str4;
        this.i = l;
        this.j = cv0Var;
        this.k = str5;
    }

    @Override // defpackage.w2d
    public final void a(un8 un8Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ov0 ov0Var = this.a;
        if (ov0Var != null) {
            linkedHashMap.put("card_location", new sz0(ov0Var.getAnalyticsValue()));
        }
        ae0 ae0Var = this.b;
        if (ae0Var != null) {
            linkedHashMap.put("detailed_card_location", new sz0(ae0Var.getAnalyticsValue()));
        }
        wi0 wi0Var = this.c;
        if (wi0Var != null) {
            linkedHashMap.put("gallerysection", new sz0(wi0Var.getAnalyticsValue()));
        }
        String str = this.d;
        if (str != null) {
            u.C(str, "hike_event_id", linkedHashMap);
        }
        String str2 = this.e;
        if (str2 != null) {
            u.C(str2, "inspirational_list_type", linkedHashMap);
        }
        String str3 = this.f;
        if (str3 != null) {
            u.C(str3, "inspirational_page_slug", linkedHashMap);
        }
        am0 am0Var = this.g;
        if (am0Var != null) {
            linkedHashMap.put("navigated_from", new sz0(am0Var.getAnalyticsValue()));
        }
        String str4 = this.h;
        if (str4 != null) {
            u.C(str4, mcp.ParkIdAttributeKey, linkedHashMap);
        }
        Long l = this.i;
        if (l != null) {
            linkedHashMap.put("photo_id", new jz0(l.longValue()));
        }
        cv0 cv0Var = this.j;
        if (cv0Var != null) {
            linkedHashMap.put("tap_feature", new sz0(cv0Var.getAnalyticsValue()));
        }
        linkedHashMap.put("trail_id", new sz0(this.k));
        linkedHashMap.put("amplitude_event", new gc0(true));
        un8Var.B("Trail_Card_Clicked", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        ov0 ov0Var = this.a;
        if (ov0Var != null) {
            linkedHashMapW.put("card location", new sz0(ov0Var.getAnalyticsValue()));
        }
        ae0 ae0Var = this.b;
        if (ae0Var != null) {
            linkedHashMapW.put("detailed card location", new sz0(ae0Var.getAnalyticsValue()));
        }
        wi0 wi0Var = this.c;
        if (wi0Var != null) {
            linkedHashMapW.put("gallerysection", new sz0(wi0Var.getAnalyticsValue()));
        }
        String str = this.d;
        if (str != null) {
            u.C(str, "hike event id", linkedHashMapW);
        }
        String str2 = this.e;
        if (str2 != null) {
            u.C(str2, "inspirational list type", linkedHashMapW);
        }
        String str3 = this.f;
        if (str3 != null) {
            u.C(str3, "inspirational page slug", linkedHashMapW);
        }
        am0 am0Var = this.g;
        if (am0Var != null) {
            linkedHashMapW.put("navigated from", new sz0(am0Var.getAnalyticsValue()));
        }
        String str4 = this.h;
        if (str4 != null) {
            u.C(str4, "park id", linkedHashMapW);
        }
        Long l = this.i;
        if (l != null) {
            linkedHashMapW.put("photo id", new jz0(l.longValue()));
        }
        cv0 cv0Var = this.j;
        if (cv0Var != null) {
            linkedHashMapW.put("tap feature", new sz0(cv0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("trail id", new sz0(this.k));
        gb0Var.b("trail card clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailCardClicked : ", sjk.e(new Pair("card_index", null), new Pair("card_location", this.a), new Pair("detailed_card_location", this.b), new Pair("gallerysection", this.c), new Pair("has_community_insights", null), new Pair("hike_event_id", this.d), new Pair("inspirational_list_type", this.e), new Pair("inspirational_page_slug", this.f), new Pair("navigated_from", this.g), new Pair(mcp.ParkIdAttributeKey, this.h), new Pair("photo_id", this.i), new Pair("river_filter_set", null), new Pair("river_index", null), new Pair("river_item_index", null), new Pair("river_section_type", null), new Pair("river_title", null), new Pair("river_title_filter", null), new Pair("tap_feature", this.j), new Pair("trail_id", this.k), new Pair("ugc_badge_count", null), new Pair("ugc_badge_shown", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof chz)) {
            return false;
        }
        chz chzVar = (chz) obj;
        return this.a == chzVar.a && this.b == chzVar.b && this.c == chzVar.c && Intrinsics.f(this.d, chzVar.d) && Intrinsics.f(this.e, chzVar.e) && Intrinsics.f(this.f, chzVar.f) && this.g == chzVar.g && Intrinsics.f(this.h, chzVar.h) && Intrinsics.f(this.i, chzVar.i) && this.j == chzVar.j && Intrinsics.f(this.k, chzVar.k);
    }

    public final int hashCode() {
        ov0 ov0Var = this.a;
        int iHashCode = (ov0Var == null ? 0 : ov0Var.hashCode()) * 31;
        ae0 ae0Var = this.b;
        int iHashCode2 = (iHashCode + (ae0Var == null ? 0 : ae0Var.hashCode())) * 31;
        wi0 wi0Var = this.c;
        int iHashCode3 = (iHashCode2 + (wi0Var == null ? 0 : wi0Var.hashCode())) * 961;
        String str = this.d;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        am0 am0Var = this.g;
        int iHashCode7 = (iHashCode6 + (am0Var == null ? 0 : am0Var.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l = this.i;
        int iHashCode9 = (iHashCode8 + (l == null ? 0 : l.hashCode())) * 1742810335;
        cv0 cv0Var = this.j;
        return fbu.a((iHashCode9 + (cv0Var != null ? cv0Var.hashCode() : 0)) * 31, 961, this.k);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrailCardClickedEvent(card_index=null, card_location=");
        sb.append(this.a);
        sb.append(", detailed_card_location=");
        sb.append(this.b);
        sb.append(", gallerysection=");
        sb.append(this.c);
        sb.append(", has_community_insights=null, hike_event_id=");
        sb.append(this.d);
        sb.append(", inspirational_list_type=");
        rr4.B(sb, this.e, ", inspirational_page_slug=", this.f, ", navigated_from=");
        sb.append(this.g);
        sb.append(", park_id=");
        sb.append(this.h);
        sb.append(", photo_id=");
        sb.append(this.i);
        sb.append(", river_filter_set=null, river_index=null, river_item_index=null, river_section_type=null, river_title=null, river_title_filter=null, tap_feature=");
        sb.append(this.j);
        sb.append(", trail_id=");
        return u.p(sb, this.k, ", ugc_badge_count=null, ugc_badge_shown=null)");
    }
}
