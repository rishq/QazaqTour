package defpackage;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@lmv(with = osa.class)
public final class nsa {
    public static final msa Companion = new msa();
    public final Integer A;
    public final Boolean B;
    public final String C;
    public final Map D;
    public final String a;
    public final mo1 b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final Integer j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;
    public final Boolean t;
    public final Long u;
    public final String v;
    public final String w;
    public final String x;
    public final String y;
    public final String z;

    /* JADX WARN: Illegal instructions before constructor call */
    public nsa(String str, mo1 mo1Var, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, Boolean bool, Long l, String str16, String str17, String str18, String str19, String str20, Integer num2, Boolean bool2, String str21, Map map, int i) {
        Map map2;
        String str22 = (i & 1) != 0 ? null : str;
        mo1 mo1Var2 = (i & 2) != 0 ? null : mo1Var;
        String str23 = (i & 4) != 0 ? null : str2;
        String str24 = (i & 8) != 0 ? null : str3;
        String str25 = (i & 16) != 0 ? null : str4;
        String str26 = (i & 32) != 0 ? null : str5;
        String str27 = (i & 64) != 0 ? null : str6;
        String str28 = (i & 128) != 0 ? null : str7;
        String str29 = (i & 256) != 0 ? null : "9.2.0";
        Integer num3 = (i & 512) != 0 ? null : num;
        String str30 = (i & 1024) != 0 ? null : str8;
        String str31 = (i & 4096) != 0 ? null : str9;
        String str32 = (i & 8192) != 0 ? null : str10;
        String str33 = (i & 16384) != 0 ? null : str11;
        String str34 = (32768 & i) != 0 ? null : str12;
        String str35 = (65536 & i) != 0 ? null : str13;
        String str36 = (131072 & i) != 0 ? null : str14;
        String str37 = (262144 & i) != 0 ? null : str15;
        Boolean bool3 = (524288 & i) != 0 ? null : bool;
        Long l2 = (1048576 & i) != 0 ? null : l;
        String str38 = (2097152 & i) != 0 ? null : str16;
        String str39 = (4194304 & i) != 0 ? null : str17;
        String str40 = (8388608 & i) != 0 ? null : str18;
        String str41 = (16777216 & i) != 0 ? null : str19;
        String str42 = (33554432 & i) != 0 ? null : str20;
        Integer num4 = (67108864 & i) != 0 ? null : num2;
        Boolean bool4 = (134217728 & i) != 0 ? null : bool2;
        String str43 = (268435456 & i) != 0 ? null : str21;
        if ((i & 536870912) != 0) {
            aaa aaaVar = aaa.b;
            aaaVar.getClass();
            map2 = aaaVar;
        } else {
            map2 = map;
        }
        this(str22, mo1Var2, str23, str24, str25, str26, str27, str28, str29, num3, str30, null, str31, str32, str33, str34, str35, str36, str37, bool3, l2, str38, str39, str40, str41, str42, num4, bool4, str43, map2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nsa)) {
            return false;
        }
        nsa nsaVar = (nsa) obj;
        return Intrinsics.f(this.a, nsaVar.a) && this.b == nsaVar.b && Intrinsics.f(this.c, nsaVar.c) && Intrinsics.f(this.d, nsaVar.d) && Intrinsics.f(this.e, nsaVar.e) && Intrinsics.f(this.f, nsaVar.f) && Intrinsics.f(this.g, nsaVar.g) && Intrinsics.f(this.h, nsaVar.h) && Intrinsics.f(this.i, nsaVar.i) && Intrinsics.f(this.j, nsaVar.j) && Intrinsics.f(this.k, nsaVar.k) && Intrinsics.f(this.l, nsaVar.l) && Intrinsics.f(this.m, nsaVar.m) && Intrinsics.f(this.n, nsaVar.n) && Intrinsics.f(this.o, nsaVar.o) && Intrinsics.f(this.p, nsaVar.p) && Intrinsics.f(this.q, nsaVar.q) && Intrinsics.f(this.r, nsaVar.r) && Intrinsics.f(this.s, nsaVar.s) && Intrinsics.f(this.t, nsaVar.t) && Intrinsics.f(this.u, nsaVar.u) && Intrinsics.f(this.v, nsaVar.v) && Intrinsics.f(this.w, nsaVar.w) && Intrinsics.f(this.x, nsaVar.x) && Intrinsics.f(this.y, nsaVar.y) && Intrinsics.f(this.z, nsaVar.z) && Intrinsics.f(this.A, nsaVar.A) && Intrinsics.f(this.B, nsaVar.B) && Intrinsics.f(this.C, nsaVar.C) && Intrinsics.f(this.D, nsaVar.D);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        mo1 mo1Var = this.b;
        int iHashCode2 = (iHashCode + (mo1Var == null ? 0 : mo1Var.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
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
        String str8 = this.i;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num = this.j;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        String str9 = this.k;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.l;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.m;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.n;
        int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.o;
        int iHashCode15 = (iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.p;
        int iHashCode16 = (iHashCode15 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.q;
        int iHashCode17 = (iHashCode16 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.r;
        int iHashCode18 = (iHashCode17 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.s;
        int iHashCode19 = (iHashCode18 + (str17 == null ? 0 : str17.hashCode())) * 31;
        Boolean bool = this.t;
        int iHashCode20 = (iHashCode19 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l = this.u;
        int iHashCode21 = (iHashCode20 + (l == null ? 0 : l.hashCode())) * 31;
        String str18 = this.v;
        int iHashCode22 = (iHashCode21 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.w;
        int iHashCode23 = (iHashCode22 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.x;
        int iHashCode24 = (iHashCode23 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.y;
        int iHashCode25 = (iHashCode24 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.z;
        int iHashCode26 = (iHashCode25 + (str22 == null ? 0 : str22.hashCode())) * 31;
        Integer num2 = this.A;
        int iHashCode27 = (iHashCode26 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool2 = this.B;
        int iHashCode28 = (iHashCode27 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str23 = this.C;
        return this.D.hashCode() + ((iHashCode28 + (str23 != null ? str23.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EnvelopeResource(appVersion=");
        sb.append(this.a);
        sb.append(", appFramework=");
        sb.append(this.b);
        sb.append(", buildId=");
        rr4.B(sb, this.c, ", appEcosystemId=", this.d, ", buildType=");
        rr4.B(sb, this.e, ", buildFlavor=", this.f, ", environment=");
        rr4.B(sb, this.g, ", bundleVersion=", this.h, ", sdkVersion=");
        h18.u(sb, this.i, ", sdkSimpleVersion=", this.j, ", reactNativeBundleId=");
        rr4.B(sb, this.k, ", reactNativeVersion=", this.l, ", javascriptPatchNumber=");
        rr4.B(sb, this.m, ", hostedPlatformVersion=", this.n, ", hostedSdkVersion=");
        rr4.B(sb, this.o, ", unityBuildId=", this.p, ", deviceManufacturer=");
        rr4.B(sb, this.q, ", deviceModel=", this.r, ", deviceArchitecture=");
        sb.append(this.s);
        sb.append(", jailbroken=");
        sb.append(this.t);
        sb.append(", diskTotalCapacity=");
        h18.s(sb, this.u, ", osType=", this.v, ", osName=");
        rr4.B(sb, this.w, ", osVersion=", this.x, ", osCode=");
        rr4.B(sb, this.y, ", screenResolution=", this.z, ", numCores=");
        sb.append(this.A);
        sb.append(", usesEmmcStorage=");
        sb.append(this.B);
        sb.append(", deviceSocModel=");
        sb.append(this.C);
        sb.append(", extras=");
        sb.append(this.D);
        sb.append(")");
        return sb.toString();
    }

    public nsa(String str, mo1 mo1Var, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, Boolean bool, Long l, String str18, String str19, String str20, String str21, String str22, Integer num2, Boolean bool2, String str23, Map map) {
        map.getClass();
        this.a = str;
        this.b = mo1Var;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = num;
        this.k = str9;
        this.l = str10;
        this.m = str11;
        this.n = str12;
        this.o = str13;
        this.p = str14;
        this.q = str15;
        this.r = str16;
        this.s = str17;
        this.t = bool;
        this.u = l;
        this.v = str18;
        this.w = str19;
        this.x = str20;
        this.y = str21;
        this.z = str22;
        this.A = num2;
        this.B = bool2;
        this.C = str23;
        this.D = map;
    }
}
