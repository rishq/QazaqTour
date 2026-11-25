package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class owb extends pwb {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final Double f;
    public final Double g;
    public final g600 h;
    public final Integer i;
    public final Double j;
    public final ppx k;

    public owb(String str, String str2, String str3, String str4, String str5, Double d, Double d2, g600 g600Var, Integer num, Double d3, ppx ppxVar) {
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = d;
        this.g = d2;
        this.h = g600Var;
        this.i = num;
        this.j = d3;
        this.k = ppxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof owb)) {
            return false;
        }
        owb owbVar = (owb) obj;
        return this.a.equals(owbVar.a) && Intrinsics.f(this.b, owbVar.b) && Intrinsics.f(this.c, owbVar.c) && Intrinsics.f(this.d, owbVar.d) && Intrinsics.f(this.e, owbVar.e) && Intrinsics.f(this.f, owbVar.f) && Intrinsics.f(this.g, owbVar.g) && this.h == owbVar.h && Intrinsics.f(this.i, owbVar.i) && Intrinsics.f(this.j, owbVar.j) && this.k.equals(owbVar.k);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d = this.f;
        int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.g;
        int iHashCode4 = (iHashCode3 + (d2 == null ? 0 : d2.hashCode())) * 31;
        g600 g600Var = this.h;
        int iHashCode5 = (iHashCode4 + (g600Var == null ? 0 : g600Var.hashCode())) * 31;
        Integer num = this.i;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Double d3 = this.j;
        return this.k.hashCode() + ((iHashCode6 + (d3 != null ? d3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Trail(objectId=", this.a, ", name=", this.b, ", highlightedName=");
        rr4.B(sbW, this.c, ", typeLabel=", this.d, ", locationLabel=");
        phd.o(sbW, this.e, ", length=", this.f, ", avgRating=");
        sbW.append(this.g);
        sbW.append(", difficulty=");
        sbW.append(this.h);
        sbW.append(", numReviews=");
        sbW.append(this.i);
        sbW.append(", durationMinutes=");
        sbW.append(this.j);
        sbW.append(", locationInfo=");
        sbW.append(this.k);
        sbW.append(")");
        return sbW.toString();
    }
}
