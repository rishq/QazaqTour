package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rmm implements sy0, xa0 {
    public final ArrayList a;
    public final Boolean b;
    public final Long c;
    public final String d;

    public rmm(ArrayList arrayList, Boolean bool, Long l, String str) {
        this.a = arrayList;
        this.b = bool;
        this.c = l;
        this.d = str;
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
        rr4.D(arrayList2, linkedHashMapW, "filters cleared");
        linkedHashMapW.put("is recording", new gc0(this.b.booleanValue()));
        Long l = this.c;
        if (l != null) {
            linkedHashMapW.put("map id", new jz0(l.longValue()));
        }
        String str = this.d;
        if (str != null) {
            u.C(str, "trail id", linkedHashMapW);
        }
        gb0Var.b("navigator search results cleared", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorSearchResultsCleared : ", sjk.e(new Pair("filters_cleared", this.a), new Pair("is_recording", this.b), new Pair("map_id", this.c), new Pair("num_results_cleared", null), new Pair("trail_id", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rmm)) {
            return false;
        }
        rmm rmmVar = (rmm) obj;
        return this.a.equals(rmmVar.a) && this.b.equals(rmmVar.b) && Intrinsics.f(this.c, rmmVar.c) && Intrinsics.f(this.d, rmmVar.d);
    }

    public final int hashCode() {
        int iC = cy3.c(this.b, this.a.hashCode() * 31, 31);
        Long l = this.c;
        int iHashCode = (iC + (l == null ? 0 : l.hashCode())) * 961;
        String str = this.d;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "NavigatorSearchResultsClearedEvent(filters_cleared=" + this.a + ", is_recording=" + this.b + ", map_id=" + this.c + ", num_results_cleared=null, trail_id=" + this.d + ")";
    }
}
