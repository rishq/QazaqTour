package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zun {
    public final long a;
    public final String b;
    public final Double c;
    public final int d;
    public final double e;

    public zun(long j, String str, Double d, int i, double d2) {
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
        if (!(obj instanceof zun)) {
            return false;
        }
        zun zunVar = (zun) obj;
        return v30.b(this.a, zunVar.a) && Intrinsics.f(this.b, zunVar.b) && Intrinsics.f(this.c, zunVar.c) && this.d == zunVar.d && n3l.g(this.e, zunVar.e);
    }

    public final int hashCode() {
        int iA = fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
        Double d = this.c;
        return Double.hashCode(this.e) + d6e.a(this.d, (iA + (d == null ? 0 : d.hashCode())) * 31, 31);
    }

    public final String toString() {
        String strD = v30.d(this.a);
        String strK = n3l.k(this.e);
        StringBuilder sbW = rr4.w("ObservationTrail(trailId=", strD, ", name=", this.b, ", rating=");
        sbW.append(this.c);
        sbW.append(", difficulty=");
        sbW.append(this.d);
        sbW.append(", distance=");
        return u.p(sbW, strK, ")");
    }
}
