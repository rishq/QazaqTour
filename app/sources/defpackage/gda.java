package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class gda {
    public static final fda Companion = new fda();
    public final double a;
    public final double b;

    public /* synthetic */ gda(double d, double d2, int i) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, eda.a.getDescriptor());
            throw null;
        }
        this.a = d;
        this.b = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gda)) {
            return false;
        }
        gda gdaVar = (gda) obj;
        return Double.compare(this.a, gdaVar.a) == 0 && Double.compare(this.b, gdaVar.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (Double.hashCode(this.a) * 31);
    }

    public final String toString() {
        return d6e.f(this.b, ")", rr4.t("Center(lat=", this.a, ", lng="));
    }

    public gda(double d, double d2) {
        this.a = d;
        this.b = d2;
    }
}
