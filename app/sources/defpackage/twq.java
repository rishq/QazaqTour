package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class twq implements sy0, xa0 {
    public final gh0 a;

    public twq(gh0 gh0Var) {
        gh0Var.getClass();
        this.a = gh0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("dismiss action", new sz0(this.a.getAnalyticsValue()));
        gb0Var.b("post nav modal dismissed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("PostNavModalDismissed : ", rjk.b(new Pair("dismiss_action", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof twq) && this.a == ((twq) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "PostNavModalDismissedEvent(dismiss_action=" + this.a + ")";
    }
}
