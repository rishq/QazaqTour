package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vgt {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final int h;
    public final jet i;
    public final List j;
    public final List k;
    public final z62 l;
    public final vq10 m;
    public final j2l n;
    public final List o;
    public final List p;
    public final List q;
    public final Integer r;
    public final boolean s;
    public final String t;
    public final rrt u;

    public vgt(long j, String str, String str2, String str3, String str4, String str5, String str6, int i, jet jetVar, List list, List list2, z62 z62Var, vq10 vq10Var, j2l j2lVar, List list3, List list4, List list5, Integer num, boolean z, String str7, rrt rrtVar) {
        str6.getClass();
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        list5.getClass();
        str7.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = i;
        this.i = jetVar;
        this.j = list;
        this.k = list2;
        this.l = z62Var;
        this.m = vq10Var;
        this.n = j2lVar;
        this.o = list3;
        this.p = list4;
        this.q = list5;
        this.r = num;
        this.s = z;
        this.t = str7;
        this.u = rrtVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vgt)) {
            return false;
        }
        vgt vgtVar = (vgt) obj;
        return this.a == vgtVar.a && this.b.equals(vgtVar.b) && this.c.equals(vgtVar.c) && this.d.equals(vgtVar.d) && Intrinsics.f(this.e, vgtVar.e) && Intrinsics.f(this.f, vgtVar.f) && Intrinsics.f(this.g, vgtVar.g) && this.h == vgtVar.h && Intrinsics.f(this.i, vgtVar.i) && Intrinsics.f(this.j, vgtVar.j) && Intrinsics.f(this.k, vgtVar.k) && Intrinsics.f(this.l, vgtVar.l) && Intrinsics.f(this.m, vgtVar.m) && this.n.equals(vgtVar.n) && Intrinsics.f(this.o, vgtVar.o) && Intrinsics.f(this.p, vgtVar.p) && Intrinsics.f(this.q, vgtVar.q) && Intrinsics.f(this.r, vgtVar.r) && this.s == vgtVar.s && Intrinsics.f(this.t, vgtVar.t) && Intrinsics.f(this.u, vgtVar.u);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
        String str = this.e;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iA2 = d6e.a(this.h, fbu.a((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.g), 31);
        jet jetVar = this.i;
        int iB = fbu.b(fbu.b((iA2 + (jetVar == null ? 0 : jetVar.hashCode())) * 31, 31, this.j), 31, this.k);
        z62 z62Var = this.l;
        int iHashCode2 = (iB + (z62Var == null ? 0 : z62Var.hashCode())) * 31;
        vq10 vq10Var = this.m;
        int iB2 = fbu.b(fbu.b(fbu.b((this.n.hashCode() + ((iHashCode2 + (vq10Var == null ? 0 : vq10Var.hashCode())) * 31)) * 31, 31, this.o), 31, this.p), 31, this.q);
        Integer num = this.r;
        int iA3 = fbu.a(jg3.b((iB2 + (num == null ? 0 : num.hashCode())) * 31, 31, this.s), 31, this.t);
        rrt rrtVar = this.u;
        return iA3 + (rrtVar != null ? rrtVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "ReviewData(trailId=", ", comment=", this.b);
        rr4.B(sbS, ", commentLang=", this.c, ", commentOriginal=", this.d);
        rr4.B(sbS, ", commentHtml=", this.e, ", commentOriginalHtml=", this.f);
        sbS.append(", date=");
        sbS.append(this.g);
        sbS.append(", rating=");
        sbS.append(this.h);
        sbS.append(", reviewActivityType=");
        sbS.append(this.i);
        sbS.append(", obstacles=");
        sbS.append(this.j);
        sbS.append(", replies=");
        sbS.append(this.k);
        sbS.append(", associatedRecording=");
        sbS.append(this.l);
        sbS.append(", user=");
        sbS.append(this.m);
        sbS.append(", metadata=");
        sbS.append(this.n);
        sbS.append(", ratingReasons=");
        sbS.append(this.o);
        sbS.append(", parkingConditions=");
        sbS.append(this.p);
        sbS.append(", difficultyReasons=");
        sbS.append(this.q);
        sbS.append(", difficulty=");
        sbS.append(this.r);
        sbS.append(", isFirstReview=");
        sbS.append(this.s);
        sbS.append(", trailName=");
        sbS.append(this.t);
        sbS.append(", votes=");
        sbS.append(this.u);
        sbS.append(")");
        return sbS.toString();
    }
}
