package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class epb {
    public final String a;
    public final Double b;
    public final String c;
    public final Integer d;
    public final lb10 e;
    public final wu9 f;

    public epb(String str, Double d, String str2, Integer num, lb10 lb10Var, wu9 wu9Var) {
        this.a = str;
        this.b = d;
        this.c = str2;
        this.d = num;
        this.e = lb10Var;
        this.f = wu9Var;
    }

    public final String a() {
        return this.a;
    }

    public final Double b() {
        return this.b;
    }

    public final String c() {
        return this.c;
    }

    public final lb10 d() {
        return this.e;
    }

    public final wu9 e() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof epb)) {
            return false;
        }
        epb epbVar = (epb) obj;
        return Intrinsics.f(this.a, epbVar.a) && Intrinsics.f(this.b, epbVar.b) && Intrinsics.f(this.c, epbVar.c) && Intrinsics.f(this.d, epbVar.d) && Intrinsics.f(this.e, epbVar.e) && Intrinsics.f(this.f, epbVar.f);
    }

    public final Integer f() {
        return this.d;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Double d = this.b;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        lb10 lb10Var = this.e;
        int iHashCode5 = (iHashCode4 + (lb10Var == null ? 0 : lb10Var.hashCode())) * 31;
        wu9 wu9Var = this.f;
        return iHashCode5 + (wu9Var != null ? Long.hashCode(wu9Var.b) : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExploreSearchReviewItem(areaName=");
        sb.append(this.a);
        sb.append(", avgRating=");
        sb.append(this.b);
        sb.append(", difficulty=");
        h18.u(sb, this.c, ", numReviews=", this.d, ", distance=");
        sb.append(this.e);
        sb.append(", duration=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
