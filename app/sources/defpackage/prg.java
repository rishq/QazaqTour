package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class prg implements yrg {
    public final String a;
    public final String b;
    public final String c;
    public final tfg d;
    public final xrg e;
    public final lrg f;
    public final zqg g;
    public final boolean h;
    public final boolean i;
    public final String j;
    public final zog k;
    public final String l;
    public final String m;
    public final frg n;
    public final srg o;
    public final irg p;

    public prg(String str, String str2, String str3, tfg tfgVar, xrg xrgVar, lrg lrgVar, zqg zqgVar, boolean z, boolean z2, String str4, zog zogVar, String str5, String str6, frg frgVar, srg srgVar, irg irgVar) {
        xrgVar.getClass();
        lrgVar.getClass();
        zqgVar.getClass();
        frgVar.getClass();
        srgVar.getClass();
        irgVar.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = tfgVar;
        this.e = xrgVar;
        this.f = lrgVar;
        this.g = zqgVar;
        this.h = z;
        this.i = z2;
        this.j = str4;
        this.k = zogVar;
        this.l = str5;
        this.m = str6;
        this.n = frgVar;
        this.o = srgVar;
        this.p = irgVar;
    }

    public static prg a(prg prgVar, tfg tfgVar, xrg xrgVar, lrg lrgVar, zqg zqgVar, boolean z, boolean z2, frg frgVar, srg srgVar, irg irgVar, int i) {
        String str = prgVar.a;
        String str2 = prgVar.b;
        String str3 = prgVar.c;
        tfg tfgVar2 = (i & 8) != 0 ? prgVar.d : tfgVar;
        xrg xrgVar2 = (i & 16) != 0 ? prgVar.e : xrgVar;
        lrg lrgVar2 = (i & 32) != 0 ? prgVar.f : lrgVar;
        zqg zqgVar2 = (i & 64) != 0 ? prgVar.g : zqgVar;
        boolean z3 = (i & 128) != 0 ? prgVar.h : z;
        boolean z4 = (i & 256) != 0 ? prgVar.i : z2;
        String str4 = prgVar.j;
        tfg tfgVar3 = tfgVar2;
        xrg xrgVar3 = xrgVar2;
        lrg lrgVar3 = lrgVar2;
        zqg zqgVar3 = zqgVar2;
        boolean z5 = z3;
        boolean z6 = z4;
        zog zogVar = prgVar.k;
        String str5 = prgVar.l;
        String str6 = prgVar.m;
        frg frgVar2 = (i & 8192) != 0 ? prgVar.n : frgVar;
        srg srgVar2 = (i & 16384) != 0 ? prgVar.o : srgVar;
        irg irgVar2 = (i & 32768) != 0 ? prgVar.p : irgVar;
        prgVar.getClass();
        xrgVar3.getClass();
        lrgVar3.getClass();
        zqgVar3.getClass();
        frgVar2.getClass();
        srgVar2.getClass();
        irgVar2.getClass();
        return new prg(str, str2, str3, tfgVar3, xrgVar3, lrgVar3, zqgVar3, z5, z6, str4, zogVar, str5, str6, frgVar2, srgVar2, irgVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof prg)) {
            return false;
        }
        prg prgVar = (prg) obj;
        return Intrinsics.f(this.a, prgVar.a) && Intrinsics.f(this.b, prgVar.b) && Intrinsics.f(this.c, prgVar.c) && this.d.equals(prgVar.d) && Intrinsics.f(this.e, prgVar.e) && Intrinsics.f(this.f, prgVar.f) && Intrinsics.f(this.g, prgVar.g) && this.h == prgVar.h && this.i == prgVar.i && Intrinsics.f(this.j, prgVar.j) && Intrinsics.f(this.k, prgVar.k) && Intrinsics.f(this.l, prgVar.l) && Intrinsics.f(this.m, prgVar.m) && Intrinsics.f(this.n, prgVar.n) && Intrinsics.f(this.o, prgVar.o) && Intrinsics.f(this.p, prgVar.p);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iB = jg3.b(jg3.b((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + fbu.b((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.d.b)) * 31)) * 31)) * 31, 31, this.h), 31, this.i);
        String str4 = this.j;
        int iHashCode3 = (iB + (str4 == null ? 0 : str4.hashCode())) * 31;
        zog zogVar = this.k;
        int iHashCode4 = (iHashCode3 + (zogVar == null ? 0 : zogVar.hashCode())) * 31;
        String str5 = this.l;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.m;
        return this.p.hashCode() + ((this.o.hashCode() + ((this.n.hashCode() + ((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Ready(heroImageUrl=", this.a, ", heroBadgeUrl=", this.b, ", heroVideoUrl=");
        sbW.append(this.c);
        sbW.append(", sections=");
        sbW.append(this.d);
        sbW.append(", toast=");
        sbW.append(this.e);
        sbW.append(", dialogViewState=");
        sbW.append(this.f);
        sbW.append(", bottomCtaViewState=");
        sbW.append(this.g);
        sbW.append(", isCopyButtonLoading=");
        sbW.append(this.h);
        sbW.append(", isPageLoading=");
        jg3.n(", shareUrl=", this.j, ", eventProperties=", sbW, this.i);
        sbW.append(this.k);
        sbW.append(", title=");
        sbW.append(this.l);
        sbW.append(", moreInfoHtml=");
        sbW.append(this.m);
        sbW.append(", bottomSheetViewState=");
        sbW.append(this.n);
        sbW.append(", statusBadgeState=");
        sbW.append(this.o);
        sbW.append(", challengeViewState=");
        sbW.append(this.p);
        sbW.append(")");
        return sbW.toString();
    }
}
