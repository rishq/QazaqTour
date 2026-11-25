package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r9w implements sy0, xa0 {
    public final so0 a;
    public final at0 b;

    public r9w(so0 so0Var, at0 at0Var) {
        this.a = so0Var;
        this.b = at0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        so0 so0Var = this.a;
        if (so0Var != null) {
            linkedHashMapW.put("page type", new sz0(so0Var.getAnalyticsValue()));
        }
        at0 at0Var = this.b;
        if (at0Var != null) {
            linkedHashMapW.put("show more location", new sz0(at0Var.getAnalyticsValue()));
        }
        gb0Var.b("show more clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ShowMoreClicked : ", sjk.e(new Pair("inspirational_list_type", null), new Pair("page_type", this.a), new Pair("show_more_location", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r9w)) {
            return false;
        }
        r9w r9wVar = (r9w) obj;
        return this.a == r9wVar.a && this.b == r9wVar.b;
    }

    public final int hashCode() {
        so0 so0Var = this.a;
        int iHashCode = (so0Var == null ? 0 : so0Var.hashCode()) * 31;
        at0 at0Var = this.b;
        return iHashCode + (at0Var != null ? at0Var.hashCode() : 0);
    }

    public final String toString() {
        return "ShowMoreClickedEvent(inspirational_list_type=null, page_type=" + this.a + ", show_more_location=" + this.b + ")";
    }
}
