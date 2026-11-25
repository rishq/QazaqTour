package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class l8j {
    public final double a;
    public final double b;
    public final double c;

    public l8j(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }

    public final double a(l8j l8jVar) {
        double d = l8jVar.a;
        double d2 = l8jVar.b;
        double d3 = this.a;
        double d4 = (d3 * 3.141592653589793d) / 180.0d;
        double d5 = (d * 3.141592653589793d) / 180.0d;
        double d6 = ((d2 - this.b) * 3.141592653589793d) / 180.0d;
        double d7 = (((d - d3) * 3.141592653589793d) / 180.0d) / 2.0d;
        double d8 = d6 / 2.0d;
        double dSin = (Math.sin(d8) * Math.sin(d8) * Math.cos(d5) * Math.cos(d4)) + (Math.sin(d7) * Math.sin(d7));
        return Math.atan2(Math.sqrt(dSin), Math.sqrt(1.0d - dSin)) * 2.0d * 6371000.0d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l8j)) {
            return false;
        }
        l8j l8jVar = (l8j) obj;
        return Double.compare(this.a, l8jVar.a) == 0 && Double.compare(this.b, l8jVar.b) == 0 && Double.compare(this.c, l8jVar.c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + jg3.a(this.b, Double.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbT = rr4.t("Location(latitude=", this.a, ", longitude=");
        sbT.append(this.b);
        return coi.l(sbT, ", elevation=", this.c, ")");
    }
}
