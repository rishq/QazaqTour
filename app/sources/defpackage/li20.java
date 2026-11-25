package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class li20 implements sy0, xa0 {
    public final long a;
    public final long b;
    public final qx0 c;

    public li20(long j, long j2, qx0 qx0Var) {
        this.a = j;
        this.b = j2;
        this.c = qx0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("rejected for length count", new jz0(this.a));
        linkedHashMapW.put("selected count", new jz0(this.b));
        qx0 qx0Var = this.c;
        if (qx0Var != null) {
            linkedHashMapW.put("video location", new sz0(qx0Var.getAnalyticsValue()));
        }
        gb0Var.b("video selection completed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("VideoSelectionCompleted : ", sjk.e(new Pair("rejected_for_length_count", Long.valueOf(this.a)), new Pair("selected_count", Long.valueOf(this.b)), new Pair("video_location", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof li20)) {
            return false;
        }
        li20 li20Var = (li20) obj;
        return this.a == li20Var.a && this.b == li20Var.b && this.c == li20Var.c;
    }

    public final int hashCode() {
        int iB = u.b(Long.hashCode(this.a) * 31, 31, this.b);
        qx0 qx0Var = this.c;
        return iB + (qx0Var == null ? 0 : qx0Var.hashCode());
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "VideoSelectionCompletedEvent(rejected_for_length_count=", ", selected_count=");
        sbP.append(this.b);
        sbP.append(", video_location=");
        sbP.append(this.c);
        sbP.append(")");
        return sbP.toString();
    }
}
