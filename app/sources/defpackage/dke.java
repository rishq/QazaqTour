package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dke {
    public final vie a;
    public final double b;
    public final rie c;

    public dke(vie vieVar, double d, rie rieVar) {
        this.a = vieVar;
        this.b = d;
        this.c = rieVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dke)) {
            return false;
        }
        dke dkeVar = (dke) obj;
        return this.a.equals(dkeVar.a) && n3l.g(this.b, dkeVar.b) && this.c.equals(dkeVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + jg3.a(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "GeoSearchArea(center=" + this.a + ", radius=" + n3l.k(this.b) + ", bounds=" + this.c + ")";
    }
}
