package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bmz implements sy0, xa0 {
    public final Boolean a;
    public final ae0 b;
    public final long c;

    public bmz(Boolean bool, ae0 ae0Var, long j) {
        this.a = bool;
        this.b = ae0Var;
        this.c = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("is removed", new gc0(this.a.booleanValue()));
        ae0 ae0Var = this.b;
        if (ae0Var != null) {
            linkedHashMapW.put("location", new sz0(ae0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("trail id", new jz0(this.c));
        gb0Var.b("trail details add to completed clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailDetailsAddToCompletedClicked : ", sjk.e(new Pair("is_removed", this.a), new Pair("location", this.b), new Pair("trail_id", Long.valueOf(this.c))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bmz)) {
            return false;
        }
        bmz bmzVar = (bmz) obj;
        return this.a.equals(bmzVar.a) && this.b == bmzVar.b && this.c == bmzVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        ae0 ae0Var = this.b;
        return Long.hashCode(this.c) + ((iHashCode + (ae0Var == null ? 0 : ae0Var.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrailDetailsAddToCompletedClickedEvent(is_removed=");
        sb.append(this.a);
        sb.append(", location=");
        sb.append(this.b);
        sb.append(", trail_id=");
        return d6e.r(sb, ")", this.c);
    }
}
