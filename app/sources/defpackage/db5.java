package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class db5 {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final double f;
    public final cb5 g;

    public db5(long j, long j2, String str, String str2, String str3, double d, cb5 cb5Var) {
        str.getClass();
        str3.getClass();
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = d;
        this.g = cb5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof db5)) {
            return false;
        }
        db5 db5Var = (db5) obj;
        return this.a == db5Var.a && this.b == db5Var.b && Intrinsics.f(this.c, db5Var.c) && Intrinsics.f(this.d, db5Var.d) && Intrinsics.f(this.e, db5Var.e) && Double.compare(this.f, db5Var.f) == 0 && this.g.equals(db5Var.g);
    }

    public final int hashCode() {
        int iA = fbu.a(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return this.g.hashCode() + jg3.a(this.f, fbu.a((iA + (str == null ? 0 : str.hashCode())) * 31, 31, this.e), 31);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "CommunityRatingEntity(localId=", ", canonicalTrailId=");
        jg3.j(this.b, ", createdAt=", this.c, sbP);
        rr4.B(sbP, ", updatedAt=", this.d, ", displayDifficulty=", this.e);
        jg3.o(sbP, ", averageDifficultyPercentage=", this.f, ", difficultyBreakdown=");
        sbP.append(this.g);
        sbP.append(")");
        return sbP.toString();
    }
}
