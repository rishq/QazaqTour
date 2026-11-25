package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rit implements sy0, xa0 {
    public final List a;
    public final ed0 b;
    public final kr0 c;
    public final long d;

    public rit(List list, ed0 ed0Var, kr0 kr0Var, long j) {
        ed0Var.getClass();
        this.a = list;
        this.b = ed0Var;
        this.c = kr0Var;
        this.d = j;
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
                arrayList.add(((kx0) it.next()).getAnalyticsValue());
            }
            rr4.D(arrayList, linkedHashMapW, "abandoned fields");
        }
        linkedHashMapW.put("activity type", new sz0(this.b.getAnalyticsValue()));
        kr0 kr0Var = this.c;
        if (kr0Var != null) {
            linkedHashMapW.put("screen index", new sz0(kr0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("trail id", new jz0(this.d));
        gb0Var.b("review flow exited", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ReviewFlowExited : ", sjk.e(new Pair("abandoned_fields", this.a), new Pair("activity_type", this.b), new Pair("screen_index", this.c), new Pair("trail_id", Long.valueOf(this.d))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rit)) {
            return false;
        }
        rit ritVar = (rit) obj;
        return Intrinsics.f(this.a, ritVar.a) && this.b == ritVar.b && this.c == ritVar.c && this.d == ritVar.d;
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (this.b.hashCode() + ((list == null ? 0 : list.hashCode()) * 31)) * 31;
        kr0 kr0Var = this.c;
        return Long.hashCode(this.d) + ((iHashCode + (kr0Var != null ? kr0Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ReviewFlowExitedEvent(abandoned_fields=" + this.a + ", activity_type=" + this.b + ", screen_index=" + this.c + ", trail_id=" + this.d + ")";
    }
}
