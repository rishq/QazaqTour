package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qph {
    public final double a;
    public final double b;
    public final double c;

    public qph(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qph)) {
            return false;
        }
        qph qphVar = (qph) obj;
        return Double.compare(this.a, qphVar.a) == 0 && Double.compare(this.b, qphVar.b) == 0 && Double.compare(this.c, qphVar.c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + jg3.a(this.b, Double.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbT = rr4.t("LandmarkLensPoiGeoCoordinate(latitude=", this.a, ", longitude=");
        sbT.append(this.b);
        return coi.l(sbT, ", altitude=", this.c, ")");
    }
}
