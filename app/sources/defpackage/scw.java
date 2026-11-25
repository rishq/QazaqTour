package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class scw {
    public final double a;
    public final long b;
    public final long c;
    public final long d;

    public scw(double d, long j, long j2, long j3) {
        this.a = d;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }

    public final double a() {
        return this.a;
    }

    public final long b() {
        return this.b;
    }

    public final long c() {
        return this.c;
    }

    public final long d() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof scw)) {
            return false;
        }
        scw scwVar = (scw) obj;
        return Double.compare(this.a, scwVar.a) == 0 && this.b == scwVar.b && this.c == scwVar.c && this.d == scwVar.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + u.b(u.b(Double.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbT = rr4.t("SimpleSegment(distanceTotal=", this.a, ", elevationGain=");
        sbT.append(this.b);
        u.B(this.c, ", timeEnd=", ", timeStart=", sbT);
        return d6e.r(sbT, ")", this.d);
    }
}
