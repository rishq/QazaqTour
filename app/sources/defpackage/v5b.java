package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class v5b {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final Map p;
    public final Map q;
    public final Map r;

    public v5b(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, LinkedHashMap linkedHashMap3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = str9;
        this.j = str10;
        this.k = str11;
        this.l = str12;
        this.m = str13;
        this.n = str14;
        this.o = str15;
        this.p = linkedHashMap;
        this.q = linkedHashMap2;
        this.r = linkedHashMap3;
    }

    public final u5b a() {
        u5b u5bVar = new u5b();
        u5bVar.a = this.a;
        u5bVar.b = this.b;
        u5bVar.c = this.c;
        u5bVar.d = this.d;
        u5bVar.e = this.e;
        u5bVar.f = this.f;
        u5bVar.g = this.g;
        u5bVar.h = this.h;
        u5bVar.i = this.i;
        u5bVar.j = this.j;
        u5bVar.k = this.k;
        u5bVar.l = this.l;
        u5bVar.m = this.m;
        u5bVar.n = this.n;
        u5bVar.o = this.o;
        Map map = this.p;
        u5bVar.p = map != null ? new LinkedHashMap(map) : null;
        Map map2 = this.q;
        u5bVar.q = map2 != null ? new LinkedHashMap(map2) : null;
        u5bVar.b(this.r);
        return u5bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!v5b.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        v5b v5bVar = (v5b) obj;
        return Intrinsics.f(this.a, v5bVar.a) && Intrinsics.f(this.b, v5bVar.b) && Intrinsics.f(this.c, v5bVar.c) && Intrinsics.f(this.d, v5bVar.d) && Intrinsics.f(this.e, v5bVar.e) && Intrinsics.f(this.f, v5bVar.f) && Intrinsics.f(this.g, v5bVar.g) && Intrinsics.f(this.h, v5bVar.h) && Intrinsics.f(this.i, v5bVar.i) && Intrinsics.f(this.j, v5bVar.j) && Intrinsics.f(this.k, v5bVar.k) && Intrinsics.f(this.l, v5bVar.l) && Intrinsics.f(this.m, v5bVar.m) && Intrinsics.f(this.n, v5bVar.n) && Intrinsics.f(this.o, v5bVar.o) && Intrinsics.f(this.p, v5bVar.p) && Intrinsics.f(this.q, v5bVar.q) && Intrinsics.f(this.r, v5bVar.r);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.e;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.f;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.g;
        int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.h;
        int iHashCode8 = (iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.i;
        int iHashCode9 = (iHashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.j;
        int iHashCode10 = (iHashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.k;
        int iHashCode11 = (iHashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31;
        String str12 = this.l;
        int iHashCode12 = (iHashCode11 + (str12 != null ? str12.hashCode() : 0)) * 31;
        String str13 = this.m;
        int iHashCode13 = (iHashCode12 + (str13 != null ? str13.hashCode() : 0)) * 31;
        String str14 = this.n;
        int iHashCode14 = (iHashCode13 + (str14 != null ? str14.hashCode() : 0)) * 31;
        String str15 = this.o;
        int iHashCode15 = (iHashCode14 + (str15 != null ? str15.hashCode() : 0)) * 31;
        Map map = this.p;
        int iHashCode16 = (iHashCode15 + (map != null ? map.hashCode() : 0)) * 31;
        Map map2 = this.q;
        int iHashCode17 = (iHashCode16 + (map2 != null ? map2.hashCode() : 0)) * 31;
        Map map3 = this.r;
        return iHashCode17 + (map3 != null ? map3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExperimentUser(userId=");
        sb.append(this.a);
        sb.append(", deviceId=");
        sb.append(this.b);
        sb.append(", country=");
        sb.append(this.c);
        sb.append(", region=");
        sb.append(this.d);
        sb.append(", dma=");
        sb.append(this.e);
        sb.append(", city=");
        sb.append(this.f);
        sb.append(", language=");
        sb.append(this.g);
        sb.append(", platform=");
        sb.append(this.h);
        sb.append(", version=");
        sb.append(this.i);
        sb.append(", os=");
        sb.append(this.j);
        sb.append(", deviceManufacturer=");
        sb.append(this.k);
        sb.append(", deviceBrand=");
        sb.append(this.l);
        sb.append(", deviceModel=");
        sb.append(this.m);
        sb.append(", carrier=");
        sb.append(this.n);
        sb.append(", library=");
        sb.append(this.o);
        sb.append(", userProperties=");
        sb.append(this.p);
        sb.append(", groups=");
        sb.append(this.q);
        sb.append(", groupProperties=");
        return fbu.m(sb, this.r, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public v5b() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }
}
