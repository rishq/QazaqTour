package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class me10 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public me10(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof me10)) {
            return false;
        }
        me10 me10Var = (me10) obj;
        return this.a == me10Var.a && this.b == me10Var.b && this.c == me10Var.c && this.d == me10Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + u.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "SegmentLoggingModel(segmentRowId=", ", segmentCanonicalId=");
        sbP.append(this.b);
        u.B(this.c, ", mapRowId=", ", sequenceNumber=", sbP);
        return d6e.r(sbP, ")", this.d);
    }
}
