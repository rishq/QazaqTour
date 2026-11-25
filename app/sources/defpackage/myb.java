package defpackage;

import ch.qos.logback.classic.Level;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class myb {
    public static final lyb Companion = new lyb();
    public static final xvh[] b0;
    public final Double A;
    public final Double B;
    public final Double C;
    public final String D;
    public final String E;
    public final Integer F;
    public final Integer G;
    public final Integer H;
    public final String I;
    public final String J;
    public final Integer K;
    public final String L;
    public final Integer M;
    public final String N;
    public final Integer O;
    public final String P;
    public final String Q;
    public final String R;
    public final String S;
    public final String T;
    public final Boolean U;
    public final List V;
    public final List W;
    public final k9h X;
    public final k9h Y;
    public final Long Z;
    public final String a;
    public final cyb a0;
    public final String b;
    public final Long c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final Double i;
    public final txb j;
    public final txb k;
    public final Double l;
    public final Double m;
    public final Double n;
    public final Double o;
    public final String p;
    public final Integer q;
    public final Double r;
    public final Integer s;
    public final String t;
    public final Long u;
    public final List v;
    public final List w;
    public final Integer x;
    public final Double y;
    public final Double z;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        b0 = new xvh[]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, myh.a(f2iVar, new jyb((byte) 0)), myh.a(f2iVar, new jyb((byte) 1)), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, myh.a(f2iVar, new jyb((byte) 2)), myh.a(f2iVar, new jyb((byte) 3)), null, null, null, null};
    }

    public myb(int i, int i2, String str, String str2, Long l, String str3, String str4, String str5, String str6, String str7, Double d, txb txbVar, txb txbVar2, Double d2, Double d3, Double d4, Double d5, String str8, Integer num, Double d6, Integer num2, String str9, Long l2, List list, List list2, Integer num3, Double d7, Double d8, Double d9, Double d10, Double d11, String str10, String str11, Integer num4, Integer num5, Integer num6, String str12, String str13, Integer num7, String str14, Integer num8, String str15, Integer num9, String str16, String str17, String str18, String str19, String str20, Boolean bool, List list3, List list4, k9h k9hVar, k9h k9hVar2, Long l3, cyb cybVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = l;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str5;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str6;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str7;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = d;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = txbVar;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = txbVar2;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = d2;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = d3;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = d4;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = d5;
        }
        if ((i & 32768) == 0) {
            this.p = null;
        } else {
            this.p = str8;
        }
        if ((i & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) == 0) {
            this.q = null;
        } else {
            this.q = num;
        }
        if ((i & 131072) == 0) {
            this.r = null;
        } else {
            this.r = d6;
        }
        if ((i & 262144) == 0) {
            this.s = null;
        } else {
            this.s = num2;
        }
        if ((i & 524288) == 0) {
            this.t = null;
        } else {
            this.t = str9;
        }
        if ((i & ByteChannelKt.CHANNEL_MAX_SIZE) == 0) {
            this.u = null;
        } else {
            this.u = l2;
        }
        if ((2097152 & i) == 0) {
            this.v = null;
        } else {
            this.v = list;
        }
        if ((4194304 & i) == 0) {
            this.w = null;
        } else {
            this.w = list2;
        }
        if ((8388608 & i) == 0) {
            this.x = null;
        } else {
            this.x = num3;
        }
        if ((16777216 & i) == 0) {
            this.y = null;
        } else {
            this.y = d7;
        }
        if ((33554432 & i) == 0) {
            this.z = null;
        } else {
            this.z = d8;
        }
        if ((67108864 & i) == 0) {
            this.A = null;
        } else {
            this.A = d9;
        }
        if ((134217728 & i) == 0) {
            this.B = null;
        } else {
            this.B = d10;
        }
        if ((268435456 & i) == 0) {
            this.C = null;
        } else {
            this.C = d11;
        }
        if ((536870912 & i) == 0) {
            this.D = null;
        } else {
            this.D = str10;
        }
        if ((1073741824 & i) == 0) {
            this.E = null;
        } else {
            this.E = str11;
        }
        if ((i & Level.ALL_INT) == 0) {
            this.F = null;
        } else {
            this.F = num4;
        }
        if ((i2 & 1) == 0) {
            this.G = null;
        } else {
            this.G = num5;
        }
        if ((i2 & 2) == 0) {
            this.H = null;
        } else {
            this.H = num6;
        }
        if ((i2 & 4) == 0) {
            this.I = null;
        } else {
            this.I = str12;
        }
        if ((i2 & 8) == 0) {
            this.J = null;
        } else {
            this.J = str13;
        }
        if ((i2 & 16) == 0) {
            this.K = null;
        } else {
            this.K = num7;
        }
        if ((i2 & 32) == 0) {
            this.L = null;
        } else {
            this.L = str14;
        }
        if ((i2 & 64) == 0) {
            this.M = null;
        } else {
            this.M = num8;
        }
        if ((i2 & 128) == 0) {
            this.N = null;
        } else {
            this.N = str15;
        }
        if ((i2 & 256) == 0) {
            this.O = null;
        } else {
            this.O = num9;
        }
        if ((i2 & 512) == 0) {
            this.P = null;
        } else {
            this.P = str16;
        }
        if ((i2 & 1024) == 0) {
            this.Q = null;
        } else {
            this.Q = str17;
        }
        if ((i2 & 2048) == 0) {
            this.R = null;
        } else {
            this.R = str18;
        }
        if ((i2 & 4096) == 0) {
            this.S = null;
        } else {
            this.S = str19;
        }
        if ((i2 & 8192) == 0) {
            this.T = null;
        } else {
            this.T = str20;
        }
        if ((i2 & 16384) == 0) {
            this.U = null;
        } else {
            this.U = bool;
        }
        if ((i2 & 32768) == 0) {
            this.V = null;
        } else {
            this.V = list3;
        }
        if ((i2 & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) == 0) {
            this.W = null;
        } else {
            this.W = list4;
        }
        if ((i2 & 131072) == 0) {
            this.X = null;
        } else {
            this.X = k9hVar;
        }
        if ((i2 & 262144) == 0) {
            this.Y = null;
        } else {
            this.Y = k9hVar2;
        }
        if ((i2 & 524288) == 0) {
            this.Z = null;
        } else {
            this.Z = l3;
        }
        if ((i2 & ByteChannelKt.CHANNEL_MAX_SIZE) == 0) {
            this.a0 = null;
        } else {
            this.a0 = cybVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof myb)) {
            return false;
        }
        myb mybVar = (myb) obj;
        return Intrinsics.f(this.a, mybVar.a) && Intrinsics.f(this.b, mybVar.b) && Intrinsics.f(this.c, mybVar.c) && Intrinsics.f(this.d, mybVar.d) && Intrinsics.f(this.e, mybVar.e) && Intrinsics.f(this.f, mybVar.f) && Intrinsics.f(this.g, mybVar.g) && Intrinsics.f(this.h, mybVar.h) && Intrinsics.f(this.i, mybVar.i) && Intrinsics.f(this.j, mybVar.j) && Intrinsics.f(this.k, mybVar.k) && Intrinsics.f(this.l, mybVar.l) && Intrinsics.f(this.m, mybVar.m) && Intrinsics.f(this.n, mybVar.n) && Intrinsics.f(this.o, mybVar.o) && Intrinsics.f(this.p, mybVar.p) && Intrinsics.f(this.q, mybVar.q) && Intrinsics.f(this.r, mybVar.r) && Intrinsics.f(this.s, mybVar.s) && Intrinsics.f(this.t, mybVar.t) && Intrinsics.f(this.u, mybVar.u) && Intrinsics.f(this.v, mybVar.v) && Intrinsics.f(this.w, mybVar.w) && Intrinsics.f(this.x, mybVar.x) && Intrinsics.f(this.y, mybVar.y) && Intrinsics.f(this.z, mybVar.z) && Intrinsics.f(this.A, mybVar.A) && Intrinsics.f(this.B, mybVar.B) && Intrinsics.f(this.C, mybVar.C) && Intrinsics.f(this.D, mybVar.D) && Intrinsics.f(this.E, mybVar.E) && Intrinsics.f(this.F, mybVar.F) && Intrinsics.f(this.G, mybVar.G) && Intrinsics.f(this.H, mybVar.H) && Intrinsics.f(this.I, mybVar.I) && Intrinsics.f(this.J, mybVar.J) && Intrinsics.f(this.K, mybVar.K) && Intrinsics.f(this.L, mybVar.L) && Intrinsics.f(this.M, mybVar.M) && Intrinsics.f(this.N, mybVar.N) && Intrinsics.f(this.O, mybVar.O) && Intrinsics.f(this.P, mybVar.P) && Intrinsics.f(this.Q, mybVar.Q) && Intrinsics.f(this.R, mybVar.R) && Intrinsics.f(this.S, mybVar.S) && Intrinsics.f(this.T, mybVar.T) && Intrinsics.f(this.U, mybVar.U) && Intrinsics.f(this.V, mybVar.V) && Intrinsics.f(this.W, mybVar.W) && Intrinsics.f(this.X, mybVar.X) && Intrinsics.f(this.Y, mybVar.Y) && Intrinsics.f(this.Z, mybVar.Z) && Intrinsics.f(this.a0, mybVar.a0);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.c;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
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
        Double d = this.i;
        int iHashCode9 = (iHashCode8 + (d == null ? 0 : d.hashCode())) * 31;
        txb txbVar = this.j;
        int iHashCode10 = (iHashCode9 + (txbVar == null ? 0 : txbVar.hashCode())) * 31;
        txb txbVar2 = this.k;
        int iHashCode11 = (iHashCode10 + (txbVar2 == null ? 0 : txbVar2.hashCode())) * 31;
        Double d2 = this.l;
        int iHashCode12 = (iHashCode11 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.m;
        int iHashCode13 = (iHashCode12 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.n;
        int iHashCode14 = (iHashCode13 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Double d5 = this.o;
        int iHashCode15 = (iHashCode14 + (d5 == null ? 0 : d5.hashCode())) * 31;
        String str8 = this.p;
        int iHashCode16 = (iHashCode15 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num = this.q;
        int iHashCode17 = (iHashCode16 + (num == null ? 0 : num.hashCode())) * 31;
        Double d6 = this.r;
        int iHashCode18 = (iHashCode17 + (d6 == null ? 0 : d6.hashCode())) * 31;
        Integer num2 = this.s;
        int iHashCode19 = (iHashCode18 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str9 = this.t;
        int iHashCode20 = (iHashCode19 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Long l2 = this.u;
        int iHashCode21 = (iHashCode20 + (l2 == null ? 0 : l2.hashCode())) * 31;
        List list = this.v;
        int iHashCode22 = (iHashCode21 + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.w;
        int iHashCode23 = (iHashCode22 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num3 = this.x;
        int iHashCode24 = (iHashCode23 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Double d7 = this.y;
        int iHashCode25 = (iHashCode24 + (d7 == null ? 0 : d7.hashCode())) * 31;
        Double d8 = this.z;
        int iHashCode26 = (iHashCode25 + (d8 == null ? 0 : d8.hashCode())) * 31;
        Double d9 = this.A;
        int iHashCode27 = (iHashCode26 + (d9 == null ? 0 : d9.hashCode())) * 31;
        Double d10 = this.B;
        int iHashCode28 = (iHashCode27 + (d10 == null ? 0 : d10.hashCode())) * 31;
        Double d11 = this.C;
        int iHashCode29 = (iHashCode28 + (d11 == null ? 0 : d11.hashCode())) * 31;
        String str10 = this.D;
        int iHashCode30 = (iHashCode29 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.E;
        int iHashCode31 = (iHashCode30 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Integer num4 = this.F;
        int iHashCode32 = (iHashCode31 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.G;
        int iHashCode33 = (iHashCode32 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.H;
        int iHashCode34 = (iHashCode33 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str12 = this.I;
        int iHashCode35 = (iHashCode34 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.J;
        int iHashCode36 = (iHashCode35 + (str13 == null ? 0 : str13.hashCode())) * 31;
        Integer num7 = this.K;
        int iHashCode37 = (iHashCode36 + (num7 == null ? 0 : num7.hashCode())) * 31;
        String str14 = this.L;
        int iHashCode38 = (iHashCode37 + (str14 == null ? 0 : str14.hashCode())) * 31;
        Integer num8 = this.M;
        int iHashCode39 = (iHashCode38 + (num8 == null ? 0 : num8.hashCode())) * 31;
        String str15 = this.N;
        int iHashCode40 = (iHashCode39 + (str15 == null ? 0 : str15.hashCode())) * 31;
        Integer num9 = this.O;
        int iHashCode41 = (iHashCode40 + (num9 == null ? 0 : num9.hashCode())) * 31;
        String str16 = this.P;
        int iHashCode42 = (iHashCode41 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.Q;
        int iHashCode43 = (iHashCode42 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.R;
        int iHashCode44 = (iHashCode43 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.S;
        int iHashCode45 = (iHashCode44 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.T;
        int iHashCode46 = (iHashCode45 + (str20 == null ? 0 : str20.hashCode())) * 31;
        Boolean bool = this.U;
        int iHashCode47 = (iHashCode46 + (bool == null ? 0 : bool.hashCode())) * 31;
        List list3 = this.V;
        int iHashCode48 = (iHashCode47 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List list4 = this.W;
        int iHashCode49 = (iHashCode48 + (list4 == null ? 0 : list4.hashCode())) * 31;
        k9h k9hVar = this.X;
        int iHashCode50 = (iHashCode49 + (k9hVar == null ? 0 : k9hVar.hashCode())) * 31;
        k9h k9hVar2 = this.Y;
        int iHashCode51 = (iHashCode50 + (k9hVar2 == null ? 0 : k9hVar2.hashCode())) * 31;
        Long l3 = this.Z;
        int iHashCode52 = (iHashCode51 + (l3 == null ? 0 : l3.hashCode())) * 31;
        cyb cybVar = this.a0;
        return iHashCode52 + (cybVar != null ? cybVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("SuggestionResult(type=", this.a, ", objectId=", this.b, ", id=");
        h18.s(sbW, this.c, ", name=", this.d, ", nameWithFormatting=");
        rr4.B(sbW, this.e, ", shortName=", this.f, ", slug=");
        rr4.B(sbW, this.g, ", overview=", this.h, ", popularity=");
        sbW.append(this.i);
        sbW.append(", geoLoc=");
        sbW.append(this.j);
        sbW.append(", clusterGeoLoc=");
        sbW.append(this.k);
        sbW.append(", lat=");
        sbW.append(this.l);
        sbW.append(", lng=");
        phd.n(sbW, this.m, ", length=", this.n, ", elevationGain=");
        sbW.append(this.o);
        sbW.append(", difficulty=");
        sbW.append(this.p);
        sbW.append(", difficultyRating=");
        sbW.append(this.q);
        sbW.append(", avgRating=");
        sbW.append(this.r);
        sbW.append(", numReviews=");
        h18.r(sbW, this.s, ", routeType=", this.t, ", verifiedMapId=");
        sbW.append(this.u);
        sbW.append(", activities=");
        sbW.append(this.v);
        sbW.append(", features=");
        sbW.append(this.w);
        sbW.append(", numPhotos=");
        sbW.append(this.x);
        sbW.append(", durationMinutes=");
        phd.n(sbW, this.y, ", durationMinutesHiking=", this.z, ", durationMinutesTrailRunning=");
        phd.n(sbW, this.A, ", durationMinutesMountainBiking=", this.B, ", durationMinutesCycling=");
        sbW.append(this.C);
        sbW.append(", areaName=");
        sbW.append(this.D);
        sbW.append(", areaType=");
        h18.u(sbW, this.E, ", areaId=", this.F, ", trailsCount=");
        sh5.x(sbW, this.G, ", trailCount=", this.H, ", locationType=");
        rr4.B(sbW, this.I, ", cityName=", this.J, ", cityId=");
        h18.r(sbW, this.K, ", stateName=", this.L, ", stateId=");
        h18.r(sbW, this.M, ", countryName=", this.N, ", countryId=");
        h18.r(sbW, this.O, ", subtype=", this.P, ", photoUrl=");
        rr4.B(sbW, this.Q, ", backgroundColor=", this.R, ", typeLabel=");
        rr4.B(sbW, this.S, ", locationLabel=", this.T, ", hasGuides=");
        sbW.append(this.U);
        sbW.append(", guides=");
        sbW.append(this.V);
        sbW.append(", curatedLists=");
        sbW.append(this.W);
        sbW.append(", filters=");
        sbW.append(this.X);
        sbW.append(", exclude=");
        sbW.append(this.Y);
        sbW.append(", createdAt=");
        sbW.append(this.Z);
        sbW.append(", highlightResult=");
        sbW.append(this.a0);
        sbW.append(")");
        return sbW.toString();
    }
}
