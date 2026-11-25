package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fwx {
    public final String a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public final String e;
    public final boolean f;
    public final String g;
    public final String h;
    public final String i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final Integer n;
    public final Integer o;
    public final int p;
    public final int q;
    public final int r;
    public final String s;
    public final String t;

    public fwx(String str, long j, boolean z, boolean z2, String str2, boolean z3, String str3, String str4, String str5, int i, int i2, int i3, int i4, Integer num, Integer num2, int i5, int i6, int i7, String str6, String str7) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str6.getClass();
        str7.getClass();
        this.a = str;
        this.b = j;
        this.c = z;
        this.d = z2;
        this.e = str2;
        this.f = z3;
        this.g = str3;
        this.h = str4;
        this.i = str5;
        this.j = i;
        this.k = i2;
        this.l = i3;
        this.m = i4;
        this.n = num;
        this.o = num2;
        this.p = i5;
        this.q = i6;
        this.r = i7;
        this.s = str6;
        this.t = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fwx)) {
            return false;
        }
        fwx fwxVar = (fwx) obj;
        return Intrinsics.f(this.a, fwxVar.a) && this.b == fwxVar.b && this.c == fwxVar.c && this.d == fwxVar.d && Intrinsics.f(this.e, fwxVar.e) && this.f == fwxVar.f && Intrinsics.f(this.g, fwxVar.g) && Intrinsics.f(this.h, fwxVar.h) && Intrinsics.f(this.i, fwxVar.i) && this.j == fwxVar.j && this.k == fwxVar.k && this.l == fwxVar.l && this.m == fwxVar.m && Intrinsics.f(this.n, fwxVar.n) && Intrinsics.f(this.o, fwxVar.o) && this.p == fwxVar.p && this.q == fwxVar.q && this.r == fwxVar.r && Intrinsics.f(this.s, fwxVar.s) && Intrinsics.f(this.t, fwxVar.t);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(jg3.b(fbu.a(jg3.b(jg3.b(u.b(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h);
        String str = this.i;
        int iA2 = d6e.a(this.m, d6e.a(this.l, d6e.a(this.k, d6e.a(this.j, (iA + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31), 31);
        Integer num = this.n;
        int iHashCode = (iA2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.o;
        return this.t.hashCode() + fbu.a(d6e.a(this.r, d6e.a(this.q, d6e.a(this.p, (iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31, 31), 31), 31), 31, this.s);
    }

    public final String toString() {
        StringBuilder sbT = u.t(this.b, "SurveyUserEngagementInfo(email=", this.a, ", userRemoteId=");
        hza.k(", isMetric=", ", isPlus=", sbT, this.c, this.d);
        sbT.append(", subscriptionTier=");
        sbT.append(this.e);
        sbT.append(", isSubscribedToEmails=");
        sbT.append(this.f);
        rr4.B(sbT, ", firstName=", this.g, ", lastName=", this.h);
        sbT.append(", slug=");
        sbT.append(this.i);
        sbT.append(", reviewCount=");
        sbT.append(this.j);
        fbu.r(this.k, this.l, ", photoCount=", ", recordingCount=", sbT);
        sbT.append(", favoriteCount=");
        sbT.append(this.m);
        sbT.append(", followingCount=");
        sbT.append(this.n);
        sbT.append(", followerCount=");
        sbT.append(this.o);
        sbT.append(", listCount=");
        sbT.append(this.p);
        fbu.r(this.q, this.r, ", completedCount=", ", mapCount=", sbT);
        rr4.B(sbT, ", countryCode=", this.s, ", signupDate=", this.t);
        sbT.append(")");
        return sbT.toString();
    }
}
