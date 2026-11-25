package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f9m {
    public final vie a;
    public final vie b;
    public final double c;
    public final double d;

    public f9m(vie vieVar, vie vieVar2, double d, double d2) {
        this.a = vieVar;
        this.b = vieVar2;
        this.c = d;
        this.d = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f9m)) {
            return false;
        }
        f9m f9mVar = (f9m) obj;
        return this.a.equals(f9mVar.a) && this.b.equals(f9mVar.b) && n3l.g(this.c, f9mVar.c) && n3l.g(this.d, f9mVar.d);
    }

    public final int hashCode() {
        return Double.hashCode(this.d) + jg3.a(this.c, jwo.a(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        String strK = n3l.k(this.c);
        String strK2 = n3l.k(this.d);
        StringBuilder sb = new StringBuilder("IndexedSegment(start=");
        sb.append(this.a);
        sb.append(", end=");
        sb.append(this.b);
        sb.append(", distanceFromStart=");
        return rr4.r(sb, strK, ", length=", strK2, ")");
    }
}
