package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qa8 {
    public final long a;
    public final long b;
    public final Long c;
    public final long d;
    public final Long e;
    public final Long f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;
    public final String r;

    public qa8(long j, long j2, Long l, long j3, Long l2, Long l3, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        this.a = j;
        this.b = j2;
        this.c = l;
        this.d = j3;
        this.e = l2;
        this.f = l3;
        this.g = str;
        this.h = str2;
        this.i = str3;
        this.j = str4;
        this.k = str5;
        this.l = str6;
        this.m = str7;
        this.n = str8;
        this.o = str9;
        this.p = str10;
        this.q = str11;
        this.r = str12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qa8)) {
            return false;
        }
        qa8 qa8Var = (qa8) obj;
        return this.a == qa8Var.a && this.b == qa8Var.b && Intrinsics.f(this.c, qa8Var.c) && this.d == qa8Var.d && Intrinsics.f(this.e, qa8Var.e) && Intrinsics.f(this.f, qa8Var.f) && Intrinsics.f(this.g, qa8Var.g) && Intrinsics.f(this.h, qa8Var.h) && Intrinsics.f(this.i, qa8Var.i) && Intrinsics.f(this.j, qa8Var.j) && Intrinsics.f(this.k, qa8Var.k) && Intrinsics.f(this.l, qa8Var.l) && Intrinsics.f(this.m, qa8Var.m) && Intrinsics.f(this.n, qa8Var.n) && Intrinsics.f(this.o, qa8Var.o) && Intrinsics.f(this.p, qa8Var.p) && Intrinsics.f(this.q, qa8Var.q) && Intrinsics.f(this.r, qa8Var.r);
    }

    public final int hashCode() {
        int iB = u.b(Long.hashCode(this.a) * 31, 31, this.b);
        Long l = this.c;
        int iB2 = u.b((iB + (l == null ? 0 : l.hashCode())) * 31, 31, this.d);
        Long l2 = this.e;
        int iHashCode = (iB2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.f;
        int iHashCode2 = (iHashCode + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str = this.g;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.h;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.i;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.j;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.k;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.l;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.m;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.n;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.o;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.p;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.q;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.r;
        return iHashCode13 + (str12 != null ? str12.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "EntityTrail(_rowId=", ", _canonicalTrailId=");
        sbP.append(this.b);
        sbP.append(", expirationId=");
        sbP.append(this.c);
        u.B(this.d, ", coordinateId=", ", profilePhotoId=", sbP);
        coi.t(sbP, this.e, ", mapId=", this.f, ", algoliaObjectId=");
        rr4.B(sbP, this.g, ", algoliaQueryId=", this.h, ", name=");
        rr4.B(sbP, this.i, ", nameWithoutTags=", this.j, ", overview=");
        rr4.B(sbP, this.k, ", description=", this.l, ", descriptionHtml=");
        rr4.B(sbP, this.m, ", rating=", this.n, ", difficulty=");
        rr4.B(sbP, this.o, ", length=", this.p, ", slug=");
        return rr4.r(sbP, this.q, ", routeTypeIdentifier=", this.r, ")");
    }
}
