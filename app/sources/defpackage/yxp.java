package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class yxp {
    public static final xxp Companion = new xxp();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final Integer h;
    public final Integer i;
    public final Boolean j;
    public final String k;
    public final Long l;
    public final String m;

    public /* synthetic */ yxp(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, Integer num2, Boolean bool, String str8, Long l, String str9) {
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
            this.f = str6;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str7;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = num;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = num2;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = bool;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str8;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = l;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = str9;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yxp)) {
            return false;
        }
        yxp yxpVar = (yxp) obj;
        return Intrinsics.f(this.a, yxpVar.a) && Intrinsics.f(this.b, yxpVar.b) && Intrinsics.f(this.c, yxpVar.c) && Intrinsics.f(this.d, yxpVar.d) && Intrinsics.f(this.e, yxpVar.e) && Intrinsics.f(this.f, yxpVar.f) && Intrinsics.f(this.g, yxpVar.g) && Intrinsics.f(this.h, yxpVar.h) && Intrinsics.f(this.i, yxpVar.i) && Intrinsics.f(this.j, yxpVar.j) && Intrinsics.f(this.k, yxpVar.k) && Intrinsics.f(this.l, yxpVar.l) && Intrinsics.f(this.m, yxpVar.m);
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
        String str6 = this.f;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.g;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num = this.h;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.i;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.j;
        int iHashCode10 = (iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str8 = this.k;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Long l = this.l;
        int iHashCode12 = (iHashCode11 + (l == null ? 0 : l.hashCode())) * 31;
        String str9 = this.m;
        return iHashCode12 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("PermitAvailabilityDateApiModel(tripDate=", this.a, ", seasonStartDate=", this.b, ", seasonEndDate=");
        rr4.B(sbW, this.c, ", name=", this.d, ", applicationOpensAt=");
        rr4.B(sbW, this.e, ", applicationClosesAt=", this.f, ", resultsAvailableAt=");
        h18.u(sbW, this.g, ", availableQuota=", this.h, ", remaining=");
        sbW.append(this.i);
        sbW.append(", isWalkup=");
        sbW.append(this.j);
        sbW.append(", applicationUrl=");
        sbW.append(this.k);
        sbW.append(", permitPeriodId=");
        sbW.append(this.l);
        sbW.append(", permitPeriodName=");
        return u.p(sbW, this.m, ")");
    }

    public yxp(String str, String str2, String str3, String str4, Integer num, Integer num2, String str5, Long l, String str6, int i) {
        Boolean bool = Boolean.FALSE;
        l = (i & 2048) != 0 ? null : l;
        str6 = (i & 4096) != 0 ? null : str6;
        this.a = str;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = num;
        this.i = num2;
        this.j = bool;
        this.k = str5;
        this.l = l;
        this.m = str6;
    }
}
