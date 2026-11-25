package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yeh {
    public final double a;
    public final double b;
    public final double c;
    public final double d;
    public final int e;
    public final int f;

    public yeh(double d, double d2, double d3, double d4, int i, int i2) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
        this.e = i;
        this.f = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yeh)) {
            return false;
        }
        yeh yehVar = (yeh) obj;
        return Double.compare(this.a, yehVar.a) == 0 && Double.compare(this.b, yehVar.b) == 0 && Double.compare(this.c, yehVar.c) == 0 && Double.compare(this.d, yehVar.d) == 0 && this.e == yehVar.e && this.f == yehVar.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + d6e.a(this.e, jg3.a(this.d, jg3.a(this.c, jg3.a(this.b, Double.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = rr4.t("OriginalSegment(aLat=", this.a, ", aLon=");
        sbT.append(this.b);
        jg3.o(sbT, ", bLat=", this.c, ", bLon=");
        sbT.append(this.d);
        sbT.append(", aIndex=");
        sbT.append(this.e);
        sbT.append(", bIndex=");
        sbT.append(this.f);
        sbT.append(")");
        return sbT.toString();
    }
}
