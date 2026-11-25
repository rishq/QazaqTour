package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bvm {
    public final double a;
    public final double b;
    public final double c;
    public final int d;
    public final int e;

    public bvm(double d, double d2, double d3, int i, int i2) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bvm)) {
            return false;
        }
        bvm bvmVar = (bvm) obj;
        return Double.compare(this.a, bvmVar.a) == 0 && Double.compare(this.b, bvmVar.b) == 0 && Double.compare(this.c, bvmVar.c) == 0 && this.d == bvmVar.d && this.e == bvmVar.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + d6e.a(this.d, jg3.a(this.c, jg3.a(this.b, Double.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = rr4.t("NearestResult(lat=", this.a, ", lon=");
        sbT.append(this.b);
        jg3.o(sbT, ", scaledDistSq=", this.c, ", minPointIndex=");
        return rr4.g(this.d, this.e, ", maxPointIndex=", ")", sbT);
    }
}
