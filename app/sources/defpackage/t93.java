package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class t93 {
    public final double a;
    public final boolean b;
    public final double c;
    public final double d;
    public final v2y e = myh.b(new de1(this, (byte) 2));

    public t93(double d, boolean z, double d2, double d3) {
        this.a = d;
        this.b = z;
        this.c = d2;
        this.d = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t93)) {
            return false;
        }
        t93 t93Var = (t93) obj;
        return Double.compare(this.a, t93Var.a) == 0 && this.b == t93Var.b && Double.compare(this.c, t93Var.c) == 0 && Double.compare(this.d, t93Var.d) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.d) + jg3.a(this.c, jg3.b(Double.hashCode(this.a) * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BearingSmootherIntermediate(difference=");
        sb.append(this.a);
        sb.append(", fullCircle=");
        sb.append(this.b);
        jg3.o(sb, ", a=", this.c, ", b=");
        return d6e.f(this.d, ")", sb);
    }
}
