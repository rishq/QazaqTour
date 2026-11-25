package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o3t implements sy0, xa0 {
    public final List a;
    public final yf0 b;
    public final Boolean c;
    public final Boolean d;
    public final Long e;
    public final Boolean f;
    public final Long g;

    public o3t(ArrayList arrayList, yf0 yf0Var, Boolean bool, Boolean bool2, Long l, Boolean bool3, Long l2) {
        this.a = arrayList;
        this.b = yf0Var;
        this.c = bool;
        this.d = bool2;
        this.e = l;
        this.f = bool3;
        this.g = l2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        List list = this.a;
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((gr0) it.next()).getAnalyticsValue());
            }
            rr4.D(arrayList, linkedHashMapW, "chips displayed");
        }
        yf0 yf0Var = this.b;
        if (yf0Var != null) {
            linkedHashMapW.put("entry point", new sz0(yf0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("is online", new gc0(this.c.booleanValue()));
        linkedHashMapW.put("is recording", new gc0(this.d.booleanValue()));
        Long l = this.e;
        if (l != null) {
            linkedHashMapW.put("map id", new jz0(l.longValue()));
        }
        linkedHashMapW.put("route loaded", new gc0(this.f.booleanValue()));
        Long l2 = this.g;
        if (l2 != null) {
            linkedHashMapW.put("trail id", new jz0(l2.longValue()));
        }
        gb0Var.b("report conditions clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ReportConditionsClicked : ", sjk.e(new Pair("chips_displayed", this.a), new Pair("entry_point", this.b), new Pair("is_online", this.c), new Pair("is_recording", this.d), new Pair("map_id", this.e), new Pair("route_loaded", this.f), new Pair("trail_id", this.g)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o3t)) {
            return false;
        }
        o3t o3tVar = (o3t) obj;
        return Intrinsics.f(this.a, o3tVar.a) && this.b == o3tVar.b && this.c.equals(o3tVar.c) && this.d.equals(o3tVar.d) && Intrinsics.f(this.e, o3tVar.e) && this.f.equals(o3tVar.f) && Intrinsics.f(this.g, o3tVar.g);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        yf0 yf0Var = this.b;
        int iC = cy3.c(this.d, cy3.c(this.c, (iHashCode + (yf0Var == null ? 0 : yf0Var.hashCode())) * 31, 31), 31);
        Long l = this.e;
        int iC2 = cy3.c(this.f, (iC + (l == null ? 0 : l.hashCode())) * 31, 31);
        Long l2 = this.g;
        return iC2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReportConditionsClickedEvent(chips_displayed=");
        sb.append(this.a);
        sb.append(", entry_point=");
        sb.append(this.b);
        sb.append(", is_online=");
        coi.s(sb, this.c, ", is_recording=", this.d, ", map_id=");
        sb.append(this.e);
        sb.append(", route_loaded=");
        sb.append(this.f);
        sb.append(", trail_id=");
        return h18.m(sb, this.g, ")");
    }
}
