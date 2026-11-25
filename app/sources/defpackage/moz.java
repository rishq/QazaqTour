package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class moz implements sy0, xa0 {
    public final sv0 a;
    public final boolean b;
    public final long c;
    public final iw0 d;
    public final gw0 e;
    public final long f;

    public moz(sv0 sv0Var, boolean z, long j, iw0 iw0Var, gw0 gw0Var, long j2) {
        this.a = sv0Var;
        this.b = z;
        this.c = j;
        this.d = iw0Var;
        this.e = gw0Var;
        this.f = j2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        sv0 sv0Var = this.a;
        if (sv0Var != null) {
            linkedHashMapW.put("alert displayed", new sz0(sv0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("has alert", new gc0(this.b));
        linkedHashMapW.put("num terrain reviews shown", new jz0(this.c));
        iw0 iw0Var = this.d;
        if (iw0Var != null) {
            linkedHashMapW.put("terrain subtitle shown", new sz0(iw0Var.getAnalyticsValue()));
        }
        gw0 gw0Var = this.e;
        if (gw0Var != null) {
            linkedHashMapW.put("terrain type shown", new sz0(gw0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("trail id", new jz0(this.f));
        gb0Var.b("trail details conditions viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailDetailsConditionsViewed : ", sjk.e(new Pair("alert_displayed", this.a), new Pair("has_alert", Boolean.valueOf(this.b)), new Pair("num_terrain_reviews_shown", Long.valueOf(this.c)), new Pair("terrain_subtitle_shown", this.d), new Pair("terrain_type_shown", this.e), new Pair("trail_id", Long.valueOf(this.f))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof moz)) {
            return false;
        }
        moz mozVar = (moz) obj;
        return this.a == mozVar.a && this.b == mozVar.b && this.c == mozVar.c && this.d == mozVar.d && this.e == mozVar.e && this.f == mozVar.f;
    }

    public final int hashCode() {
        sv0 sv0Var = this.a;
        int iB = u.b(jg3.b((sv0Var == null ? 0 : sv0Var.hashCode()) * 31, 31, this.b), 31, this.c);
        iw0 iw0Var = this.d;
        int iHashCode = (iB + (iw0Var == null ? 0 : iw0Var.hashCode())) * 31;
        gw0 gw0Var = this.e;
        return Long.hashCode(this.f) + ((iHashCode + (gw0Var != null ? gw0Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrailDetailsConditionsViewedEvent(alert_displayed=");
        sb.append(this.a);
        sb.append(", has_alert=");
        sb.append(this.b);
        sb.append(", num_terrain_reviews_shown=");
        sb.append(this.c);
        sb.append(", terrain_subtitle_shown=");
        sb.append(this.d);
        sb.append(", terrain_type_shown=");
        sb.append(this.e);
        sb.append(", trail_id=");
        return d6e.r(sb, ")", this.f);
    }
}
