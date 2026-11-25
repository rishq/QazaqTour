package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fk4 {
    public final long a;
    public final double b;

    public fk4(long j, double d) {
        this.a = j;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fk4)) {
            return false;
        }
        fk4 fk4Var = (fk4) obj;
        return s30.a(this.a, fk4Var.a) && n3l.g(this.b, fk4Var.b);
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return u.k("ParkWithDistance(parkId=", s30.b(this.a), ", distanceFromCenterOfPark=", n3l.k(this.b), ")");
    }
}
