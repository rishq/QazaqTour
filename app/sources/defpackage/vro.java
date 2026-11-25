package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vro {
    public final double a;
    public final double b;
    public final double c;
    public final double d;

    public vro(double d, double d2, double d3, double d4) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vro)) {
            return false;
        }
        vro vroVar = (vro) obj;
        return Double.compare(this.a, vroVar.a) == 0 && Double.compare(this.b, vroVar.b) == 0 && Double.compare(this.c, vroVar.c) == 0 && Double.compare(this.d, vroVar.d) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.d) + jg3.a(this.c, jg3.a(this.b, Double.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = rr4.t("PaddingBounds(northBound=", this.a, ", westBound=");
        sbT.append(this.b);
        jg3.o(sbT, ", southBound=", this.c, ", eastBound=");
        return d6e.f(this.d, ")", sbT);
    }
}
