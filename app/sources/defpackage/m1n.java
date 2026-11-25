package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class m1n extends hsi {
    public final Long b;
    public final Long c;
    public final String d;
    public final int e;
    public final String f;
    public final String g;
    public final or0 h;
    public final qr0 i;

    /* JADX WARN: Illegal instructions before constructor call */
    public m1n(Long l, Long l2, String str, int i, String str2, String str3, or0 or0Var, qr0 qr0Var) {
        or0Var.getClass();
        qr0Var.getClass();
        String strSubstring = str2 != null ? str2.substring(0, Math.min(200, str2.length())) : null;
        Integer numValueOf = i <= 0 ? null : Integer.valueOf(i);
        super(new qjt(null, str, strSubstring, str3, numValueOf != null ? Long.valueOf(numValueOf.intValue()) : null, l2, qr0Var, l, or0Var));
        this.b = l;
        this.c = l2;
        this.d = str;
        this.e = i;
        this.f = str2;
        this.g = str3;
        this.h = or0Var;
        this.i = qr0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m1n)) {
            return false;
        }
        m1n m1nVar = (m1n) obj;
        return Intrinsics.f(this.b, m1nVar.b) && Intrinsics.f(this.c, m1nVar.c) && Intrinsics.f(this.d, m1nVar.d) && this.e == m1nVar.e && Intrinsics.f(this.f, m1nVar.f) && Intrinsics.f(this.g, m1nVar.g) && this.h == m1nVar.h && this.i == m1nVar.i;
    }

    public final int hashCode() {
        Long l = this.b;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.c;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.d;
        int iA = d6e.a(this.e, (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.f;
        int iHashCode3 = (iA + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        return this.i.hashCode() + ((this.h.hashCode() + ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbD = phd.d("ReviewFormViewed(trailId=", this.b, ", reviewId=", this.c, ", activityUid=");
        fbu.s(this.e, this.d, ", rating=", ", writtenReview=", sbD);
        rr4.B(sbD, this.f, ", firstConditionUid=", this.g, ", variant=");
        sbD.append(this.h);
        sbD.append(", reviewSource=");
        sbD.append(this.i);
        sbD.append(")");
        return sbD.toString();
    }
}
