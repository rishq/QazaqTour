package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j8y implements sy0, xa0 {
    public final uu0 a;

    public j8y(uu0 uu0Var) {
        uu0Var.getClass();
        this.a = uu0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("toast type", new sz0(this.a.getAnalyticsValue()));
        gb0Var.b("tagalong toast viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TagalongToastViewed : ", rjk.b(new Pair("toast_type", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j8y) && this.a == ((j8y) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "TagalongToastViewedEvent(toast_type=" + this.a + ")";
    }
}
