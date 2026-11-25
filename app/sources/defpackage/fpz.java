package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fpz implements sy0, xa0 {
    public final ch0 a;
    public final eh0 b;
    public final long c;

    public fpz(ch0 ch0Var, eh0 eh0Var, long j) {
        ch0Var.getClass();
        this.a = ch0Var;
        this.b = eh0Var;
        this.c = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("directions button type", new sz0(this.a.getAnalyticsValue()));
        eh0 eh0Var = this.b;
        if (eh0Var != null) {
            linkedHashMapW.put("directions location", new sz0(eh0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("trail id", new jz0(this.c));
        gb0Var.b("trail details directions button tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailDetailsDirectionsButtonTapped : ", sjk.e(new Pair("directions_button_type", this.a), new Pair("directions_location", this.b), new Pair("trail_id", Long.valueOf(this.c))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fpz)) {
            return false;
        }
        fpz fpzVar = (fpz) obj;
        return this.a == fpzVar.a && this.b == fpzVar.b && this.c == fpzVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        eh0 eh0Var = this.b;
        return Long.hashCode(this.c) + ((iHashCode + (eh0Var == null ? 0 : eh0Var.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrailDetailsDirectionsButtonTappedEvent(directions_button_type=");
        sb.append(this.a);
        sb.append(", directions_location=");
        sb.append(this.b);
        sb.append(", trail_id=");
        return d6e.r(sb, ")", this.c);
    }
}
