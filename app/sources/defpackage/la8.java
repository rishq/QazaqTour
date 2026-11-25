package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class la8 {
    public final long a;
    public final long b;
    public final Long c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;

    public la8(long j, long j2, Long l, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.a = j;
        this.b = j2;
        this.c = l;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = str5;
        this.i = str6;
        this.j = str7;
        this.k = str8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof la8)) {
            return false;
        }
        la8 la8Var = (la8) obj;
        return this.a == la8Var.a && this.b == la8Var.b && Intrinsics.f(this.c, la8Var.c) && Intrinsics.f(this.d, la8Var.d) && Intrinsics.f(this.e, la8Var.e) && Intrinsics.f(this.f, la8Var.f) && Intrinsics.f(this.g, la8Var.g) && Intrinsics.f(this.h, la8Var.h) && Intrinsics.f(this.i, la8Var.i) && Intrinsics.f(this.j, la8Var.j) && Intrinsics.f(this.k, la8Var.k);
    }

    public final int hashCode() {
        int iB = u.b(Long.hashCode(this.a) * 31, 31, this.b);
        Long l = this.c;
        int iHashCode = (iB + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.h;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.i;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.j;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.k;
        return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "EntityAddress(_addressId=", ", coordinateId=");
        sbP.append(this.b);
        sbP.append(", cityId=");
        sbP.append(this.c);
        rr4.B(sbP, ", cityName=", this.d, ", countryId=", this.e);
        rr4.B(sbP, ", countryName=", this.f, ", regionId=", this.g);
        rr4.B(sbP, ", regionName=", this.h, ", postalCode=", this.i);
        rr4.B(sbP, ", addr1=", this.j, ", addr2=", this.k);
        sbP.append(")");
        return sbP.toString();
    }
}
