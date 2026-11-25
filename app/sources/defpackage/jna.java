package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class jna {
    public static final fna Companion = new fna();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final Boolean f;
    public final Double g;
    public final Double h;
    public final Boolean i;
    public final Boolean j;
    public final Integer k;
    public final Boolean l;
    public final String m;
    public final ina n;

    public /* synthetic */ jna(int i, String str, String str2, String str3, String str4, String str5, Boolean bool, Double d, Double d2, Boolean bool2, Boolean bool3, Integer num, Boolean bool4, String str6, ina inaVar) {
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
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str5;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = bool;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = d;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = d2;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = bool2;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = bool3;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = num;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = bool4;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = str6;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = inaVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jna)) {
            return false;
        }
        jna jnaVar = (jna) obj;
        return Intrinsics.f(this.a, jnaVar.a) && Intrinsics.f(this.b, jnaVar.b) && Intrinsics.f(this.c, jnaVar.c) && Intrinsics.f(this.d, jnaVar.d) && Intrinsics.f(this.e, jnaVar.e) && Intrinsics.f(this.f, jnaVar.f) && Intrinsics.f(this.g, jnaVar.g) && Intrinsics.f(this.h, jnaVar.h) && Intrinsics.f(this.i, jnaVar.i) && Intrinsics.f(this.j, jnaVar.j) && Intrinsics.f(this.k, jnaVar.k) && Intrinsics.f(this.l, jnaVar.l) && Intrinsics.f(this.m, jnaVar.m) && Intrinsics.f(this.n, jnaVar.n);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.f;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Double d = this.g;
        int iHashCode7 = (iHashCode6 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.h;
        int iHashCode8 = (iHashCode7 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Boolean bool2 = this.i;
        int iHashCode9 = (iHashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.j;
        int iHashCode10 = (iHashCode9 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Integer num = this.k;
        int iHashCode11 = (iHashCode10 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool4 = this.l;
        int iHashCode12 = (iHashCode11 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str6 = this.m;
        int iHashCode13 = (iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31;
        ina inaVar = this.n;
        return iHashCode13 + (inaVar != null ? inaVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Request(firstName=", this.a, ", lastName=", this.b, ", email=");
        rr4.B(sbW, this.c, ", zip=", this.d, ", activities=");
        sbW.append(this.e);
        sbW.append(", private=");
        sbW.append(this.f);
        sbW.append(", latitude=");
        phd.n(sbW, this.g, ", longitude=", this.h, ", metric=");
        coi.s(sbW, this.i, ", emailNone=", this.j, ", locationObjectId=");
        sbW.append(this.k);
        sbW.append(", displaySpeed=");
        sbW.append(this.l);
        sbW.append(", locale=");
        sbW.append(this.m);
        sbW.append(", ageRestrictionInfo=");
        sbW.append(this.n);
        sbW.append(")");
        return sbW.toString();
    }

    public jna(ina inaVar) {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
        this.l = null;
        this.m = null;
        this.n = inaVar;
    }
}
