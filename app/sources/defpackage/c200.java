package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c200 implements sy0, xa0 {
    public final qw0 a;
    public final ow0 b;
    public final qw0 c;
    public final long d;

    public c200(qw0 qw0Var, ow0 ow0Var, qw0 qw0Var2, long j) {
        qw0Var.getClass();
        ow0Var.getClass();
        qw0Var2.getClass();
        this.a = qw0Var;
        this.b = ow0Var;
        this.c = qw0Var2;
        this.d = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("previous sort method", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("sort location", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("sort method selected", new sz0(this.c.getAnalyticsValue()));
        linkedHashMapW.put("trail id", new jz0(this.d));
        gb0Var.b("trail details sort changed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailDetailsSortChanged : ", sjk.e(new Pair("previous_sort_method", this.a), new Pair("sort_location", this.b), new Pair("sort_method_selected", this.c), new Pair("trail_id", Long.valueOf(this.d))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c200)) {
            return false;
        }
        c200 c200Var = (c200) obj;
        return this.a == c200Var.a && this.b == c200Var.b && this.c == c200Var.c && this.d == c200Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TrailDetailsSortChangedEvent(previous_sort_method=" + this.a + ", sort_location=" + this.b + ", sort_method_selected=" + this.c + ", trail_id=" + this.d + ")";
    }
}
