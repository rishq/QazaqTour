package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x100 implements sy0, xa0 {
    public final mw0 a;
    public final long b;

    public x100(mw0 mw0Var, long j) {
        this.a = mw0Var;
        this.b = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        mw0 mw0Var = this.a;
        if (mw0Var != null) {
            linkedHashMapW.put("location", new sz0(mw0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("trail id", new jz0(this.b));
        gb0Var.b("trail details see all clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailDetailsSeeAllClicked : ", sjk.e(new Pair("location", this.a), new Pair("trail_id", Long.valueOf(this.b)), new Pair("trail_page_type", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x100)) {
            return false;
        }
        x100 x100Var = (x100) obj;
        return this.a == x100Var.a && this.b == x100Var.b;
    }

    public final int hashCode() {
        mw0 mw0Var = this.a;
        return u.b((mw0Var == null ? 0 : mw0Var.hashCode()) * 31, 31, this.b);
    }

    public final String toString() {
        return "TrailDetailsSeeAllClickedEvent(location=" + this.a + ", trail_id=" + this.b + ", trail_page_type=null)";
    }
}
