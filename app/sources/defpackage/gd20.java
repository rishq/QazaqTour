package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gd20 {
    public static final gd20 c = new gd20(0.0d, 0.0d);
    public final double a;
    public final double b;

    public gd20(double d, double d2) {
        this.a = d;
        this.b = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gd20)) {
            return false;
        }
        gd20 gd20Var = (gd20) obj;
        return Double.compare(this.a, gd20Var.a) == 0 && Double.compare(this.b, gd20Var.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (Double.hashCode(this.a) * 31);
    }

    public final String toString() {
        return d6e.f(this.b, ")", rr4.t("Vector2(x=", this.a, ", y="));
    }
}
