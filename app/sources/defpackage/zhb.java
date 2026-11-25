package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zhb implements sy0, xa0 {
    public final Boolean a;
    public final double b;
    public final double c;
    public final long d;
    public final long e;
    public final Long f;
    public final long g;
    public final long h;
    public final ArrayList i;
    public final double j;

    public zhb(Boolean bool, double d, double d2, long j, long j2, Long l, long j3, long j4, ArrayList arrayList, double d3) {
        this.a = bool;
        this.b = d;
        this.c = d2;
        this.d = j;
        this.e = j2;
        this.f = l;
        this.g = j3;
        this.h = j4;
        this.i = arrayList;
        this.j = d3;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("heatmap turned on", new gc0(this.a.booleanValue()));
        linkedHashMapW.put("lat", new wc0(this.b));
        linkedHashMapW.put("lng", new wc0(this.c));
        linkedHashMapW.put("num closed pins viewed", new jz0(this.d));
        linkedHashMapW.put("num completed pins viewed", new jz0(this.e));
        linkedHashMapW.put("num pois", new jz0(this.f.longValue()));
        linkedHashMapW.put("num results returned", new jz0(this.g));
        linkedHashMapW.put("num saved pins viewed", new jz0(this.h));
        ArrayList arrayList = this.i;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((ml0) it.next()).getAnalyticsValue());
        }
        linkedHashMapW.put("overlays applied", new ez0(arrayList2));
        linkedHashMapW.put("zoom level", new wc0(this.j));
        gb0Var.b("explore map view viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ExploreMapViewViewed : ", sjk.e(new Pair("heatmap_turned_on", this.a), new Pair("lat", Double.valueOf(this.b)), new Pair("lng", Double.valueOf(this.c)), new Pair("num_closed_pins_viewed", Long.valueOf(this.d)), new Pair("num_completed_pins_viewed", Long.valueOf(this.e)), new Pair("num_pois", this.f), new Pair("num_results_returned", Long.valueOf(this.g)), new Pair("num_saved_pins_viewed", Long.valueOf(this.h)), new Pair("overlays_applied", this.i), new Pair("zoom_level", Double.valueOf(this.j))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zhb)) {
            return false;
        }
        zhb zhbVar = (zhb) obj;
        return this.a.equals(zhbVar.a) && Double.compare(this.b, zhbVar.b) == 0 && Double.compare(this.c, zhbVar.c) == 0 && this.d == zhbVar.d && this.e == zhbVar.e && this.f.equals(zhbVar.f) && this.g == zhbVar.g && this.h == zhbVar.h && this.i.equals(zhbVar.i) && Double.compare(this.j, zhbVar.j) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.j) + jwo.c(this.i, u.b(u.b(coi.e(this.f, u.b(u.b(jg3.a(this.c, jg3.a(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d), 31, this.e), 31), 31, this.g), 31, this.h), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExploreMapViewViewedEvent(heatmap_turned_on=");
        sb.append(this.a);
        sb.append(", lat=");
        sb.append(this.b);
        jg3.o(sb, ", lng=", this.c, ", num_closed_pins_viewed=");
        sb.append(this.d);
        u.B(this.e, ", num_completed_pins_viewed=", ", num_pois=", sb);
        sb.append(this.f);
        sb.append(", num_results_returned=");
        sb.append(this.g);
        u.B(this.h, ", num_saved_pins_viewed=", ", overlays_applied=", sb);
        sb.append(this.i);
        sb.append(", zoom_level=");
        sb.append(this.j);
        sb.append(")");
        return sb.toString();
    }
}
