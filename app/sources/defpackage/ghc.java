package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ghc implements sy0, xa0 {
    public final ae0 a;
    public final Long b;
    public final Long c;
    public final aq0 d;
    public final Long e;

    public ghc(ae0 ae0Var, Long l, Long l2, aq0 aq0Var, Long l3) {
        this.a = ae0Var;
        this.b = l;
        this.c = l2;
        this.d = aq0Var;
        this.e = l3;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        ae0 ae0Var = this.a;
        if (ae0Var != null) {
            linkedHashMapW.put("carousel location", new sz0(ae0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("column count", new jz0(this.b.longValue()));
        Long l = this.c;
        if (l != null) {
            linkedHashMapW.put("feature count", new jz0(l.longValue()));
        }
        aq0 aq0Var = this.d;
        if (aq0Var != null) {
            linkedHashMapW.put("product type", new sz0(aq0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("trail id", new jz0(this.e.longValue()));
        gb0Var.b("feature package carousel displayed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("FeaturePackageCarouselDisplayed : ", sjk.e(new Pair("carousel_location", this.a), new Pair("column_count", this.b), new Pair("feature_count", this.c), new Pair("product_type", this.d), new Pair("trail_id", this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ghc)) {
            return false;
        }
        ghc ghcVar = (ghc) obj;
        return this.a == ghcVar.a && this.b.equals(ghcVar.b) && Intrinsics.f(this.c, ghcVar.c) && this.d == ghcVar.d && this.e.equals(ghcVar.e);
    }

    public final int hashCode() {
        ae0 ae0Var = this.a;
        int iE = coi.e(this.b, (ae0Var == null ? 0 : ae0Var.hashCode()) * 31, 31);
        Long l = this.c;
        int iHashCode = (iE + (l == null ? 0 : l.hashCode())) * 31;
        aq0 aq0Var = this.d;
        return this.e.hashCode() + ((iHashCode + (aq0Var != null ? aq0Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FeaturePackageCarouselDisplayedEvent(carousel_location=");
        sb.append(this.a);
        sb.append(", column_count=");
        sb.append(this.b);
        sb.append(", feature_count=");
        sb.append(this.c);
        sb.append(", product_type=");
        sb.append(this.d);
        sb.append(", trail_id=");
        return h18.m(sb, this.e, ")");
    }
}
