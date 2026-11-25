package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p5p implements sy0, xa0 {
    public final long a;
    public final String b;

    public p5p(long j, String str) {
        str.getClass();
        this.a = j;
        this.b = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("num alerts", new jz0(this.a));
        linkedHashMapW.put("park id", new sz0(this.b));
        gb0Var.b("park alerts tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ParkAlertsTapped : ", sjk.e(new Pair("num_alerts", Long.valueOf(this.a)), new Pair(mcp.ParkIdAttributeKey, this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p5p)) {
            return false;
        }
        p5p p5pVar = (p5p) obj;
        return this.a == p5pVar.a && Intrinsics.f(this.b, p5pVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "ParkAlertsTappedEvent(num_alerts=", ", park_id=", this.b);
        sbS.append(")");
        return sbS.toString();
    }
}
