package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s0k {
    public final long a;
    public final long b;
    public final String c;
    public final int d;
    public final int e;
    public final double f;
    public final double g;
    public final double h;
    public final double i;
    public final String j;
    public final int k;
    public final Long l;
    public final String m;

    public s0k(long j, long j2, String str, int i, int i2, double d, double d2, double d3, double d4, String str2, int i3, Long l, String str3) {
        str.getClass();
        str2.getClass();
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = i;
        this.e = i2;
        this.f = d;
        this.g = d2;
        this.h = d3;
        this.i = d4;
        this.j = str2;
        this.k = i3;
        this.l = l;
        this.m = str3;
    }

    public static s0k a(s0k s0kVar, long j, long j2, String str, int i, Long l, int i2) {
        long j3 = (i2 & 1) != 0 ? s0kVar.a : j;
        long j4 = (i2 & 2) != 0 ? s0kVar.b : j2;
        String str2 = s0kVar.c;
        int i3 = (i2 & 8) != 0 ? s0kVar.d : 0;
        int i4 = s0kVar.e;
        double d = s0kVar.f;
        double d2 = s0kVar.g;
        double d3 = s0kVar.h;
        double d4 = s0kVar.i;
        String str3 = (i2 & 512) != 0 ? s0kVar.j : str;
        int i5 = (i2 & 1024) != 0 ? s0kVar.k : i;
        Long l2 = (i2 & 2048) != 0 ? s0kVar.l : l;
        String str4 = s0kVar.m;
        s0kVar.getClass();
        str2.getClass();
        str3.getClass();
        return new s0k(j3, j4, str2, i3, i4, d, d2, d3, d4, str3, i5, l2, str4);
    }

    public final String b() {
        return this.j;
    }

    public final int c() {
        return this.k;
    }

    public final double d() {
        return this.h;
    }

    public final double e() {
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0k)) {
            return false;
        }
        s0k s0kVar = (s0k) obj;
        return this.a == s0kVar.a && this.b == s0kVar.b && Intrinsics.f(this.c, s0kVar.c) && this.d == s0kVar.d && this.e == s0kVar.e && Double.compare(this.f, s0kVar.f) == 0 && Double.compare(this.g, s0kVar.g) == 0 && Double.compare(this.h, s0kVar.h) == 0 && Double.compare(this.i, s0kVar.i) == 0 && Intrinsics.f(this.j, s0kVar.j) && this.k == s0kVar.k && Intrinsics.f(this.l, s0kVar.l) && Intrinsics.f(this.m, s0kVar.m);
    }

    public final int f() {
        return this.d;
    }

    public final String g() {
        return this.c;
    }

    public final long h() {
        return this.a;
    }

    public final int hashCode() {
        int iA = d6e.a(this.k, fbu.a(jg3.a(this.i, jg3.a(this.h, jg3.a(this.g, jg3.a(this.f, d6e.a(this.e, d6e.a(this.d, fbu.a(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31), 31), 31), 31), 31), 31), 31, this.j), 31);
        Long l = this.l;
        int iHashCode = (iA + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.m;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final long i() {
        return this.b;
    }

    public final Long j() {
        return this.l;
    }

    public final String k() {
        return this.m;
    }

    public final int l() {
        return this.e;
    }

    public final double m() {
        return this.f;
    }

    public final double n() {
        return this.g;
    }

    public final s0k o() {
        return a(this, 0L, 0L, rr4.f(), this.k + 1, null, 6647);
    }

    public final boolean p() {
        return this.j.length() == 0;
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "MapLayerDownload(localId=", ", mapLocalId=");
        jg3.j(this.b, ", layerUid=", this.c, sbP);
        fbu.r(this.d, this.e, ", downloadStatus=", ", storeType=", sbP);
        jg3.o(sbP, ", topLeftLatitude=", this.f, ", topLeftLongitude=");
        sbP.append(this.g);
        jg3.o(sbP, ", bottomRightLatitude=", this.h, ", bottomRightLongitude=");
        sbP.append(this.i);
        sbP.append(", analyticsDownloadId=");
        sbP.append(this.j);
        sbP.append(", attempts=");
        sbP.append(this.k);
        sbP.append(", mapRemoteId=");
        sbP.append(this.l);
        return u.q(sbP, ", mapboxStyleId=", this.m, ")");
    }
}
