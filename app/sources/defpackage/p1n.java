package defpackage;

import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p1n extends hsi {
    public final Long b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final Set g;
    public final Set h;
    public final int i;
    public final Integer j;
    public final Long k;
    public final mr0 l;
    public final or0 m;

    /* JADX WARN: Illegal instructions before constructor call */
    public p1n(Long l, String str, String str2, String str3, String str4, Set set, Set set2, int i, Integer num, Long l2, mr0 mr0Var, or0 or0Var) {
        set.getClass();
        or0Var.getClass();
        byte b = 24;
        super(new zqt(l, str, str3, CollectionsKt.b0(set, ", ", "[", "]", new i1m(b), 24), str2, str4, set2 != null ? CollectionsKt.b0(set2, ", ", "[", "]", new i1m(b), 24) : null, num != null ? Long.valueOf(num.intValue()) : null, Long.valueOf(i), l2, mr0Var == null ? mr0.Unknown : mr0Var, or0Var));
        this.b = l;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = set;
        this.h = set2;
        this.i = i;
        this.j = num;
        this.k = l2;
        this.l = mr0Var;
        this.m = or0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p1n)) {
            return false;
        }
        p1n p1nVar = (p1n) obj;
        return Intrinsics.f(this.b, p1nVar.b) && Intrinsics.f(this.c, p1nVar.c) && Intrinsics.f(this.d, p1nVar.d) && Intrinsics.f(this.e, p1nVar.e) && Intrinsics.f(this.f, p1nVar.f) && Intrinsics.f(this.g, p1nVar.g) && Intrinsics.f(this.h, p1nVar.h) && this.i == p1nVar.i && Intrinsics.f(this.j, p1nVar.j) && Intrinsics.f(this.k, p1nVar.k) && this.l == p1nVar.l && this.m == p1nVar.m;
    }

    public final int hashCode() {
        Long l = this.b;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iC = fbu.c(this.g, (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        Set set = this.h;
        int iA = d6e.a(this.i, (iC + (set == null ? 0 : set.hashCode())) * 31, 31);
        Integer num = this.j;
        int iHashCode5 = (iA + (num == null ? 0 : num.hashCode())) * 31;
        Long l2 = this.k;
        int iHashCode6 = (iHashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31;
        mr0 mr0Var = this.l;
        return this.m.hashCode() + ((iHashCode6 + (mr0Var != null ? mr0Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbG = hza.g("ReviewUpdated(trailId=", this.b, ", activityUid=", this.c, ", originalActivityUid=");
        rr4.B(sbG, this.d, ", textReview=", this.e, ", originalTextReview=");
        sbG.append(this.f);
        sbG.append(", conditions=");
        sbG.append(this.g);
        sbG.append(", originalConditions=");
        sbG.append(this.h);
        sbG.append(", reviewStarRating=");
        sbG.append(this.i);
        sbG.append(", originalReviewStarRating=");
        sbG.append(this.j);
        sbG.append(", reviewId=");
        sbG.append(this.k);
        sbG.append(", reviewSource=");
        sbG.append(this.l);
        sbG.append(", variant=");
        sbG.append(this.m);
        sbG.append(")");
        return sbG.toString();
    }
}
