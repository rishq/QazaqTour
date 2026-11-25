package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v4v implements sy0, xa0, w2d {
    public final List a;
    public final Long b;
    public final String c;
    public final cs0 d;
    public final es0 e;
    public final up0 f;
    public final Long g;
    public final String h;
    public final qy0 i;
    public final ks0 j;

    public v4v(List list, Long l, String str, cs0 cs0Var, es0 es0Var, up0 up0Var, Long l2, String str2, qy0 qy0Var, ks0 ks0Var, int i) {
        list = (i & 1) != 0 ? null : list;
        up0Var = (i & 32) != 0 ? null : up0Var;
        str2 = (i & 1024) != 0 ? null : str2;
        qy0Var = (i & 2048) != 0 ? null : qy0Var;
        es0Var.getClass();
        ks0Var.getClass();
        this.a = list;
        this.b = l;
        this.c = str;
        this.d = cs0Var;
        this.e = es0Var;
        this.f = up0Var;
        this.g = l2;
        this.h = str2;
        this.i = qy0Var;
        this.j = ks0Var;
    }

    @Override // defpackage.w2d
    public final void a(un8 un8Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List list = this.a;
        if (list != null) {
            linkedHashMap.put("applied_filter_labels", new ez0(list));
        }
        linkedHashMap.put("click_position", new jz0(this.b.longValue()));
        String str = this.c;
        if (str != null) {
            u.C(str, "content_id", linkedHashMap);
        }
        cs0 cs0Var = this.d;
        if (cs0Var != null) {
            linkedHashMap.put("item_type", new sz0(cs0Var.getAnalyticsValue()));
        }
        linkedHashMap.put("location", new sz0(this.e.getAnalyticsValue()));
        up0 up0Var = this.f;
        if (up0Var != null) {
            linkedHashMap.put("poi_type", new sz0(up0Var.getAnalyticsValue()));
        }
        linkedHashMap.put("query_length", new jz0(this.g.longValue()));
        String str2 = this.h;
        if (str2 != null) {
            u.C(str2, "recommendation_type_raw", linkedHashMap);
        }
        qy0 qy0Var = this.i;
        if (qy0Var != null) {
            linkedHashMap.put("search_tab", new sz0(qy0Var.getAnalyticsValue()));
        }
        linkedHashMap.put("selection_type", new sz0(this.j.getAnalyticsValue()));
        linkedHashMap.put("amplitude_event", new gc0(true));
        un8Var.B("Search_Result_Clicked", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        List list = this.a;
        if (list != null) {
            linkedHashMapW.put("applied filter labels", new ez0(list));
        }
        linkedHashMapW.put("click position", new jz0(this.b.longValue()));
        String str = this.c;
        if (str != null) {
            u.C(str, "content id", linkedHashMapW);
        }
        cs0 cs0Var = this.d;
        if (cs0Var != null) {
            linkedHashMapW.put("item type", new sz0(cs0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("location", new sz0(this.e.getAnalyticsValue()));
        up0 up0Var = this.f;
        if (up0Var != null) {
            linkedHashMapW.put("poi type", new sz0(up0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("query length", new jz0(this.g.longValue()));
        String str2 = this.h;
        if (str2 != null) {
            u.C(str2, "recommendation type raw", linkedHashMapW);
        }
        qy0 qy0Var = this.i;
        if (qy0Var != null) {
            linkedHashMapW.put("search tab", new sz0(qy0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("selection type", new sz0(this.j.getAnalyticsValue()));
        gb0Var.b("search result clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("SearchResultClicked : ", sjk.e(new Pair("applied_filter_labels", this.a), new Pair("click_position", this.b), new Pair("content_id", this.c), new Pair("item_type", this.d), new Pair("location", this.e), new Pair("poi_type", this.f), new Pair("poi_type_raw", null), new Pair("query_id", null), new Pair("query_length", this.g), new Pair("query_text", null), new Pair("recommendation_type_raw", this.h), new Pair("search_tab", this.i), new Pair("selection_method", null), new Pair("selection_type", this.j)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v4v)) {
            return false;
        }
        v4v v4vVar = (v4v) obj;
        return Intrinsics.f(this.a, v4vVar.a) && this.b.equals(v4vVar.b) && Intrinsics.f(this.c, v4vVar.c) && this.d == v4vVar.d && this.e == v4vVar.e && this.f == v4vVar.f && this.g.equals(v4vVar.g) && Intrinsics.f(this.h, v4vVar.h) && this.i == v4vVar.i && this.j == v4vVar.j;
    }

    public final int hashCode() {
        List list = this.a;
        int iE = coi.e(this.b, (list == null ? 0 : list.hashCode()) * 31, 31);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        cs0 cs0Var = this.d;
        int iHashCode2 = (this.e.hashCode() + ((iHashCode + (cs0Var == null ? 0 : cs0Var.hashCode())) * 31)) * 31;
        up0 up0Var = this.f;
        int iE2 = coi.e(this.g, (iHashCode2 + (up0Var == null ? 0 : up0Var.hashCode())) * 29791, 961);
        String str2 = this.h;
        int iHashCode3 = (iE2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        qy0 qy0Var = this.i;
        return this.j.hashCode() + ((iHashCode3 + (qy0Var != null ? qy0Var.hashCode() : 0)) * 961);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchResultClickedEvent(applied_filter_labels=");
        sb.append(this.a);
        sb.append(", click_position=");
        sb.append(this.b);
        sb.append(", content_id=");
        sb.append(this.c);
        sb.append(", item_type=");
        sb.append(this.d);
        sb.append(", location=");
        sb.append(this.e);
        sb.append(", poi_type=");
        sb.append(this.f);
        sb.append(", poi_type_raw=null, query_id=null, query_length=");
        h18.s(sb, this.g, ", query_text=null, recommendation_type_raw=", this.h, ", search_tab=");
        sb.append(this.i);
        sb.append(", selection_method=null, selection_type=");
        sb.append(this.j);
        sb.append(")");
        return sb.toString();
    }
}
