package defpackage;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l1n extends hsi {
    public final Long b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final String g;
    public final qr0 h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final Set o;
    public final Set p;
    public final Set q;
    public final xe9 r;

    /* JADX WARN: Illegal instructions before constructor call */
    public l1n(Long l, String str, int i, int i2, int i3, String str2, qr0 qr0Var, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, Set set, Set set2, Set set3, xe9 xe9Var) {
        gr0 analyticsReviewChipValues;
        qr0Var.getClass();
        set.getClass();
        set2.getClass();
        set3.getClass();
        long j = i;
        long j2 = i2;
        long j3 = i3;
        super(new kjt(qri.a0(set3), zi3.B(str), qri.a0(set2), Boolean.valueOf(z2), (xe9Var == null || (analyticsReviewChipValues = xe9Var.toAnalyticsReviewChipValues()) == null) ? gr0.Unknown : analyticsReviewChipValues, Boolean.valueOf(z3), Boolean.FALSE, Boolean.valueOf(z6), Long.valueOf(j), Boolean.valueOf(z4), qr0Var, Long.valueOf(j2), qri.a0(set), Boolean.valueOf(z5), Long.valueOf(j3), Boolean.valueOf(z), l, str2, 16384));
        this.b = l;
        this.c = str;
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = str2;
        this.h = qr0Var;
        this.i = z;
        this.j = z2;
        this.k = z3;
        this.l = z4;
        this.m = z5;
        this.n = z6;
        this.o = set;
        this.p = set2;
        this.q = set3;
        this.r = xe9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l1n)) {
            return false;
        }
        l1n l1nVar = (l1n) obj;
        return Intrinsics.f(this.b, l1nVar.b) && Intrinsics.f(this.c, l1nVar.c) && this.d == l1nVar.d && this.e == l1nVar.e && this.f == l1nVar.f && Intrinsics.f(this.g, l1nVar.g) && this.h == l1nVar.h && this.i == l1nVar.i && this.j == l1nVar.j && this.k == l1nVar.k && this.l == l1nVar.l && this.m == l1nVar.m && this.n == l1nVar.n && Intrinsics.f(this.o, l1nVar.o) && Intrinsics.f(this.p, l1nVar.p) && Intrinsics.f(this.q, l1nVar.q) && this.r == l1nVar.r;
    }

    public final int hashCode() {
        Long l = this.b;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.c;
        int iA = d6e.a(this.f, d6e.a(this.e, d6e.a(this.d, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31);
        String str2 = this.g;
        int iC = fbu.c(this.q, fbu.c(this.p, fbu.c(this.o, jg3.b(jg3.b(jg3.b(jg3.b(jg3.b(jg3.b((this.h.hashCode() + ((iA + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31, 31, this.i), 31, this.j), 31, this.k), 31, this.l), 31, this.m), 31, this.n), 31), 31), 31);
        xe9 xe9Var = this.r;
        return iC + (xe9Var != null ? xe9Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbG = hza.g("ReviewFlowSubmitted(trailId=", this.b, ", activityUid=", this.c, ", numPhotos=");
        h18.o(this.d, this.e, ", reviewStarRating=", ", textReviewLength=", sbG);
        jwo.n(this.f, ", mapName=", this.g, ", reviewSource=", sbG);
        sbG.append(this.h);
        sbG.append(", thanksDisplayed=");
        sbG.append(this.i);
        sbG.append(", conditionsSubmitted=");
        cy3.r(", difficultySubmitted=", ", parkingSubmitted=", sbG, this.j, this.k);
        cy3.r(", starChipsSubmitted=", ", issueReported=", sbG, this.l, this.m);
        sbG.append(this.n);
        sbG.append(", ratingChips=");
        sbG.append(this.o);
        sbG.append(", conditionsChips=");
        sbG.append(this.p);
        sbG.append(", accessChips=");
        sbG.append(this.q);
        sbG.append(", difficulty=");
        sbG.append(this.r);
        sbG.append(")");
        return sbG.toString();
    }
}
