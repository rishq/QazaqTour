package defpackage;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class aqa {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final double e;
    public final double f;
    public final double g;
    public final Double h;
    public final Double i;
    public final Double j;
    public final Double k;
    public final Double l;
    public final Double m;
    public final Double n;
    public final Double o;
    public final String p;
    public final String q;
    public final Integer r;
    public final Map s;
    public final String t;
    public final String u;
    public final int v;
    public final pe8 w;

    public aqa(long j, long j2, long j3, long j4, double d, double d2, double d3, Double d4, Double d5, Double d6, Double d7, Double d8, Double d9, Double d10, Double d11, String str, String str2, Integer num, Map map, String str3, String str4, int i, pe8 pe8Var) {
        d6e.y(str, str3, str4);
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = d;
        this.f = d2;
        this.g = d3;
        this.h = d4;
        this.i = d5;
        this.j = d6;
        this.k = d7;
        this.l = d8;
        this.m = d9;
        this.n = d10;
        this.o = d11;
        this.p = str;
        this.q = str2;
        this.r = num;
        this.s = map;
        this.t = str3;
        this.u = str4;
        this.v = i;
        this.w = pe8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aqa)) {
            return false;
        }
        aqa aqaVar = (aqa) obj;
        return this.a == aqaVar.a && this.b == aqaVar.b && this.c == aqaVar.c && this.d == aqaVar.d && Double.compare(this.e, aqaVar.e) == 0 && Double.compare(this.f, aqaVar.f) == 0 && Double.compare(this.g, aqaVar.g) == 0 && Intrinsics.f(this.h, aqaVar.h) && Intrinsics.f(this.i, aqaVar.i) && Intrinsics.f(this.j, aqaVar.j) && Intrinsics.f(this.k, aqaVar.k) && Intrinsics.f(this.l, aqaVar.l) && Intrinsics.f(this.m, aqaVar.m) && Intrinsics.f(this.n, aqaVar.n) && Intrinsics.f(this.o, aqaVar.o) && Intrinsics.f(this.p, aqaVar.p) && Intrinsics.f(this.q, aqaVar.q) && Intrinsics.f(this.r, aqaVar.r) && Intrinsics.f(this.s, aqaVar.s) && Intrinsics.f(this.t, aqaVar.t) && Intrinsics.f(this.u, aqaVar.u) && this.v == aqaVar.v && this.w.equals(aqaVar.w);
    }

    public final int hashCode() {
        int iA = jg3.a(this.g, jg3.a(this.f, jg3.a(this.e, u.b(u.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31), 31), 31);
        Double d = this.h;
        int iHashCode = (iA + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.i;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.j;
        int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.k;
        int iHashCode4 = (iHashCode3 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Double d5 = this.l;
        int iHashCode5 = (iHashCode4 + (d5 == null ? 0 : d5.hashCode())) * 31;
        Double d6 = this.m;
        int iHashCode6 = (iHashCode5 + (d6 == null ? 0 : d6.hashCode())) * 31;
        Double d7 = this.n;
        int iHashCode7 = (iHashCode6 + (d7 == null ? 0 : d7.hashCode())) * 31;
        Double d8 = this.o;
        int iA2 = fbu.a((iHashCode7 + (d8 == null ? 0 : d8.hashCode())) * 31, 31, this.p);
        String str = this.q;
        int iHashCode8 = (iA2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.r;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        Map map = this.s;
        return this.w.hashCode() + d6e.a(this.v, fbu.a(fbu.a((iHashCode9 + (map != null ? map.hashCode() : 0)) * 31, 31, this.t), 31, this.u), 31);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "EntityLogLocation(_rowId=", ", sessionId=");
        sbP.append(this.b);
        u.B(this.c, ", timestamp=", ", locationTimestamp=", sbP);
        sbP.append(this.d);
        jg3.o(sbP, ", latitude=", this.e, ", longitude=");
        sbP.append(this.f);
        jg3.o(sbP, ", altitude=", this.g, ", horizontalAccuracy=");
        phd.n(sbP, this.h, ", verticalAccuracy=", this.i, ", speed=");
        phd.n(sbP, this.j, ", speedAccuracy=", this.k, ", course=");
        phd.n(sbP, this.l, ", courseAccuracy=", this.m, ", heading=");
        phd.n(sbP, this.n, ", headingAccuracy=", this.o, ", classification=");
        rr4.B(sbP, this.p, ", classificationId=", this.q, ", segmentIndex=");
        sbP.append(this.r);
        sbP.append(", metadata=");
        sbP.append(this.s);
        sbP.append(", subsystem=");
        rr4.B(sbP, this.t, ", category=", this.u, ", logLevel=");
        sbP.append(this.v);
        sbP.append(", sourceInfo=");
        sbP.append(this.w);
        sbP.append(")");
        return sbP.toString();
    }
}
