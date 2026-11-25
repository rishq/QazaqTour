package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sa8 {
    public final long a;
    public final long b;
    public final String c;
    public final long d;
    public final Long e;
    public final String f;
    public final String g;
    public final String h;
    public final Double i;
    public final Long j;
    public final Long k;
    public final Long l;
    public final Long m;
    public final long n;
    public final String o;

    public sa8(long j, long j2, String str, long j3, Long l, String str2, String str3, String str4, Double d, Long l2, Long l3, Long l4, Long l5, long j4, String str5) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = j3;
        this.e = l;
        this.f = str2;
        this.g = str3;
        this.h = str4;
        this.i = d;
        this.j = l2;
        this.k = l3;
        this.l = l4;
        this.m = l5;
        this.n = j4;
        this.o = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sa8)) {
            return false;
        }
        sa8 sa8Var = (sa8) obj;
        return this.a == sa8Var.a && this.b == sa8Var.b && Intrinsics.f(this.c, sa8Var.c) && this.d == sa8Var.d && Intrinsics.f(this.e, sa8Var.e) && Intrinsics.f(this.f, sa8Var.f) && Intrinsics.f(this.g, sa8Var.g) && Intrinsics.f(this.h, sa8Var.h) && Intrinsics.f(this.i, sa8Var.i) && Intrinsics.f(this.j, sa8Var.j) && Intrinsics.f(this.k, sa8Var.k) && Intrinsics.f(this.l, sa8Var.l) && Intrinsics.f(this.m, sa8Var.m) && this.n == sa8Var.n && Intrinsics.f(this.o, sa8Var.o);
    }

    public final int hashCode() {
        int iB = u.b(Long.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iB2 = u.b((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.d);
        Long l = this.e;
        int iHashCode = (iB2 + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Double d = this.i;
        int iHashCode5 = (iHashCode4 + (d == null ? 0 : d.hashCode())) * 31;
        Long l2 = this.j;
        int iHashCode6 = (iHashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.k;
        int iHashCode7 = (iHashCode6 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.l;
        int iHashCode8 = (iHashCode7 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.m;
        int iB3 = u.b((iHashCode8 + (l5 == null ? 0 : l5.hashCode())) * 31, 31, this.n);
        String str5 = this.o;
        return iB3 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "EntityTrailArea(_rowId=", ", canonicalTrailId=");
        jg3.j(this.b, ", type=", this.c, sbP);
        u.B(this.d, ", coordinateId=", ", addressId=", sbP);
        h18.s(sbP, this.e, ", areaName=", this.f, ", slug=");
        rr4.B(sbP, this.g, ", mapUrl=", this.h, ", popularity=");
        sbP.append(this.i);
        sbP.append(", trailCount=");
        sbP.append(this.j);
        sbP.append(", reviewCount=");
        coi.t(sbP, this.k, ", photoCount=", this.l, ", trackCount=");
        sbP.append(this.m);
        sbP.append(", canonicalId=");
        sbP.append(this.n);
        return u.q(sbP, ", areaDisplayName=", this.o, ")");
    }
}
