package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ul00 {
    public final double a;
    public final double b;

    public ul00(double d, double d2) {
        this.a = d;
        this.b = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ul00)) {
            return false;
        }
        ul00 ul00Var = (ul00) obj;
        return Double.compare(this.a, ul00Var.a) == 0 && Double.compare(this.b, ul00Var.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (Double.hashCode(this.a) * 31);
    }

    public final String toString() {
        return d6e.f(this.b, ")", rr4.t("Range(min=", this.a, ", max="));
    }
}
