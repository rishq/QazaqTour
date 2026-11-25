package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class me30 implements sy0, xa0 {
    public final long a;
    public final long b;
    public final kt0 c;

    public me30(long j, long j2, kt0 kt0Var) {
        kt0Var.getClass();
        this.a = j;
        this.b = j2;
        this.c = kt0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("assets available", new jz0(this.a));
        linkedHashMapW.put("assets viewed", new jz0(this.b));
        linkedHashMapW.put("exit type", new sz0(this.c.getAnalyticsValue()));
        gb0Var.b("year in review viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("YearInReviewViewed : ", sjk.e(new Pair("assets_available", Long.valueOf(this.a)), new Pair("assets_viewed", Long.valueOf(this.b)), new Pair("exit_type", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof me30)) {
            return false;
        }
        me30 me30Var = (me30) obj;
        return this.a == me30Var.a && this.b == me30Var.b && this.c == me30Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + u.b(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "YearInReviewViewedEvent(assets_available=", ", assets_viewed=");
        sbP.append(this.b);
        sbP.append(", exit_type=");
        sbP.append(this.c);
        sbP.append(")");
        return sbP.toString();
    }
}
