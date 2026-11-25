package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kf3 implements sy0, xa0 {
    public final Double a;
    public final Long b;

    public kf3(Double d, Long l) {
        this.a = d;
        this.b = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("distance along trail", new wc0(this.a.doubleValue()));
        linkedHashMapW.put("trail id", new jz0(this.b.longValue()));
        gb0Var.b("blue dot mark complete sheet viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("BlueDotMarkCompleteSheetViewed : ", sjk.e(new Pair("distance_along_trail", this.a), new Pair("trail_id", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kf3)) {
            return false;
        }
        kf3 kf3Var = (kf3) obj;
        return this.a.equals(kf3Var.a) && this.b.equals(kf3Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BlueDotMarkCompleteSheetViewedEvent(distance_along_trail=" + this.a + ", trail_id=" + this.b + ")";
    }
}
