package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class er7 {
    public final int a;
    public final int b;
    public final double c;

    public er7(double d, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof er7)) {
            return false;
        }
        er7 er7Var = (er7) obj;
        return this.a == er7Var.a && this.b == er7Var.b && n3l.g(this.c, er7Var.c);
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + d6e.a(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return u.p(d6e.s(this.a, this.b, "SegmentInfo(elevationPointCount=", ", polylinePointCount=", ", length="), n3l.k(this.c), ")");
    }
}
