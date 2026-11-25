package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yb5 implements sy0, xa0 {
    public final boolean a;
    public final kl0 b;
    public final long c;
    public final ArrayList d;
    public final String e;

    public yb5(boolean z, kl0 kl0Var, long j, ArrayList arrayList, String str) {
        kl0Var.getClass();
        this.a = z;
        this.b = kl0Var;
        this.c = j;
        this.d = arrayList;
        this.e = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("is addition", new gc0(this.a));
        linkedHashMapW.put("map location", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("num categories selected", new jz0(this.c));
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((cy0) it.next()).getAnalyticsValue());
        }
        rr4.D(arrayList2, linkedHashMapW, "selected categories");
        String str = this.e;
        if (str != null) {
            u.C(str, "trail id", linkedHashMapW);
        }
        gb0Var.b("community waypoints filters applied", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunityWaypointsFiltersApplied : ", sjk.e(new Pair("is_addition", Boolean.valueOf(this.a)), new Pair("map_location", this.b), new Pair("num_categories_selected", Long.valueOf(this.c)), new Pair("selected_categories", this.d), new Pair("trail_id", this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yb5)) {
            return false;
        }
        yb5 yb5Var = (yb5) obj;
        return this.a == yb5Var.a && this.b == yb5Var.b && this.c == yb5Var.c && this.d.equals(yb5Var.d) && Intrinsics.f(this.e, yb5Var.e);
    }

    public final int hashCode() {
        int iC = jwo.c(this.d, u.b((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31, 31, this.c), 31);
        String str = this.e;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommunityWaypointsFiltersAppliedEvent(is_addition=");
        sb.append(this.a);
        sb.append(", map_location=");
        sb.append(this.b);
        sb.append(", num_categories_selected=");
        sb.append(this.c);
        sb.append(", selected_categories=");
        sb.append(this.d);
        return u.q(sb, ", trail_id=", this.e, ")");
    }
}
