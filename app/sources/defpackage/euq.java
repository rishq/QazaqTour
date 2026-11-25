package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class euq {
    public final int a;
    public final int b;
    public final double c;

    public euq(double d, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof euq)) {
            return false;
        }
        euq euqVar = (euq) obj;
        return this.a == euqVar.a && this.b == euqVar.b && Double.compare(this.c, euqVar.c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + d6e.a(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return d6e.f(this.c, ")", d6e.s(this.a, this.b, "PointData(row=", ", col=", ", value="));
    }
}
