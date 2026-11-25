package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pd10 {
    public final ilq a;
    public final double b;

    public pd10(ilq ilqVar, double d) {
        this.a = ilqVar;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pd10)) {
            return false;
        }
        pd10 pd10Var = (pd10) obj;
        return this.a.equals(pd10Var.a) && n3l.g(this.b, pd10Var.b);
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "UpcomingPoi(poi=" + this.a + ", distanceRelative=" + n3l.k(this.b) + ")";
    }
}
