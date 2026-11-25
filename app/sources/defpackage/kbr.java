package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kbr {
    public final String A;
    public final Long B;
    public final String C;
    public final String D;
    public final int E;
    public final int F;
    public final String G;
    public final int H;
    public final long I;
    public final long J;
    public final ArrayList K;
    public final String a;
    public final long b;
    public final int c;
    public final String d;
    public final String e;
    public final boolean f;
    public final String g;
    public final int h;
    public final List i;
    public final String j;
    public final int k;
    public final int l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final String q;
    public final List r;
    public final List s;
    public final boolean t;
    public final String u;
    public final int v;
    public final int w;
    public final String x;
    public final boolean y;
    public final int z;

    public kbr(String str, long j, int i, String str2, String str3, boolean z, String str4, int i2, List list, String str5, int i3, int i4, boolean z2, boolean z3, boolean z4, boolean z5, String str6, List list2, List list3, boolean z6, String str7, int i5, int i6, String str8, boolean z7, int i7, String str9, Long l, String str10, String str11, int i8, int i9, String str12, int i10, long j2, long j3, ArrayList arrayList) {
        list.getClass();
        str6.getClass();
        list2.getClass();
        list3.getClass();
        this.a = str;
        this.b = j;
        this.c = i;
        this.d = str2;
        this.e = str3;
        this.f = z;
        this.g = str4;
        this.h = i2;
        this.i = list;
        this.j = str5;
        this.k = i3;
        this.l = i4;
        this.m = z2;
        this.n = z3;
        this.o = z4;
        this.p = z5;
        this.q = str6;
        this.r = list2;
        this.s = list3;
        this.t = z6;
        this.u = str7;
        this.v = i5;
        this.w = i6;
        this.x = str8;
        this.y = z7;
        this.z = i7;
        this.A = str9;
        this.B = l;
        this.C = str10;
        this.D = str11;
        this.E = i8;
        this.F = i9;
        this.G = str12;
        this.H = i10;
        this.I = j2;
        this.J = j3;
        this.K = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kbr)) {
            return false;
        }
        kbr kbrVar = (kbr) obj;
        return this.a.equals(kbrVar.a) && this.b == kbrVar.b && this.c == kbrVar.c && this.d.equals(kbrVar.d) && this.e.equals(kbrVar.e) && this.f == kbrVar.f && this.g.equals(kbrVar.g) && this.h == kbrVar.h && Intrinsics.f(this.i, kbrVar.i) && this.j.equals(kbrVar.j) && this.k == kbrVar.k && this.l == kbrVar.l && this.m == kbrVar.m && this.n == kbrVar.n && this.o == kbrVar.o && this.p == kbrVar.p && Intrinsics.f(this.q, kbrVar.q) && Intrinsics.f(this.r, kbrVar.r) && Intrinsics.f(this.s, kbrVar.s) && this.t == kbrVar.t && this.u.equals(kbrVar.u) && this.v == kbrVar.v && this.w == kbrVar.w && this.x.equals(kbrVar.x) && this.y == kbrVar.y && this.z == kbrVar.z && this.A.equals(kbrVar.A) && Intrinsics.f(this.B, kbrVar.B) && Intrinsics.f(this.C, kbrVar.C) && this.D.equals(kbrVar.D) && this.E == kbrVar.E && this.F == kbrVar.F && this.G.equals(kbrVar.G) && this.H == kbrVar.H && this.I == kbrVar.I && this.J == kbrVar.J && this.K.equals(kbrVar.K);
    }

    public final int hashCode() {
        int iA = fbu.a(d6e.a(this.z, jg3.b(fbu.a(d6e.a(this.w, d6e.a(this.v, fbu.a(jg3.b(fbu.b(fbu.b(fbu.a(jg3.b(jg3.b(jg3.b(jg3.b(d6e.a(this.l, d6e.a(this.k, fbu.a(fbu.b(d6e.a(this.h, fbu.a(jg3.b(fbu.a(fbu.a(d6e.a(this.c, u.b(this.a.hashCode() * 31, 31, this.b), 31), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31), 31, this.i), 31, this.j), 31), 31), 31, this.m), 31, this.n), 31, this.o), 31, this.p), 31, this.q), 31, this.r), 31, this.s), 31, this.t), 31, this.u), 31), 31), 31, this.x), 31, this.y), 31), 31, this.A);
        Long l = this.B;
        int iHashCode = (iA + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.C;
        return this.K.hashCode() + u.b(u.b(d6e.a(this.H, fbu.a(d6e.a(this.F, d6e.a(this.E, fbu.a((iHashCode + (str != null ? str.hashCode() : 0)) * 31, 31, this.D), 31), 31), 31, this.G), 31), 31, this.I), 31, this.J);
    }

    public final String toString() {
        StringBuilder sbT = u.t(this.b, "User(city=", this.a, ", cityId=");
        sbT.append(", completed=");
        sbT.append(this.c);
        sbT.append(", country=");
        sbT.append(this.d);
        sbT.append(", createdDate=");
        sbT.append(this.e);
        sbT.append(", displaySpeed=");
        sbT.append(this.f);
        sbT.append(", email=");
        sbT.append(this.g);
        sbT.append(", favorites=");
        sbT.append(this.h);
        sbT.append(", featureAudiences=");
        sbT.append(this.i);
        sbT.append(", firstName=");
        sbT.append(this.j);
        fbu.r(this.k, this.l, ", followers=", ", following=", sbT);
        hza.k(", isPremium=", ", isTrialEligible=", sbT, this.m, this.n);
        hza.k(", isPlusToPeakDiscountEligible=", ", canPurchaseNewSubscription=", sbT, this.o, this.p);
        sbT.append(", subscriptionTier=");
        sbT.append(this.q);
        sbT.append(", featureEntitlements=");
        sbT.append(this.r);
        sbT.append(", serverPreviewableFeatures=");
        sbT.append(this.s);
        sbT.append(", isUnsubscribed=");
        sbT.append(this.t);
        sbT.append(", lastName=");
        sbT.append(this.u);
        sbT.append(", lists=");
        sbT.append(this.v);
        sbT.append(", maps=");
        sbT.append(this.w);
        sbT.append(", marketingLanguage=");
        sbT.append(this.x);
        sbT.append(", metric=");
        sbT.append(this.y);
        sbT.append(", photos=");
        sbT.append(this.z);
        sbT.append(", referralCode=");
        sbT.append(this.A);
        sbT.append(", reiMemberId=");
        sbT.append(this.B);
        rr4.B(sbT, ", phoneNumber=", this.C, ", region=", this.D);
        fbu.r(this.E, this.F, ", reputation=", ", reviews=", sbT);
        sbT.append(", slug=");
        sbT.append(this.G);
        sbT.append(", tracks=");
        sbT.append(this.H);
        u.B(this.I, ", userLocalId=", ", userRemoteId=", sbT);
        sbT.append(this.J);
        sbT.append(", deviceIntegrations=");
        sbT.append(this.K);
        sbT.append(")");
        return sbT.toString();
    }
}
