package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pgs {
    public final double a;
    public final double b;
    public final double c;
    public final long d;
    public final Integer e;

    public pgs(double d, double d2, double d3, long j, Integer num) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = j;
        this.e = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pgs)) {
            return false;
        }
        pgs pgsVar = (pgs) obj;
        return Double.compare(this.a, pgsVar.a) == 0 && Double.compare(this.b, pgsVar.b) == 0 && Double.compare(this.c, pgsVar.c) == 0 && this.d == pgsVar.d && Intrinsics.f(this.e, pgsVar.e);
    }

    public final int hashCode() {
        int iB = u.b(jg3.a(this.c, jg3.a(this.b, Double.hashCode(this.a) * 31, 31), 31), 31, this.d);
        Integer num = this.e;
        return iB + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sbT = rr4.t("RecordingGpxPoint(latitude=", this.a, ", longitude=");
        sbT.append(this.b);
        jg3.o(sbT, ", altitude=", this.c, ", locationTimestampMs=");
        sbT.append(this.d);
        sbT.append(", segmentIndex=");
        sbT.append(this.e);
        sbT.append(")");
        return sbT.toString();
    }
}
