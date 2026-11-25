package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class h5n {
    public final rie a;
    public final double b;
    public final boolean c;
    public final boolean d;
    public final double e;

    public h5n(rie rieVar, double d, boolean z, boolean z2, double d2) {
        this.a = rieVar;
        this.b = d;
        this.c = z;
        this.d = z2;
        this.e = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h5n)) {
            return false;
        }
        h5n h5nVar = (h5n) obj;
        return this.a.equals(h5nVar.a) && qt8.b(this.b, h5nVar.b) && this.c == h5nVar.c && this.d == h5nVar.d && Double.compare(this.e, h5nVar.e) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.e) + jg3.b(jg3.b(jg3.a(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, this.d);
    }

    public final String toString() {
        String strC = qt8.c(this.b);
        StringBuilder sb = new StringBuilder("NonNorthOrientedMapBoundsChange(bounds=");
        sb.append(this.a);
        sb.append(", bearingFromNorth=");
        sb.append(strC);
        sb.append(", byUser=");
        cy3.r(", muteExploreViewViewedEvent=", ", zoomLevel=", sb, this.c, this.d);
        return d6e.f(this.e, ")", sb);
    }
}
