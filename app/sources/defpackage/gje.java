package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gje {
    public final double a;
    public final double b;
    public final int c;

    public gje(double d, double d2, int i) {
        this.a = d;
        this.b = d2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gje)) {
            return false;
        }
        gje gjeVar = (gje) obj;
        return qt8.b(this.a, gjeVar.a) && qt8.b(this.b, gjeVar.b) && this.c == gjeVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + jg3.a(this.b, Double.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return d6e.q(rr4.w("IsochroneRequestCacheKey(latitude=", qt8.c(this.a), ", longitude=", qt8.c(this.b), ", distanceMeters="), ")", this.c);
    }
}
