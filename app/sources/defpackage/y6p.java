package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class y6p {
    public static final x6p Companion = new x6p();
    public final double a;
    public final double b;

    public /* synthetic */ y6p(double d, double d2, int i) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, w6p.a.getDescriptor());
            throw null;
        }
        this.a = d;
        this.b = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y6p)) {
            return false;
        }
        y6p y6pVar = (y6p) obj;
        return Double.compare(this.a, y6pVar.a) == 0 && Double.compare(this.b, y6pVar.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (Double.hashCode(this.a) * 31);
    }

    public final String toString() {
        return d6e.f(this.b, ")", rr4.t("ParkCenterResponse(lat=", this.a, ", lng="));
    }
}
