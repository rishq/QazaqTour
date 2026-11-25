package defpackage;

import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class zqv {
    public static final yqv Companion = new yqv();
    public static final xvh[] v = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, myh.a(f2i.PUBLICATION, new kqv(9)), null, null, null, null};
    public final long a;
    public final long b;
    public final double c;
    public final double d;
    public final double e;
    public final Double f;
    public final Double g;
    public final Double h;
    public final Double i;
    public final Double j;
    public final Double k;
    public final Double l;
    public final Double m;
    public final String n;
    public final String o;
    public final Integer p;
    public final Map q;
    public final String r;
    public final String s;
    public final int t;
    public final grv u;

    public /* synthetic */ zqv(int i, long j, long j2, double d, double d2, double d3, Double d4, Double d5, Double d6, Double d7, Double d8, Double d9, Double d10, Double d11, String str, String str2, Integer num, Map map, String str3, String str4, int i2, grv grvVar) {
        if (1974303 != (i & 1974303)) {
            waj.j0(i, 1974303, xqv.a.getDescriptor());
            throw null;
        }
        this.a = j;
        this.b = j2;
        this.c = d;
        this.d = d2;
        this.e = d3;
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = d4;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = d5;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = d6;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = d7;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = d8;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = d9;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = d10;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = d11;
        }
        this.n = str;
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = str2;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = num;
        }
        if ((i & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) == 0) {
            this.q = null;
        } else {
            this.q = map;
        }
        this.r = str3;
        this.s = str4;
        this.t = i2;
        this.u = grvVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zqv)) {
            return false;
        }
        zqv zqvVar = (zqv) obj;
        return this.a == zqvVar.a && this.b == zqvVar.b && Double.compare(this.c, zqvVar.c) == 0 && Double.compare(this.d, zqvVar.d) == 0 && Double.compare(this.e, zqvVar.e) == 0 && Intrinsics.f(this.f, zqvVar.f) && Intrinsics.f(this.g, zqvVar.g) && Intrinsics.f(this.h, zqvVar.h) && Intrinsics.f(this.i, zqvVar.i) && Intrinsics.f(this.j, zqvVar.j) && Intrinsics.f(this.k, zqvVar.k) && Intrinsics.f(this.l, zqvVar.l) && Intrinsics.f(this.m, zqvVar.m) && Intrinsics.f(this.n, zqvVar.n) && Intrinsics.f(this.o, zqvVar.o) && Intrinsics.f(this.p, zqvVar.p) && Intrinsics.f(this.q, zqvVar.q) && Intrinsics.f(this.r, zqvVar.r) && Intrinsics.f(this.s, zqvVar.s) && this.t == zqvVar.t && Intrinsics.f(this.u, zqvVar.u);
    }

    public final int hashCode() {
        int iA = jg3.a(this.e, jg3.a(this.d, jg3.a(this.c, u.b(Long.hashCode(this.a) * 31, 31, this.b), 31), 31), 31);
        Double d = this.f;
        int iHashCode = (iA + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.g;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.h;
        int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.i;
        int iHashCode4 = (iHashCode3 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Double d5 = this.j;
        int iHashCode5 = (iHashCode4 + (d5 == null ? 0 : d5.hashCode())) * 31;
        Double d6 = this.k;
        int iHashCode6 = (iHashCode5 + (d6 == null ? 0 : d6.hashCode())) * 31;
        Double d7 = this.l;
        int iHashCode7 = (iHashCode6 + (d7 == null ? 0 : d7.hashCode())) * 31;
        Double d8 = this.m;
        int iA2 = fbu.a((iHashCode7 + (d8 == null ? 0 : d8.hashCode())) * 31, 31, this.n);
        String str = this.o;
        int iHashCode8 = (iA2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.p;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        Map map = this.q;
        return this.u.hashCode() + d6e.a(this.t, fbu.a(fbu.a((iHashCode9 + (map != null ? map.hashCode() : 0)) * 31, 31, this.r), 31, this.s), 31);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "SessionDataLocation(timestamp=", ", locationTimestamp=");
        sbP.append(this.b);
        jg3.o(sbP, ", latitude=", this.c, ", longitude=");
        sbP.append(this.d);
        jg3.o(sbP, ", altitude=", this.e, ", horizontalAccuracy=");
        phd.n(sbP, this.f, ", verticalAccuracy=", this.g, ", speed=");
        phd.n(sbP, this.h, ", speedAccuracy=", this.i, ", course=");
        phd.n(sbP, this.j, ", courseAccuracy=", this.k, ", heading=");
        phd.n(sbP, this.l, ", headingAccuracy=", this.m, ", classification=");
        rr4.B(sbP, this.n, ", classificationId=", this.o, ", segmentIndex=");
        sbP.append(this.p);
        sbP.append(", metadata=");
        sbP.append(this.q);
        sbP.append(", subsystem=");
        rr4.B(sbP, this.r, ", category=", this.s, ", logLevel=");
        sbP.append(this.t);
        sbP.append(", sourceInfo=");
        sbP.append(this.u);
        sbP.append(")");
        return sbP.toString();
    }

    public zqv(long j, long j2, double d, double d2, double d3, Double d4, Double d5, Double d6, Double d7, Double d8, Double d9, Double d10, Double d11, String str, String str2, Integer num, Map map, String str3, String str4, int i, grv grvVar) {
        str3.getClass();
        str4.getClass();
        this.a = j;
        this.b = j2;
        this.c = d;
        this.d = d2;
        this.e = d3;
        this.f = d4;
        this.g = d5;
        this.h = d6;
        this.i = d7;
        this.j = d8;
        this.k = d9;
        this.l = d10;
        this.m = d11;
        this.n = str;
        this.o = str2;
        this.p = num;
        this.q = map;
        this.r = str3;
        this.s = str4;
        this.t = i;
        this.u = grvVar;
    }
}
