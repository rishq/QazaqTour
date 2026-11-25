package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class ykl {
    public static final xkl Companion = new xkl();
    public final double a;
    public final double b;

    public /* synthetic */ ykl(double d, double d2, int i) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, wkl.a.getDescriptor());
            throw null;
        }
        this.a = d;
        this.b = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ykl)) {
            return false;
        }
        ykl yklVar = (ykl) obj;
        return Double.compare(this.a, yklVar.a) == 0 && Double.compare(this.b, yklVar.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (Double.hashCode(this.a) * 31);
    }

    public final String toString() {
        return d6e.f(this.b, ")", rr4.t("NationalParkVisitApiRequest(latitude=", this.a, ", longitude="));
    }

    public ykl(double d, double d2) {
        this.a = d;
        this.b = d2;
    }
}
