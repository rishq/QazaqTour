package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wd10 {
    public final ilq a;
    public final double b;

    public wd10(ilq ilqVar, double d) {
        this.a = ilqVar;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wd10)) {
            return false;
        }
        wd10 wd10Var = (wd10) obj;
        return this.a.equals(wd10Var.a) && n3l.g(this.b, wd10Var.b);
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PoiDistance(poi=" + this.a + ", distance=" + n3l.k(this.b) + ")";
    }
}
