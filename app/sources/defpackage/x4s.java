package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x4s implements sy0, xa0 {
    public final mn0 a;
    public final long b;
    public final List c;

    public x4s(mn0 mn0Var, long j, List list) {
        mn0Var.getClass();
        list.getClass();
        this.a = mn0Var;
        this.b = j;
        this.c = list;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("action taken", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("number of trails shown", new jz0(this.b));
        linkedHashMapW.put("trail id", new ez0(this.c));
        gb0Var.b("recently viewed trail pill clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("RecentlyViewedTrailPillClicked : ", sjk.e(new Pair("action_taken", this.a), new Pair("number_of_trails_shown", Long.valueOf(this.b)), new Pair("trail_id", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x4s)) {
            return false;
        }
        x4s x4sVar = (x4s) obj;
        return this.a == x4sVar.a && this.b == x4sVar.b && Intrinsics.f(this.c, x4sVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + u.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "RecentlyViewedTrailPillClickedEvent(action_taken=" + this.a + ", number_of_trails_shown=" + this.b + ", trail_id=" + this.c + ")";
    }
}
