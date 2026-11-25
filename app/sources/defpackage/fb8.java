package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fb8 {
    public final long a;
    public final int b;
    public final double c;
    public final int d;

    public fb8(long j, int i, double d, int i2) {
        this.a = j;
        this.b = i;
        this.c = d;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fb8)) {
            return false;
        }
        fb8 fb8Var = (fb8) obj;
        return this.a == fb8Var.a && this.b == fb8Var.b && Double.compare(this.c, fb8Var.c) == 0 && this.d == fb8Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + jg3.a(this.c, d6e.a(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbN = yjx.n(this.a, "EntityTrailVisitationsMonthlyEntry(canonicalTrailId=", ", month=", this.b);
        jg3.o(sbN, ", normalizedValue=", this.c, ", busyLabelIndex=");
        return d6e.q(sbN, ")", this.d);
    }
}
