package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vnp implements sy0, xa0 {
    public final uo0 a;
    public final ae0 b;
    public final String c;

    public vnp(uo0 uo0Var, ae0 ae0Var, String str) {
        str.getClass();
        this.a = uo0Var;
        this.b = ae0Var;
        this.c = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        uo0 uo0Var = this.a;
        if (uo0Var != null) {
            linkedHashMapW.put("card location", new sz0(uo0Var.getAnalyticsValue()));
        }
        ae0 ae0Var = this.b;
        if (ae0Var != null) {
            linkedHashMapW.put("detailed card location", new sz0(ae0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("park id", new sz0(this.c));
        gb0Var.b("parks card clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ParksCardClicked : ", sjk.e(new Pair("card_location", this.a), new Pair("detailed_card_location", this.b), new Pair(mcp.ParkIdAttributeKey, this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vnp)) {
            return false;
        }
        vnp vnpVar = (vnp) obj;
        return this.a == vnpVar.a && this.b == vnpVar.b && Intrinsics.f(this.c, vnpVar.c);
    }

    public final int hashCode() {
        uo0 uo0Var = this.a;
        int iHashCode = (uo0Var == null ? 0 : uo0Var.hashCode()) * 31;
        ae0 ae0Var = this.b;
        return this.c.hashCode() + ((iHashCode + (ae0Var != null ? ae0Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParksCardClickedEvent(card_location=");
        sb.append(this.a);
        sb.append(", detailed_card_location=");
        sb.append(this.b);
        sb.append(", park_id=");
        return u.p(sb, this.c, ")");
    }
}
