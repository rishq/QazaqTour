package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sie {
    public final rie a;
    public final double b;

    public sie(rie rieVar, double d) {
        this.a = rieVar;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sie)) {
            return false;
        }
        sie sieVar = (sie) obj;
        return this.a.equals(sieVar.a) && qt8.b(this.b, sieVar.b);
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "GeoBoundsAndBearing(geoBounds=" + this.a + ", bearing=" + qt8.c(this.b) + ")";
    }
}
