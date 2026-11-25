package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class bw6 {
    public static final aw6 Companion = new aw6();
    public final long a;
    public final double b;
    public final double c;
    public final String d;
    public final String e;
    public final Long f;
    public final Long g;

    public /* synthetic */ bw6(int i, long j, double d, double d2, String str, String str2, Long l, Long l2) {
        if (31 != (i & 31)) {
            waj.j0(i, 31, zv6.a.getDescriptor());
            throw null;
        }
        this.a = j;
        this.b = d;
        this.c = d2;
        this.d = str;
        this.e = str2;
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = l;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = l2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bw6)) {
            return false;
        }
        bw6 bw6Var = (bw6) obj;
        return this.a == bw6Var.a && Double.compare(this.b, bw6Var.b) == 0 && Double.compare(this.c, bw6Var.c) == 0 && Intrinsics.f(this.d, bw6Var.d) && Intrinsics.f(this.e, bw6Var.e) && Intrinsics.f(this.f, bw6Var.f) && Intrinsics.f(this.g, bw6Var.g);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(jg3.a(this.c, jg3.a(this.b, Long.hashCode(this.a) * 31, 31), 31), 31, this.d), 31, this.e);
        Long l = this.f;
        int iHashCode = (iA + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.g;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "CreatedGroundReportResponse(remoteId=", ", latitude=");
        sbP.append(this.b);
        jg3.o(sbP, ", longitude=", this.c, ", attributeUid=");
        rr4.B(sbP, this.d, ", reportedAt=", this.e, ", mapRemoteId=");
        sbP.append(this.f);
        sbP.append(", trailId=");
        sbP.append(this.g);
        sbP.append(")");
        return sbP.toString();
    }
}
