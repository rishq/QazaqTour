package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class io1 {
    public final String a;
    public final String b;
    public final String c;
    public final Integer d;
    public final Long e;
    public final Integer f;
    public final Long g;
    public final Integer h;
    public final Long i;
    public final String j;
    public final String k;
    public final String l;
    public final int m;

    public io1(String str, String str2, String str3, Integer num, Long l, Integer num2, Long l2, Integer num3, Long l3, String str4, String str5, String str6, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = num;
        this.e = l;
        this.f = num2;
        this.g = l2;
        this.h = num3;
        this.i = l3;
        this.j = str4;
        this.k = str5;
        this.l = str6;
        this.m = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof io1)) {
            return false;
        }
        io1 io1Var = (io1) obj;
        return this.a.equals(io1Var.a) && this.b.equals(io1Var.b) && this.c.equals(io1Var.c) && this.d.equals(io1Var.d) && this.e.equals(io1Var.e) && this.f.equals(io1Var.f) && this.g.equals(io1Var.g) && this.h.equals(io1Var.h) && this.i.equals(io1Var.i) && Intrinsics.f(this.j, io1Var.j) && Intrinsics.f(this.k, io1Var.k) && Intrinsics.f(this.l, io1Var.l) && this.m == io1Var.m;
    }

    public final int hashCode() {
        int iE = coi.e(this.i, (this.h.hashCode() + coi.e(this.g, (this.f.hashCode() + coi.e(this.e, (this.d.hashCode() + fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c)) * 31, 31)) * 31, 31)) * 31, 31);
        String str = this.j;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.k;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.l;
        return Integer.hashCode(this.m) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("AppExitInfoData(sessionPartId=", this.a, ", userSessionId=", this.b, ", sessionIdError=");
        h18.u(sbW, this.c, ", importance=", this.d, ", pss=");
        sbW.append(this.e);
        sbW.append(", reason=");
        sbW.append(this.f);
        sbW.append(", rss=");
        sbW.append(this.g);
        sbW.append(", status=");
        sbW.append(this.h);
        sbW.append(", timestamp=");
        h18.s(sbW, this.i, ", trace=", this.j, ", description=");
        rr4.B(sbW, this.k, ", traceStatus=", this.l, ", pid=");
        return d6e.q(sbW, ")", this.m);
    }
}
