package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pmm implements sy0, xa0 {
    public final ArrayList a;
    public final Boolean b;
    public final Long c;
    public final long d;
    public final String e;

    public pmm(ArrayList arrayList, Boolean bool, Long l, long j, String str) {
        this.a = arrayList;
        this.b = bool;
        this.c = l;
        this.d = j;
        this.e = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        ArrayList arrayList = this.a;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((en0) it.next()).getAnalyticsValue());
        }
        rr4.D(arrayList2, linkedHashMapW, "filters applied");
        linkedHashMapW.put("is recording", new gc0(this.b.booleanValue()));
        Long l = this.c;
        if (l != null) {
            linkedHashMapW.put("map id", new jz0(l.longValue()));
        }
        linkedHashMapW.put("num filters selected", new jz0(this.d));
        String str = this.e;
        if (str != null) {
            u.C(str, "trail id", linkedHashMapW);
        }
        gb0Var.b("navigator search applied", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorSearchApplied : ", sjk.e(new Pair("filters_applied", this.a), new Pair("is_recording", this.b), new Pair("map_id", this.c), new Pair("num_filters_selected", Long.valueOf(this.d)), new Pair("num_results_returned", null), new Pair("trail_id", this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pmm)) {
            return false;
        }
        pmm pmmVar = (pmm) obj;
        return this.a.equals(pmmVar.a) && this.b.equals(pmmVar.b) && Intrinsics.f(this.c, pmmVar.c) && this.d == pmmVar.d && Intrinsics.f(this.e, pmmVar.e);
    }

    public final int hashCode() {
        int iC = cy3.c(this.b, this.a.hashCode() * 31, 31);
        Long l = this.c;
        int iB = u.b((iC + (l == null ? 0 : l.hashCode())) * 31, 961, this.d);
        String str = this.e;
        return iB + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavigatorSearchAppliedEvent(filters_applied=");
        sb.append(this.a);
        sb.append(", is_recording=");
        sb.append(this.b);
        sb.append(", map_id=");
        sb.append(this.c);
        sb.append(", num_filters_selected=");
        sb.append(this.d);
        return u.q(sb, ", num_results_returned=null, trail_id=", this.e, ")");
    }
}
