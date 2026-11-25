package defpackage;

import io.netty.channel.AdaptiveRecvByteBufAllocator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class luc {
    public static final kuc Companion = new kuc();
    public final Long a;
    public final Boolean b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final Boolean g;
    public final Boolean h;
    public final Boolean i;
    public final cuc j;
    public final Boolean k;
    public final Boolean l;
    public final String m;
    public final iuc n;
    public final Boolean o;
    public final String p;
    public final String q;

    public /* synthetic */ luc(int i, Long l, Boolean bool, String str, String str2, String str3, String str4, Boolean bool2, Boolean bool3, Boolean bool4, cuc cucVar, Boolean bool5, Boolean bool6, String str5, iuc iucVar, Boolean bool7, String str6, String str7) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = bool;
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
            this.e = null;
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
            this.g = bool2;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = bool3;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = bool4;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = cucVar;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = bool5;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = bool6;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = str5;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = iucVar;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = bool7;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = str6;
        }
        if ((i & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) == 0) {
            this.q = null;
        } else {
            this.q = str7;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof luc)) {
            return false;
        }
        luc lucVar = (luc) obj;
        return Intrinsics.f(this.a, lucVar.a) && Intrinsics.f(this.b, lucVar.b) && Intrinsics.f(this.c, lucVar.c) && Intrinsics.f(this.d, lucVar.d) && Intrinsics.f(this.e, lucVar.e) && Intrinsics.f(this.f, lucVar.f) && Intrinsics.f(this.g, lucVar.g) && Intrinsics.f(this.h, lucVar.h) && Intrinsics.f(this.i, lucVar.i) && Intrinsics.f(this.j, lucVar.j) && Intrinsics.f(this.k, lucVar.k) && Intrinsics.f(this.l, lucVar.l) && Intrinsics.f(this.m, lucVar.m) && Intrinsics.f(this.n, lucVar.n) && Intrinsics.f(this.o, lucVar.o) && Intrinsics.f(this.p, lucVar.p) && Intrinsics.f(this.q, lucVar.q);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Boolean bool = this.b;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool2 = this.g;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.h;
        int iHashCode8 = (iHashCode7 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.i;
        int iHashCode9 = (iHashCode8 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        cuc cucVar = this.j;
        int iHashCode10 = (iHashCode9 + (cucVar == null ? 0 : cucVar.hashCode())) * 31;
        Boolean bool5 = this.k;
        int iHashCode11 = (iHashCode10 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.l;
        int iHashCode12 = (iHashCode11 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        String str5 = this.m;
        int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
        iuc iucVar = this.n;
        int iHashCode14 = (iHashCode13 + (iucVar == null ? 0 : iucVar.hashCode())) * 31;
        Boolean bool7 = this.o;
        int iHashCode15 = (iHashCode14 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        String str6 = this.p;
        int iHashCode16 = (iHashCode15 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.q;
        return iHashCode16 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UserResponse(id=");
        sb.append(this.a);
        sb.append(", isPrivate=");
        sb.append(this.b);
        sb.append(", username=");
        rr4.B(sb, this.c, ", firstName=", this.d, ", lastName=");
        rr4.B(sb, this.e, ", slug=", this.f, ", isAdmin=");
        coi.s(sb, this.g, ", usesMetric=", this.h, ", displaysSpeed=");
        sb.append(this.i);
        sb.append(", profilePhoto=");
        sb.append(this.j);
        sb.append(", isPro=");
        coi.s(sb, this.k, ", isPromoEligible=", this.l, ", marketingLanguagePreference=");
        sb.append(this.m);
        sb.append(", location=");
        sb.append(this.n);
        sb.append(", hasNoEmail=");
        phd.m(sb, this.o, ", created=", this.p, ", uuid=");
        return u.p(sb, this.q, ")");
    }
}
