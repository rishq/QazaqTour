package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class va8 {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final boolean i;
    public final boolean j;

    public va8(long j, long j2, String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = z;
        this.j = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof va8)) {
            return false;
        }
        va8 va8Var = (va8) obj;
        return this.a == va8Var.a && this.b == va8Var.b && Intrinsics.f(this.c, va8Var.c) && Intrinsics.f(this.d, va8Var.d) && Intrinsics.f(this.e, va8Var.e) && Intrinsics.f(this.f, va8Var.f) && Intrinsics.f(this.g, va8Var.g) && Intrinsics.f(this.h, va8Var.h) && this.i == va8Var.i && this.j == va8Var.j;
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
        String str5 = this.g;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.h;
        return Boolean.hashCode(this.j) + jg3.b((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31, 31, this.i);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "EntityTrailExtendedInfo(_extendedInfoId=", ", canonicalTrailId=");
        jg3.j(this.b, ", description=", this.c, sbP);
        rr4.B(sbP, ", gettingThere=", this.d, ", parkingFacilities=", this.e);
        rr4.B(sbP, ", contactInfo=", this.f, ", tips=", this.g);
        sbP.append(", accessibility=");
        sbP.append(this.h);
        sbP.append(", lowCellService=");
        sbP.append(this.i);
        return coi.m(sbP, ", hasVisitations=", this.j, ")");
    }
}
