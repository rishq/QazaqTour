package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sit implements sy0, xa0 {
    public final ed0 a;
    public final kr0 b;
    public final long c;

    public sit(ed0 ed0Var, kr0 kr0Var, long j) {
        ed0Var.getClass();
        this.a = ed0Var;
        this.b = kr0Var;
        this.c = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("activity type", new sz0(this.a.getAnalyticsValue()));
        kr0 kr0Var = this.b;
        if (kr0Var != null) {
            linkedHashMapW.put("screen index", new sz0(kr0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("trail id", new jz0(this.c));
        gb0Var.b("review flow exited save tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ReviewFlowExitedSaveTapped : ", sjk.e(new Pair("activity_type", this.a), new Pair("screen_index", this.b), new Pair("trail_id", Long.valueOf(this.c))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sit)) {
            return false;
        }
        sit sitVar = (sit) obj;
        return this.a == sitVar.a && this.b == sitVar.b && this.c == sitVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        kr0 kr0Var = this.b;
        return Long.hashCode(this.c) + ((iHashCode + (kr0Var == null ? 0 : kr0Var.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReviewFlowExitedSaveTappedEvent(activity_type=");
        sb.append(this.a);
        sb.append(", screen_index=");
        sb.append(this.b);
        sb.append(", trail_id=");
        return d6e.r(sb, ")", this.c);
    }
}
