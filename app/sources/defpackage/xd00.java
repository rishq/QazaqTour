package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xd00 {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final Long g;
    public final Long h;
    public final String i;
    public final Integer j;
    public final Integer k;
    public final Boolean l;
    public final Boolean m;

    public xd00(long j, long j2, String str, String str2, String str3, String str4, Long l, Long l2, String str5, Integer num, Integer num2, Boolean bool, Boolean bool2) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = l;
        this.h = l2;
        this.i = str5;
        this.j = num;
        this.k = num2;
        this.l = bool;
        this.m = bool2;
    }

    public final String a() {
        return this.c;
    }

    public final String b() {
        return this.f;
    }

    public final long c() {
        return this.a;
    }

    public final Integer d() {
        return this.j;
    }

    public final String e() {
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xd00)) {
            return false;
        }
        xd00 xd00Var = (xd00) obj;
        return this.a == xd00Var.a && this.b == xd00Var.b && Intrinsics.f(this.c, xd00Var.c) && Intrinsics.f(this.d, xd00Var.d) && Intrinsics.f(this.e, xd00Var.e) && Intrinsics.f(this.f, xd00Var.f) && Intrinsics.f(this.g, xd00Var.g) && Intrinsics.f(this.h, xd00Var.h) && Intrinsics.f(this.i, xd00Var.i) && Intrinsics.f(this.j, xd00Var.j) && Intrinsics.f(this.k, xd00Var.k) && Intrinsics.f(this.l, xd00Var.l) && Intrinsics.f(this.m, xd00Var.m);
    }

    public final Long f() {
        return this.g;
    }

    public final long g() {
        return this.b;
    }

    public final String h() {
        return this.e;
    }

    public final int hashCode() {
        int iB = u.b(Long.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l = this.g;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.h;
        int iHashCode6 = (iHashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str5 = this.i;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.j;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.k;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.l;
        int iHashCode10 = (iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.m;
        return iHashCode10 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String i() {
        return this.d;
    }

    public final Integer j() {
        return this.k;
    }

    public final Long k() {
        return this.h;
    }

    public final Boolean l() {
        return this.m;
    }

    public final Boolean m() {
        return this.l;
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "TrailPhotoEntity(id=", ", remoteId=");
        jg3.j(this.b, ", createdAt=", this.c, sbP);
        rr4.B(sbP, ", updatedAt=", this.d, ", title=", this.e);
        sbP.append(", description=");
        sbP.append(this.f);
        sbP.append(", locationLocalId=");
        sbP.append(this.g);
        sbP.append(", userLocalId=");
        sbP.append(this.h);
        sbP.append(", localPath=");
        sbP.append(this.i);
        sbP.append(", likeCount=");
        sbP.append(this.j);
        sbP.append(", uploadAttemptCount=");
        sbP.append(this.k);
        sbP.append(", isMarkedForSync=");
        sbP.append(this.l);
        sbP.append(", isMarkedForDeletion=");
        sbP.append(this.m);
        sbP.append(")");
        return sbP.toString();
    }
}
