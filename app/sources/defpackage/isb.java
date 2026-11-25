package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class isb extends jsb {
    public final long a;
    public final String b;
    public final String c;
    public final csb d;
    public final csb e;
    public final dsb f;
    public final gsb g;
    public final bsb h;
    public final double i;
    public final int j;
    public final int k;
    public final esb l;
    public final long m;
    public final double n;
    public final double o;
    public final long p;
    public final bqj q;
    public final String r;
    public final String s;
    public final boolean t;
    public final hsb u;
    public final yrb v;
    public final double w;

    public isb(long j, String str, String str2, csb csbVar, csb csbVar2, dsb dsbVar, gsb gsbVar, bsb bsbVar, double d, int i, int i2, esb esbVar, long j2, double d2, double d3, long j3, bqj bqjVar, String str3, String str4, boolean z, hsb hsbVar, yrb yrbVar, double d4) {
        gsbVar.getClass();
        bsbVar.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = csbVar;
        this.e = csbVar2;
        this.f = dsbVar;
        this.g = gsbVar;
        this.h = bsbVar;
        this.i = d;
        this.j = i;
        this.k = i2;
        this.l = esbVar;
        this.m = j2;
        this.n = d2;
        this.o = d3;
        this.p = j3;
        this.q = bqjVar;
        this.r = str3;
        this.s = str4;
        this.t = z;
        this.u = hsbVar;
        this.v = yrbVar;
        this.w = d4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof isb)) {
            return false;
        }
        isb isbVar = (isb) obj;
        return this.a == isbVar.a && this.b.equals(isbVar.b) && this.c.equals(isbVar.c) && this.d.equals(isbVar.d) && Intrinsics.f(this.e, isbVar.e) && this.f.equals(isbVar.f) && this.g == isbVar.g && this.h == isbVar.h && Double.compare(this.i, isbVar.i) == 0 && this.j == isbVar.j && this.k == isbVar.k && this.l.equals(isbVar.l) && this.m == isbVar.m && n3l.g(this.n, isbVar.n) && n3l.g(this.o, isbVar.o) && wu9.d(this.p, isbVar.p) && this.q.equals(isbVar.q) && this.r.equals(isbVar.r) && Intrinsics.f(this.s, isbVar.s) && this.t == isbVar.t && Intrinsics.f(this.u, isbVar.u) && Intrinsics.f(this.v, isbVar.v) && v5g.J(this.w, isbVar.w);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c)) * 31;
        csb csbVar = this.e;
        int iA = jg3.a(this.o, jg3.a(this.n, u.b((this.l.hashCode() + d6e.a(this.k, d6e.a(this.j, jg3.a(this.i, (this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((iHashCode + (csbVar == null ? 0 : csbVar.hashCode())) * 31)) * 31)) * 31)) * 31, 31), 31), 31)) * 31, 31, this.m), 31), 31);
        vu9 vu9Var = wu9.c;
        int iA2 = fbu.a((this.q.hashCode() + u.b(iA, 31, this.p)) * 31, 31, this.r);
        String str = this.s;
        int iB = jg3.b((iA2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.t);
        hsb hsbVar = this.u;
        int iHashCode2 = (iB + (hsbVar == null ? 0 : hsbVar.hashCode())) * 31;
        yrb yrbVar = this.v;
        return v5g.S(this.w) + ((iHashCode2 + (yrbVar != null ? yrbVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String strJ = d6e.j(this.a, "RemoteId(value=", ")");
        String strB = d6e.B("ObjectId(value=", this.b, ")");
        String strB2 = d6e.B("Title(value=", this.c, ")");
        String strH = u.h("Rating(value=", this.i, ")");
        String strH2 = d6e.h(this.j, "ImageCount(value=", ")");
        String strH3 = d6e.h(this.k, "ReviewCount(value=", ")");
        String strJ2 = d6e.j(this.m, "RemoteMapId(value=", ")");
        String strB3 = d6e.B("Length(meters=", n3l.k(this.n), ")");
        String strB4 = d6e.B("ElevationGain(meters=", n3l.k(this.o), ")");
        String strR = wu9.r(this.p);
        String strB5 = d6e.B("ProfilePhotoUrl(photoUrl=", this.r, ")");
        String strB0 = v5g.b0(this.w);
        StringBuilder sbW = rr4.w("ExploreSearchTrail(remoteId=", strJ, ", objectId=", strB, ", title=");
        sbW.append(strB2);
        sbW.append(", geoLocation=");
        sbW.append(this.d);
        sbW.append(", clusterGeoLocation=");
        sbW.append(this.e);
        sbW.append(", location=");
        sbW.append(this.f);
        sbW.append(", routeType=");
        sbW.append(this.g);
        sbW.append(", difficulty=");
        sbW.append(this.h);
        sbW.append(", rating=");
        rr4.B(sbW, strH, ", imageCount=", strH2, ", reviewCount=");
        sbW.append(strH3);
        sbW.append(", parkArea=");
        sbW.append(this.l);
        sbW.append(", verifiedMapId=");
        rr4.B(sbW, strJ2, ", length=", strB3, ", elevationGain=");
        rr4.B(sbW, strB4, ", estimatedDuration=", strR, ", estimatedDurationByActivityType=");
        sbW.append(this.q);
        sbW.append(", profilePhotoUrl=");
        sbW.append(strB5);
        sbW.append(", encodedPolyline=");
        hza.j(this.s, ", isClosed=", ", ugcContent=", sbW, this.t);
        sbW.append(this.u);
        sbW.append(", badge=");
        sbW.append(this.v);
        sbW.append(", popularity=");
        return u.p(sbW, strB0, ")");
    }
}
