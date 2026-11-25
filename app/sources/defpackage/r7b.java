package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r7b {
    public static final r7b m = new r7b(null, null, null, null, null, null, null, null, null, null, null, null);
    public final vie a;
    public final Double b;
    public final Double c;
    public final Double d;
    public final al0 e;
    public final List f;
    public final q7b g;
    public final Integer h;
    public final List i;
    public final Integer j;
    public final ai0 k;
    public final xh00 l;

    public r7b(vie vieVar, Double d, Double d2, Double d3, al0 al0Var, List list, q7b q7bVar, Integer num, List list2, Integer num2, ai0 ai0Var, xh00 xh00Var) {
        this.a = vieVar;
        this.b = d;
        this.c = d2;
        this.d = d3;
        this.e = al0Var;
        this.f = list;
        this.g = q7bVar;
        this.h = num;
        this.i = list2;
        this.j = num2;
        this.k = ai0Var;
        this.l = xh00Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r7b)) {
            return false;
        }
        r7b r7bVar = (r7b) obj;
        return Intrinsics.f(this.a, r7bVar.a) && Intrinsics.f(this.b, r7bVar.b) && Intrinsics.f(this.c, r7bVar.c) && Intrinsics.f(this.d, r7bVar.d) && this.e == r7bVar.e && Intrinsics.f(this.f, r7bVar.f) && Intrinsics.f(this.g, r7bVar.g) && Intrinsics.f(this.h, r7bVar.h) && Intrinsics.f(this.i, r7bVar.i) && Intrinsics.f(this.j, r7bVar.j) && this.k == r7bVar.k && this.l == r7bVar.l;
    }

    public final int hashCode() {
        vie vieVar = this.a;
        int iHashCode = (vieVar == null ? 0 : vieVar.hashCode()) * 31;
        Double d = this.b;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.c;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.d;
        int iHashCode4 = (iHashCode3 + (d3 == null ? 0 : d3.hashCode())) * 31;
        al0 al0Var = this.e;
        int iHashCode5 = (iHashCode4 + (al0Var == null ? 0 : al0Var.hashCode())) * 31;
        List list = this.f;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        q7b q7bVar = this.g;
        int iHashCode7 = (iHashCode6 + (q7bVar == null ? 0 : q7bVar.hashCode())) * 31;
        Integer num = this.h;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        List list2 = this.i;
        int iHashCode9 = (iHashCode8 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num2 = this.j;
        int iHashCode10 = (iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
        ai0 ai0Var = this.k;
        int iHashCode11 = (iHashCode10 + (ai0Var == null ? 0 : ai0Var.hashCode())) * 31;
        xh00 xh00Var = this.l;
        return iHashCode11 + (xh00Var != null ? xh00Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExploreAnalyticsContext(mapCenter=");
        sb.append(this.a);
        sb.append(", zoomLevel=");
        sb.append(this.b);
        sb.append(", pitch=");
        phd.n(sb, this.c, ", bearing=", this.d, ", baseLayer=");
        sb.append(this.e);
        sb.append(", appliedOverlays=");
        sb.append(this.f);
        sb.append(", exploreLocation=");
        sb.append(this.g);
        sb.append(", numResults=");
        sb.append(this.h);
        sb.append(", appliedFilters=");
        sb.append(this.i);
        sb.append(", numPois=");
        sb.append(this.j);
        sb.append(", exploreViewType=");
        sb.append(this.k);
        sb.append(", recommendedCardType=");
        sb.append(this.l);
        sb.append(")");
        return sb.toString();
    }
}
