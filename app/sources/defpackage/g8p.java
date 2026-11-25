package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g8p implements sy0, xa0 {
    public final String a;
    public final ip0 b;

    public g8p(String str, ip0 ip0Var) {
        str.getClass();
        ip0Var.getClass();
        this.a = str;
        this.b = ip0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("park id", new sz0(this.a));
        linkedHashMapW.put("section", new sz0(this.b.getAnalyticsValue()));
        gb0Var.b("park details plan your visit info tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ParkDetailsPlanYourVisitInfoTapped : ", sjk.e(new Pair(mcp.ParkIdAttributeKey, this.a), new Pair("section", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g8p)) {
            return false;
        }
        g8p g8pVar = (g8p) obj;
        return Intrinsics.f(this.a, g8pVar.a) && this.b == g8pVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ParkDetailsPlanYourVisitInfoTappedEvent(park_id=" + this.a + ", section=" + this.b + ")";
    }
}
