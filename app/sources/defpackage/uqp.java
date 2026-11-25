package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uqp {
    public final long a;
    public final long b;

    public uqp(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uqp)) {
            return false;
        }
        uqp uqpVar = (uqp) obj;
        return z1o.d(this.a, uqpVar.a) && z1o.d(this.b, uqpVar.b) && fp9.b(8.0f, 8.0f);
    }

    public final int hashCode() {
        return Float.hashCode(8.0f) + u.b(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        String strK = z1o.k(this.a);
        String strK2 = z1o.k(this.b);
        return u.p(rr4.w("PathDrawLineSegment(start=", strK, ", end=", strK2, ", strokeWidth="), fp9.c(8.0f), ")");
    }
}
