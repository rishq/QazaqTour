package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b8p implements sy0, xa0 {
    public final ij0 a;
    public final String b;

    public b8p(ij0 ij0Var, String str) {
        ij0Var.getClass();
        str.getClass();
        this.a = ij0Var;
        this.b = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("location", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("park id", new sz0(this.b));
        gb0Var.b("park details highlights swiped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ParkDetailsHighlightsSwiped : ", sjk.e(new Pair("location", this.a), new Pair(mcp.ParkIdAttributeKey, this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b8p)) {
            return false;
        }
        b8p b8pVar = (b8p) obj;
        return this.a == b8pVar.a && Intrinsics.f(this.b, b8pVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ParkDetailsHighlightsSwipedEvent(location=" + this.a + ", park_id=" + this.b + ")";
    }
}
