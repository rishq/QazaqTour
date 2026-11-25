package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p9y implements q9y {
    public final long a;
    public final double b;
    public final double c;

    public p9y(long j, double d, double d2) {
        this.a = j;
        this.b = d;
        this.c = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p9y)) {
            return false;
        }
        p9y p9yVar = (p9y) obj;
        return f40.a(this.a, p9yVar.a) && n3l.g(this.b, p9yVar.b) && n3l.g(this.c, p9yVar.c);
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + jg3.a(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        String strB = f40.b(this.a);
        String strK = n3l.k(this.b);
        return u.p(rr4.w("Persisted(rowId=", strB, ", distance=", strK, ", elevationGain="), n3l.k(this.c), ")");
    }
}
