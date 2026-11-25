package defpackage;

import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class yy00 {
    public static final xy00 Companion = new xy00();
    public static final xvh[] r = {null, null, null, null, null, null, null, null, null, null, null, myh.a(f2i.PUBLICATION, new ux00(4)), null, null, null, null, null};
    public final Long a;
    public final String b;
    public final String c;
    public final String d;
    public final Double e;
    public final Integer f;
    public final String g;
    public final Double h;
    public final Double i;
    public final String j;
    public final Integer k;
    public final List l;
    public final String m;
    public final String n;
    public final Double o;
    public final Double p;
    public final Long q;

    public yy00(int i, Long l, String str, String str2, String str3, Double d, Integer num, String str4, Double d2, Double d3, String str5, Integer num2, List list, String str6, String str7, Double d4, Double d5, Long l2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = d;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str4;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = d2;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = d3;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str5;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = num2;
        }
        if ((i & 2048) == 0) {
            this.l = y9a.b;
        } else {
            this.l = list;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = str6;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str7;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = d4;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = d5;
        }
        if ((i & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) == 0) {
            this.q = null;
        } else {
            this.q = l2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yy00)) {
            return false;
        }
        yy00 yy00Var = (yy00) obj;
        return Intrinsics.f(this.a, yy00Var.a) && Intrinsics.f(this.b, yy00Var.b) && Intrinsics.f(this.c, yy00Var.c) && Intrinsics.f(this.d, yy00Var.d) && Intrinsics.f(this.e, yy00Var.e) && Intrinsics.f(this.f, yy00Var.f) && Intrinsics.f(this.g, yy00Var.g) && Intrinsics.f(this.h, yy00Var.h) && Intrinsics.f(this.i, yy00Var.i) && Intrinsics.f(this.j, yy00Var.j) && Intrinsics.f(this.k, yy00Var.k) && Intrinsics.f(this.l, yy00Var.l) && Intrinsics.f(this.m, yy00Var.m) && Intrinsics.f(this.n, yy00Var.n) && Intrinsics.f(this.o, yy00Var.o) && Intrinsics.f(this.p, yy00Var.p) && Intrinsics.f(this.q, yy00Var.q);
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
        Double d = this.e;
        int iHashCode5 = (iHashCode4 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num = this.f;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Double d2 = this.h;
        int iHashCode8 = (iHashCode7 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.i;
        int iHashCode9 = (iHashCode8 + (d3 == null ? 0 : d3.hashCode())) * 31;
        String str5 = this.j;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.k;
        int iB = fbu.b((iHashCode10 + (num2 == null ? 0 : num2.hashCode())) * 31, 31, this.l);
        String str6 = this.m;
        int iHashCode11 = (iB + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.n;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Double d4 = this.o;
        int iHashCode13 = (iHashCode12 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Double d5 = this.p;
        int iHashCode14 = (iHashCode13 + (d5 == null ? 0 : d5.hashCode())) * 31;
        Long l2 = this.q;
        return iHashCode14 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbG = hza.g("Trail(trailId=", this.a, ", name=", this.b, ", url=");
        rr4.B(sbG, this.c, ", location=", this.d, ", rating=");
        sbG.append(this.e);
        sbG.append(", difficultyRating=");
        sbG.append(this.f);
        sbG.append(", routeType=");
        phd.o(sbG, this.g, ", lengthMiles=", this.h, ", lengthMeters=");
        sbG.append(this.i);
        sbG.append(", elevationGain=");
        sbG.append(this.j);
        sbG.append(", durationMinutes=");
        sbG.append(this.k);
        sbG.append(", features=");
        sbG.append(this.l);
        sbG.append(", profilePhotoUrl=");
        rr4.B(sbG, this.m, ", curatedDescription=", this.n, ", trailHeadLatitude=");
        phd.n(sbG, this.o, ", trailHeadLongitude=", this.p, ", verifiedMapId=");
        return h18.m(sbG, this.q, ")");
    }
}
