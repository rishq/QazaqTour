package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class u3u {
    public final long a;
    public final double b;
    public final double c;

    public u3u(long j, double d, double d2) {
        this.a = j;
        this.b = d;
        this.c = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u3u)) {
            return false;
        }
        u3u u3uVar = (u3u) obj;
        return f40.a(this.a, u3uVar.a) && n3l.g(this.b, u3uVar.b) && n3l.g(this.c, u3uVar.c);
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + jg3.a(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        String strB = f40.b(this.a);
        String strK = n3l.k(this.b);
        return u.p(rr4.w("CalculatedRouteResult(mapLocalId=", strB, ", distance=", strK, ", elevationGain="), n3l.k(this.c), ")");
    }
}
