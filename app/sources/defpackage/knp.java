package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class knp implements sy0, xa0 {
    public final gh0 a;
    public final String b;

    public knp(gh0 gh0Var, String str) {
        gh0Var.getClass();
        str.getClass();
        this.a = gh0Var;
        this.b = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("dismiss action", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("park id", new sz0(this.b));
        gb0Var.b("park welcome modal dismissed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ParkWelcomeModalDismissed : ", sjk.e(new Pair("dismiss_action", this.a), new Pair(mcp.ParkIdAttributeKey, this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof knp)) {
            return false;
        }
        knp knpVar = (knp) obj;
        return this.a == knpVar.a && Intrinsics.f(this.b, knpVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ParkWelcomeModalDismissedEvent(dismiss_action=" + this.a + ", park_id=" + this.b + ")";
    }
}
