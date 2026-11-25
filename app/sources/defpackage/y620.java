package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y620 {
    public final double a;
    public final qbv b;
    public final double c;
    public final vg9 d;
    public final double e;
    public final oig f;

    public y620(double d, qbv qbvVar, double d2, vg9 vg9Var, double d3, oig oigVar) {
        this.a = d;
        this.b = qbvVar;
        this.c = d2;
        this.d = vg9Var;
        this.e = d3;
        this.f = oigVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y620)) {
            return false;
        }
        y620 y620Var = (y620) obj;
        return Double.compare(this.a, y620Var.a) == 0 && this.b.equals(y620Var.b) && Double.compare(this.c, y620Var.c) == 0 && this.d == y620Var.d && Double.compare(this.e, y620Var.e) == 0 && this.f.equals(y620Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + jg3.a(this.e, (this.d.hashCode() + jg3.a(this.c, (this.b.hashCode() + (Double.hashCode(this.a) * 31)) * 31, 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UserState(trailProgress=");
        sb.append(this.a);
        sb.append(", currentSegment=");
        sb.append(this.b);
        jg3.o(sb, ", segmentProgress=", this.c, ", direction=");
        sb.append(this.d);
        sb.append(", metersFromTrail=");
        sb.append(this.e);
        sb.append(", userLocation=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
