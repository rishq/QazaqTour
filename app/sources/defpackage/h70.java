package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h70 {
    public final Long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;

    public h70(Long l, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.a = l;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h70)) {
            return false;
        }
        h70 h70Var = (h70) obj;
        return Intrinsics.f(this.a, h70Var.a) && Intrinsics.f(this.b, h70Var.b) && Intrinsics.f(this.c, h70Var.c) && Intrinsics.f(this.d, h70Var.d) && Intrinsics.f(this.e, h70Var.e) && Intrinsics.f(this.f, h70Var.f) && Intrinsics.f(this.g, h70Var.g) && Intrinsics.f(this.h, h70Var.h) && Intrinsics.f(this.i, h70Var.i);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.g;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.h;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.i;
        return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbG = hza.g("Address(cityId=", this.a, ", cityName=", this.b, ", countryId=");
        rr4.B(sbG, this.c, ", countryName=", this.d, ", regionId=");
        rr4.B(sbG, this.e, ", regionName=", this.f, ", postalCode=");
        rr4.B(sbG, this.g, ", addressLine1=", this.h, ", addressLine2=");
        return u.p(sbG, this.i, ")");
    }
}
