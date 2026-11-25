package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mqa {
    public final long a;
    public final String b;
    public final Double c;
    public final int d;
    public final double e;

    public mqa(long j, String str, Double d, int i, double d2) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = d;
        this.d = i;
        this.e = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mqa)) {
            return false;
        }
        mqa mqaVar = (mqa) obj;
        return this.a == mqaVar.a && Intrinsics.f(this.b, mqaVar.b) && Intrinsics.f(this.c, mqaVar.c) && this.d == mqaVar.d && Double.compare(this.e, mqaVar.e) == 0;
    }

    public final int hashCode() {
        int iA = fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
        Double d = this.c;
        return Double.hashCode(this.e) + d6e.a(this.d, (iA + (d == null ? 0 : d.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "Trail(trailId=", ", name=", this.b);
        sbS.append(", rating=");
        sbS.append(this.c);
        sbS.append(", difficulty=");
        sbS.append(this.d);
        return coi.l(sbS, ", distanceMeters=", this.e, ")");
    }
}
