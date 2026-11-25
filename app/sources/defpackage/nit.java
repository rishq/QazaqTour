package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nit implements sy0, xa0 {
    public final boolean a;
    public final kr0 b;
    public final long c;
    public final Long d;

    public nit(boolean z, kr0 kr0Var, long j, Long l) {
        kr0Var.getClass();
        this.a = z;
        this.b = kr0Var;
        this.c = j;
        this.d = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("is last step", new gc0(this.a));
        linkedHashMapW.put("review flow screen name", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("review flow step number", new jz0(this.c));
        Long l = this.d;
        if (l != null) {
            linkedHashMapW.put("trail id", new jz0(l.longValue()));
        }
        gb0Var.b("review flow continue clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ReviewFlowContinueClicked : ", sjk.e(new Pair("is_last_step", Boolean.valueOf(this.a)), new Pair("review_flow_screen_name", this.b), new Pair("review_flow_step_number", Long.valueOf(this.c)), new Pair("trail_id", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nit)) {
            return false;
        }
        nit nitVar = (nit) obj;
        return this.a == nitVar.a && this.b == nitVar.b && this.c == nitVar.c && Intrinsics.f(this.d, nitVar.d);
    }

    public final int hashCode() {
        int iB = u.b((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31, 31, this.c);
        Long l = this.d;
        return iB + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "ReviewFlowContinueClickedEvent(is_last_step=" + this.a + ", review_flow_screen_name=" + this.b + ", review_flow_step_number=" + this.c + ", trail_id=" + this.d + ")";
    }
}
