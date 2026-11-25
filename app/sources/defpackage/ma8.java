package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ma8 {
    public final long a;
    public final double b;
    public final double c;

    public ma8(long j, double d, double d2) {
        this.a = j;
        this.b = d;
        this.c = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ma8)) {
            return false;
        }
        ma8 ma8Var = (ma8) obj;
        return this.a == ma8Var.a && Double.compare(this.b, ma8Var.b) == 0 && Double.compare(this.c, ma8Var.c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + jg3.a(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "EntityCoordinate(_coordinateId=", ", latitude=");
        sbP.append(this.b);
        return coi.l(sbP, ", longitude=", this.c, ")");
    }
}
