package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class era {
    public final long a;
    public final long b;
    public final long c;
    public final String d;
    public final double e;
    public final double f;
    public final double g;

    public era(long j, long j2, long j3, String str, double d, double d2, double d3) {
        str.getClass();
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = str;
        this.e = d;
        this.f = d2;
        this.g = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof era)) {
            return false;
        }
        era eraVar = (era) obj;
        return this.a == eraVar.a && this.b == eraVar.b && this.c == eraVar.c && Intrinsics.f(this.d, eraVar.d) && Double.compare(this.e, eraVar.e) == 0 && Double.compare(this.f, eraVar.f) == 0 && Double.compare(this.g, eraVar.g) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.g) + jg3.a(this.f, jg3.a(this.e, fbu.a(u.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31), 31);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "EntityPoiTrailNearby(_rowId=", ", canonicalTrailId=");
        sbP.append(this.b);
        u.B(this.c, ", mapId=", ", name=", sbP);
        sbP.append(this.d);
        sbP.append(", rating=");
        sbP.append(this.e);
        jg3.o(sbP, ", length=", this.f, ", difficulty=");
        return d6e.f(this.g, ")", sbP);
    }
}
