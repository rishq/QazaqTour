package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class usi implements sy0, xa0 {
    public final cd0 a;
    public final uk0 b;

    public usi(cd0 cd0Var, uk0 uk0Var) {
        cd0Var.getClass();
        uk0Var.getClass();
        this.a = cd0Var;
        this.b = uk0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("activity status type", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("live share link source", new sz0(this.b.getAnalyticsValue()));
        gb0Var.b("live share link shared", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("LiveShareLinkShared : ", sjk.e(new Pair("activity_status_type", this.a), new Pair("live_share_link_source", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof usi)) {
            return false;
        }
        usi usiVar = (usi) obj;
        return this.a == usiVar.a && this.b == usiVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "LiveShareLinkSharedEvent(activity_status_type=" + this.a + ", live_share_link_source=" + this.b + ")";
    }
}
