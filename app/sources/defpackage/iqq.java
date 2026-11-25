package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class iqq {
    public final long a;
    public final long b;
    public final String c;
    public final double d;
    public final double e;
    public final double f;

    public iqq(long j, long j2, String str, double d, double d2, double d3) {
        str.getClass();
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = d;
        this.e = d2;
        this.f = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iqq)) {
            return false;
        }
        iqq iqqVar = (iqq) obj;
        return this.a == iqqVar.a && this.b == iqqVar.b && Intrinsics.f(this.c, iqqVar.c) && Double.compare(this.d, iqqVar.d) == 0 && Double.compare(this.e, iqqVar.e) == 0 && Double.compare(this.f, iqqVar.f) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f) + jg3.a(this.e, jg3.a(this.d, fbu.a(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("PoiTrailNearby(id=", d6e.j(this.a, "PoiTrailNearbyId(value=", ")"), ", mapId=", d6e.j(this.b, "PoiTrailNearbyMapId(value=", ")"), ", name=");
        sbW.append(this.c);
        sbW.append(", rating=");
        sbW.append(this.d);
        jg3.o(sbW, ", length=", this.e, ", difficulty=");
        return d6e.f(this.f, ")", sbW);
    }
}
