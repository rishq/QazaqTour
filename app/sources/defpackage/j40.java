package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j40 {
    public final Long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;

    public j40(Long l, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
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

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j40)) {
            return false;
        }
        j40 j40Var = (j40) obj;
        return Intrinsics.f(this.a, j40Var.a) && Intrinsics.f(this.b, j40Var.b) && Intrinsics.f(this.c, j40Var.c) && Intrinsics.f(this.d, j40Var.d) && Intrinsics.f(this.e, j40Var.e) && Intrinsics.f(this.f, j40Var.f) && Intrinsics.f(this.g, j40Var.g) && Intrinsics.f(this.h, j40Var.h) && Intrinsics.f(this.i, j40Var.i);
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
        StringBuilder sbG = hza.g("Address(cityId=", this.a, ", cityName=", this.b, ", countryName=");
        rr4.B(sbG, this.c, ", country=", this.d, ", region=");
        rr4.B(sbG, this.e, ", regionName=", this.f, ", postalCode=");
        rr4.B(sbG, this.g, ", addressLine1=", this.h, ", addressLine2=");
        return u.p(sbG, this.i, ")");
    }
}
