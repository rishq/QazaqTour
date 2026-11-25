package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class v3v {
    public final String a;
    public final Double b;
    public final g600 c;
    public final Integer d;
    public final Boolean e;
    public final lb10 f;
    public final wu9 g;

    public v3v(String str, Double d, g600 g600Var, Integer num, Boolean bool, lb10 lb10Var, wu9 wu9Var) {
        this.a = str;
        this.b = d;
        this.c = g600Var;
        this.d = num;
        this.e = bool;
        this.f = lb10Var;
        this.g = wu9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v3v)) {
            return false;
        }
        v3v v3vVar = (v3v) obj;
        return Intrinsics.f(this.a, v3vVar.a) && Intrinsics.f(this.b, v3vVar.b) && this.c == v3vVar.c && Intrinsics.f(this.d, v3vVar.d) && Intrinsics.f(this.e, v3vVar.e) && Intrinsics.f(this.f, v3vVar.f) && Intrinsics.f(this.g, v3vVar.g);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Double d = this.b;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        g600 g600Var = this.c;
        int iHashCode3 = (iHashCode2 + (g600Var == null ? 0 : g600Var.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.e;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        lb10 lb10Var = this.f;
        int iHashCode6 = (iHashCode5 + (lb10Var == null ? 0 : lb10Var.hashCode())) * 31;
        wu9 wu9Var = this.g;
        return iHashCode6 + (wu9Var != null ? Long.hashCode(wu9Var.b) : 0);
    }

    public final String toString() {
        return "SearchItemTrailReviewModel(areaName=" + this.a + ", avgRating=" + this.b + ", difficulty=" + this.c + ", numReviews=" + this.d + ", isMetric=" + this.e + ", distance=" + this.f + ", duration=" + this.g + ")";
    }

    public /* synthetic */ v3v(String str, Double d, g600 g600Var, Integer num, lb10 lb10Var, wu9 wu9Var) {
        this(str, d, g600Var, num, Boolean.FALSE, lb10Var, wu9Var);
    }
}
