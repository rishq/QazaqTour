package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ksq {
    public final double a;
    public final qbv b;
    public final double c;
    public final double d;
    public final j8j e;

    public ksq(double d, qbv qbvVar, double d2, double d3, j8j j8jVar) {
        this.a = d;
        this.b = qbvVar;
        this.c = d2;
        this.d = d3;
        this.e = j8jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ksq)) {
            return false;
        }
        ksq ksqVar = (ksq) obj;
        return Double.compare(this.a, ksqVar.a) == 0 && this.b.equals(ksqVar.b) && Double.compare(this.c, ksqVar.c) == 0 && Double.compare(this.d, ksqVar.d) == 0 && this.e.equals(ksqVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + jg3.a(this.d, jg3.a(this.c, (this.b.hashCode() + (Double.hashCode(this.a) * 31)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PointState(trailProgress=");
        sb.append(this.a);
        sb.append(", currentSegments=");
        sb.append(this.b);
        jg3.o(sb, ", segmentProgress=", this.c, ", metersFromTrail=");
        sb.append(this.d);
        sb.append(", location=");
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }
}
