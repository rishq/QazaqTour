package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oj00 {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public oj00(long j, String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oj00)) {
            return false;
        }
        oj00 oj00Var = (oj00) obj;
        return this.a == oj00Var.a && Intrinsics.f(this.b, oj00Var.b) && Intrinsics.f(this.c, oj00Var.c) && Intrinsics.f(this.d, oj00Var.d) && Intrinsics.f(this.e, oj00Var.e) && Intrinsics.f(this.f, oj00Var.f);
    }

    public final int hashCode() {
        int iA = fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "TrailSearchDataRow(canonicalTrailId=", ", name=", this.b);
        rr4.B(sbS, ", areaName=", this.c, ", cityName=", this.d);
        rr4.B(sbS, ", regionName=", this.e, ", countryName=", this.f);
        sbS.append(")");
        return sbS.toString();
    }
}
