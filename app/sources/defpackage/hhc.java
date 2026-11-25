package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hhc implements sy0, xa0 {
    public final ae0 a;
    public final Long b;
    public final Long c;
    public final Long d;
    public final aq0 e;
    public final Long f;

    public hhc(ae0 ae0Var, Long l, Long l2, Long l3, aq0 aq0Var, Long l4) {
        this.a = ae0Var;
        this.b = l;
        this.c = l2;
        this.d = l3;
        this.e = aq0Var;
        this.f = l4;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        ae0 ae0Var = this.a;
        if (ae0Var != null) {
            linkedHashMapW.put("carousel location", new sz0(ae0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("column count", new jz0(this.b.longValue()));
        linkedHashMapW.put("column index", new jz0(this.c.longValue()));
        Long l = this.d;
        if (l != null) {
            linkedHashMapW.put("feature count", new jz0(l.longValue()));
        }
        aq0 aq0Var = this.e;
        if (aq0Var != null) {
            linkedHashMapW.put("product type", new sz0(aq0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("trail id", new jz0(this.f.longValue()));
        gb0Var.b("feature package carousel swiped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("FeaturePackageCarouselSwiped : ", sjk.e(new Pair("carousel_location", this.a), new Pair("column_count", this.b), new Pair("column_index", this.c), new Pair("feature_count", this.d), new Pair("product_type", this.e), new Pair("trail_id", this.f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hhc)) {
            return false;
        }
        hhc hhcVar = (hhc) obj;
        return this.a == hhcVar.a && this.b.equals(hhcVar.b) && this.c.equals(hhcVar.c) && Intrinsics.f(this.d, hhcVar.d) && this.e == hhcVar.e && this.f.equals(hhcVar.f);
    }

    public final int hashCode() {
        ae0 ae0Var = this.a;
        int iE = coi.e(this.c, coi.e(this.b, (ae0Var == null ? 0 : ae0Var.hashCode()) * 31, 31), 31);
        Long l = this.d;
        int iHashCode = (iE + (l == null ? 0 : l.hashCode())) * 31;
        aq0 aq0Var = this.e;
        return this.f.hashCode() + ((iHashCode + (aq0Var != null ? aq0Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FeaturePackageCarouselSwipedEvent(carousel_location=");
        sb.append(this.a);
        sb.append(", column_count=");
        sb.append(this.b);
        sb.append(", column_index=");
        coi.t(sb, this.c, ", feature_count=", this.d, ", product_type=");
        sb.append(this.e);
        sb.append(", trail_id=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
