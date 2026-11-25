package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c0n {
    public final long a;
    public final double b;
    public final int c;
    public final int d;
    public final double e;
    public final double f;
    public final double g;
    public final double h;
    public final double i;

    public c0n(long j, double d, int i, int i2, double d2, double d3, double d4, double d5, double d6) {
        this.a = j;
        this.b = d;
        this.c = i;
        this.d = i2;
        this.e = d2;
        this.f = d3;
        this.g = d4;
        this.h = d5;
        this.i = d6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0n)) {
            return false;
        }
        c0n c0nVar = (c0n) obj;
        return this.a == c0nVar.a && Double.compare(this.b, c0nVar.b) == 0 && this.c == c0nVar.c && this.d == c0nVar.d && Double.compare(this.e, c0nVar.e) == 0 && Double.compare(this.f, c0nVar.f) == 0 && Double.compare(this.g, c0nVar.g) == 0 && Double.compare(this.h, c0nVar.h) == 0 && Double.compare(this.i, c0nVar.i) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.i) + jg3.a(this.h, jg3.a(this.g, jg3.a(this.f, jg3.a(this.e, d6e.a(this.d, d6e.a(this.c, jg3.a(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "BandwidthConstants(minBytesForSample=", ", newSampleWeight=");
        sbP.append(this.b);
        sbP.append(", rampUpSampleCount=");
        sbP.append(this.c);
        sbP.append(", minSamplesBeforeChange=");
        sbP.append(this.d);
        sbP.append(", minimumBandwidthToSample=");
        sbP.append(this.e);
        jg3.o(sbP, ", descendToLowKbps=", this.f, ", ascendToModerateKbps=");
        sbP.append(this.g);
        jg3.o(sbP, ", descendToModerateKbps=", this.h, ", ascendToNormalKbps=");
        return d6e.f(this.i, ")", sbP);
    }
}
