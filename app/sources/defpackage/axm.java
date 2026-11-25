package defpackage;

import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@lmv
public final class axm {
    public static final zwm Companion = new zwm();
    public static final xvh[] v;
    public final Long a;
    public final Long b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final Integer g;
    public final String h;
    public final Map i;
    public final Integer j;
    public final String k;
    public final Integer l;
    public final Map m;
    public final Integer n;
    public final Integer o;
    public final String p;
    public final String q;
    public final Long r;
    public final String s;
    public final String t;
    public final String u;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        v = new xvh[]{null, null, null, null, null, null, null, null, myh.a(f2iVar, new m4m((byte) 25)), null, null, null, myh.a(f2iVar, new m4m((byte) 26)), null, null, null, null, null, null, null, null};
    }

    public axm(Long l, Long l2, String str, String str2, String str3, Integer num, String str4, Map map, Integer num2, String str5, Integer num3, Map map2, Integer num4, Integer num5, String str6, String str7, Long l3, String str8, String str9, String str10, int i) {
        Long l4 = (i & 1) != 0 ? null : l;
        Long l5 = (i & 2) != 0 ? null : l2;
        String str11 = (i & 4) != 0 ? null : str;
        String str12 = (i & 8) != 0 ? null : str2;
        String strF = rr4.f();
        String str13 = (i & 32) != 0 ? null : str3;
        Integer num6 = (i & 64) != 0 ? null : num;
        String str14 = (i & 128) != 0 ? null : str4;
        Map map3 = (i & 256) != 0 ? null : map;
        Integer num7 = (i & 512) != 0 ? null : num2;
        String str15 = (i & 1024) != 0 ? null : str5;
        Integer num8 = (i & 2048) != 0 ? null : num3;
        Map map4 = (i & 4096) != 0 ? null : map2;
        Integer num9 = (i & 8192) != 0 ? null : num4;
        Integer num10 = (i & 16384) != 0 ? null : num5;
        String str16 = (i & 32768) != 0 ? null : str6;
        String str17 = (i & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) != 0 ? null : str7;
        Long l6 = (i & 131072) != 0 ? null : l3;
        String str18 = (i & 262144) != 0 ? null : str8;
        String str19 = (i & 524288) != 0 ? null : str9;
        String str20 = (i & ByteChannelKt.CHANNEL_MAX_SIZE) != 0 ? null : str10;
        this.a = l4;
        this.b = l5;
        this.c = str11;
        this.d = str12;
        this.e = strF;
        this.f = str13;
        this.g = num6;
        this.h = str14;
        this.i = map3;
        this.j = num7;
        this.k = str15;
        this.l = num8;
        this.m = map4;
        this.n = num9;
        this.o = num10;
        this.p = str16;
        this.q = str17;
        this.r = l6;
        this.s = str18;
        this.t = str19;
        this.u = str20;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof axm)) {
            return false;
        }
        axm axmVar = (axm) obj;
        return Intrinsics.f(this.a, axmVar.a) && Intrinsics.f(this.b, axmVar.b) && Intrinsics.f(this.c, axmVar.c) && Intrinsics.f(this.d, axmVar.d) && Intrinsics.f(this.e, axmVar.e) && Intrinsics.f(this.f, axmVar.f) && Intrinsics.f(this.g, axmVar.g) && Intrinsics.f(this.h, axmVar.h) && Intrinsics.f(this.i, axmVar.i) && Intrinsics.f(this.j, axmVar.j) && Intrinsics.f(this.k, axmVar.k) && Intrinsics.f(this.l, axmVar.l) && Intrinsics.f(this.m, axmVar.m) && Intrinsics.f(this.n, axmVar.n) && Intrinsics.f(this.o, axmVar.o) && Intrinsics.f(this.p, axmVar.p) && Intrinsics.f(this.q, axmVar.q) && Intrinsics.f(this.r, axmVar.r) && Intrinsics.f(this.s, axmVar.s) && Intrinsics.f(this.t, axmVar.t) && Intrinsics.f(this.u, axmVar.u);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.b;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iA = fbu.a((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.e);
        String str3 = this.f;
        int iHashCode4 = (iA + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.g;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Map map = this.i;
        int iHashCode7 = (iHashCode6 + (map == null ? 0 : map.hashCode())) * 31;
        Integer num2 = this.j;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str5 = this.k;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num3 = this.l;
        int iHashCode10 = (iHashCode9 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Map map2 = this.m;
        int iHashCode11 = (iHashCode10 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Integer num4 = this.n;
        int iHashCode12 = (iHashCode11 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.o;
        int iHashCode13 = (iHashCode12 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str6 = this.p;
        int iHashCode14 = (iHashCode13 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.q;
        int iHashCode15 = (iHashCode14 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Long l3 = this.r;
        int iHashCode16 = (iHashCode15 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str8 = this.s;
        int iHashCode17 = (iHashCode16 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.t;
        int iHashCode18 = (iHashCode17 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.u;
        return iHashCode18 + (str10 != null ? str10.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbD = phd.d("NetworkCapturedCall(duration=", this.a, ", endTime=", this.b, ", httpMethod=");
        rr4.B(sbD, this.c, ", matchedUrl=", this.d, ", networkId=");
        rr4.B(sbD, this.e, ", requestBody=", this.f, ", requestBodySize=");
        h18.r(sbD, this.g, ", requestQuery=", this.h, ", requestQueryHeaders=");
        sbD.append(this.i);
        sbD.append(", requestSize=");
        sbD.append(this.j);
        sbD.append(", responseBody=");
        h18.u(sbD, this.k, ", responseBodySize=", this.l, ", responseHeaders=");
        sbD.append(this.m);
        sbD.append(", responseSize=");
        sbD.append(this.n);
        sbD.append(", responseStatus=");
        h18.r(sbD, this.o, ", sessionPartId=", this.p, ", userSessionId=");
        sbD.append(this.q);
        sbD.append(", startTime=");
        sbD.append(this.r);
        sbD.append(", url=");
        rr4.B(sbD, this.s, ", errorMessage=", this.t, ", encryptedPayload=");
        return u.p(sbD, this.u, ")");
    }

    public /* synthetic */ axm(int i, Long l, Long l2, String str, String str2, String str3, String str4, Integer num, String str5, Map map, Integer num2, String str6, Integer num3, Map map2, Integer num4, Integer num5, String str7, String str8, Long l3, String str9, String str10, String str11) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = l2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
        if ((i & 16) == 0) {
            this.e = rr4.f();
        } else {
            this.e = str3;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str4;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = num;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str5;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = map;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = num2;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str6;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = num3;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = map2;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = num4;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = num5;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = str7;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = str8;
        }
        if ((131072 & i) == 0) {
            this.r = null;
        } else {
            this.r = l3;
        }
        if ((262144 & i) == 0) {
            this.s = null;
        } else {
            this.s = str9;
        }
        if ((524288 & i) == 0) {
            this.t = null;
        } else {
            this.t = str10;
        }
        if ((i & ByteChannelKt.CHANNEL_MAX_SIZE) == 0) {
            this.u = null;
        } else {
            this.u = str11;
        }
    }
}
