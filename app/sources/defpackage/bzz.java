package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bzz implements sy0, xa0 {
    public final long a;
    public final double b;

    public bzz(long j, double d) {
        this.a = j;
        this.b = d;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("trail id", new jz0(this.a));
        linkedHashMapW.put("trail rating", new wc0(this.b));
        gb0Var.b("trail details rating tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailDetailsRatingTapped : ", sjk.e(new Pair("trail_id", Long.valueOf(this.a)), new Pair("trail_rating", Double.valueOf(this.b))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bzz)) {
            return false;
        }
        bzz bzzVar = (bzz) obj;
        return this.a == bzzVar.a && Double.compare(this.b, bzzVar.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return d6e.f(this.b, ")", fbu.p(this.a, "TrailDetailsRatingTappedEvent(trail_id=", ", trail_rating="));
    }
}
