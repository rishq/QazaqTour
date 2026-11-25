package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bon implements sy0, xa0, bzw {
    public final Boolean a;
    public final go0 b;
    public final long c;
    public final Long d;
    public final String e;

    public bon(Boolean bool, go0 go0Var, long j, Long l, String str) {
        str.getClass();
        this.a = bool;
        this.b = go0Var;
        this.c = j;
        this.d = l;
        this.e = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("correct id", new gc0(this.a.booleanValue()));
        go0 go0Var = this.b;
        if (go0Var != null) {
            linkedHashMapW.put("issue reported", new sz0(go0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("observation id", new jz0(this.c));
        linkedHashMapW.put("probability", new jz0(this.d.longValue()));
        linkedHashMapW.put("specimen common name", new sz0(this.e));
        gb0Var.b("observation id feedback clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ObservationIDFeedbackClicked : ", sjk.e(new Pair("correct_id", this.a), new Pair("issue_reported", this.b), new Pair("observation_id", Long.valueOf(this.c)), new Pair("probability", this.d), new Pair("specimen_common_name", this.e)));
    }

    @Override // defpackage.bzw
    public final void d(c6j c6jVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("correct_id", new gc0(this.a.booleanValue()));
        go0 go0Var = this.b;
        if (go0Var != null) {
            linkedHashMap.put("issue_reported", new sz0(go0Var.getAnalyticsValue()));
        }
        linkedHashMap.put("observation_id", new jz0(this.c));
        linkedHashMap.put("probability", new jz0(this.d.longValue()));
        linkedHashMap.put("specimen_common_name", new sz0(this.e));
        c6jVar.x("Observation_Id_Feedback_Clicked", linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bon)) {
            return false;
        }
        bon bonVar = (bon) obj;
        return this.a.equals(bonVar.a) && this.b == bonVar.b && this.c == bonVar.c && this.d.equals(bonVar.d) && Intrinsics.f(this.e, bonVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        go0 go0Var = this.b;
        return this.e.hashCode() + coi.e(this.d, u.b((iHashCode + (go0Var == null ? 0 : go0Var.hashCode())) * 31, 31, this.c), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ObservationIDFeedbackClickedEvent(correct_id=");
        sb.append(this.a);
        sb.append(", issue_reported=");
        sb.append(this.b);
        sb.append(", observation_id=");
        sb.append(this.c);
        sb.append(", probability=");
        sb.append(this.d);
        return u.q(sb, ", specimen_common_name=", this.e, ")");
    }
}
