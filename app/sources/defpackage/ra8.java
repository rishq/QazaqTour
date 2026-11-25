package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ra8 {
    public final long a;
    public final int b;
    public final String c;
    public final Long d;
    public final Long e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final Boolean k;
    public final Boolean l;
    public final String m;
    public final String n;
    public final Boolean o;
    public final String p;
    public final Long q;
    public final Long r;

    public ra8(long j, int i, String str, Long l, Long l2, String str2, String str3, String str4, String str5, String str6, Boolean bool, Boolean bool2, String str7, String str8, Boolean bool3, String str9, Long l3, Long l4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        this.a = j;
        this.b = i;
        this.c = str;
        this.d = l;
        this.e = l2;
        this.f = str2;
        this.g = str3;
        this.h = str4;
        this.i = str5;
        this.j = str6;
        this.k = bool;
        this.l = bool2;
        this.m = str7;
        this.n = str8;
        this.o = bool3;
        this.p = str9;
        this.q = l3;
        this.r = l4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ra8)) {
            return false;
        }
        ra8 ra8Var = (ra8) obj;
        return this.a == ra8Var.a && this.b == ra8Var.b && Intrinsics.f(this.c, ra8Var.c) && Intrinsics.f(this.d, ra8Var.d) && Intrinsics.f(this.e, ra8Var.e) && Intrinsics.f(this.f, ra8Var.f) && Intrinsics.f(this.g, ra8Var.g) && Intrinsics.f(this.h, ra8Var.h) && Intrinsics.f(this.i, ra8Var.i) && Intrinsics.f(this.j, ra8Var.j) && Intrinsics.f(this.k, ra8Var.k) && Intrinsics.f(this.l, ra8Var.l) && Intrinsics.f(this.m, ra8Var.m) && Intrinsics.f(this.n, ra8Var.n) && Intrinsics.f(this.o, ra8Var.o) && Intrinsics.f(this.p, ra8Var.p) && Intrinsics.f(this.q, ra8Var.q) && Intrinsics.f(this.r, ra8Var.r);
    }

    public final int hashCode() {
        int iA = fbu.a(d6e.a(this.b, Long.hashCode(this.a) * 31, 31), 31, this.c);
        Long l = this.d;
        int iHashCode = (iA + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.e;
        int iA2 = fbu.a(fbu.a(fbu.a(fbu.a(fbu.a((iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31, 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j);
        Boolean bool = this.k;
        int iHashCode2 = (iA2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.l;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.m;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.n;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool3 = this.o;
        int iHashCode6 = (iHashCode5 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str3 = this.p;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l3 = this.q;
        int iHashCode8 = (iHashCode7 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.r;
        return iHashCode8 + (l4 != null ? l4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = yjx.n(this.a, "EntityTrailAlert(canonicalTrailId=", ", alertId=", this.b);
        sbN.append(", type=");
        sbN.append(this.c);
        sbN.append(", objectId=");
        sbN.append(this.d);
        sbN.append(", creatorId=");
        sbN.append(this.e);
        sbN.append(", status=");
        sbN.append(this.f);
        rr4.B(sbN, ", title=", this.g, ", shortName=", this.h);
        rr4.B(sbN, ", content=", this.i, ", alertType=", this.j);
        sbN.append(", applyToNewTrails=");
        sbN.append(this.k);
        sbN.append(", applyToAreaPage=");
        sbN.append(this.l);
        rr4.B(sbN, ", startDate=", this.m, ", endDate=", this.n);
        sbN.append(", recursAnnually=");
        sbN.append(this.o);
        sbN.append(", updatedAt=");
        sbN.append(this.p);
        sbN.append(", lastUpdatedBy=");
        sbN.append(this.q);
        sbN.append(", source=");
        sbN.append(this.r);
        sbN.append(")");
        return sbN.toString();
    }
}
