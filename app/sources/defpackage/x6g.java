package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x6g {
    public final double a;
    public final double b;
    public final double c;

    public x6g(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x6g)) {
            return false;
        }
        x6g x6gVar = (x6g) obj;
        return Double.compare(this.a, x6gVar.a) == 0 && Double.compare(this.b, x6gVar.b) == 0 && Double.compare(this.c, x6gVar.c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + jg3.a(this.b, Double.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbT = rr4.t("WindowSample(x=", this.a, ", y=");
        sbT.append(this.b);
        return coi.l(sbT, ", horizontalAccuracyMeters=", this.c, ")");
    }
}
