package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tri implements sy0, xa0 {
    public final qk0 a;
    public final long b;
    public final ql0 c;

    public tri(qk0 qk0Var, long j, ql0 ql0Var) {
        qk0Var.getClass();
        ql0Var.getClass();
        this.a = qk0Var;
        this.b = j;
        this.c = ql0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("live share engagement type", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("live share engagement volume", new jz0(this.b));
        linkedHashMapW.put("message type", new sz0(this.c.getAnalyticsValue()));
        gb0Var.b("live share engagement received", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("LiveShareEngagementReceived : ", sjk.e(new Pair("live_share_engagement_type", this.a), new Pair("live_share_engagement_volume", Long.valueOf(this.b)), new Pair("message_type", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tri)) {
            return false;
        }
        tri triVar = (tri) obj;
        return this.a == triVar.a && this.b == triVar.b && this.c == triVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + u.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "LiveShareEngagementReceivedEvent(live_share_engagement_type=" + this.a + ", live_share_engagement_volume=" + this.b + ", message_type=" + this.c + ")";
    }
}
