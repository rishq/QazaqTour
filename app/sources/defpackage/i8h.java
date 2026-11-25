package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i8h {
    public final qa8 a;
    public final na8 b;
    public final k8h c;
    public final oa8 d;
    public final List e;
    public final ya8 f;
    public final List g;
    public final List h;
    public final ma8 i;
    public final la8 j;
    public final ta8 k;
    public final va8 l;
    public final wa8 m;
    public final za8 n;
    public final ab8 o;
    public final List p;

    public i8h(qa8 qa8Var, na8 na8Var, k8h k8hVar, oa8 oa8Var, List list, ya8 ya8Var, List list2, List list3, ma8 ma8Var, la8 la8Var, ta8 ta8Var, va8 va8Var, wa8 wa8Var, za8 za8Var, ab8 ab8Var, List list4) {
        this.a = qa8Var;
        this.b = na8Var;
        this.c = k8hVar;
        this.d = oa8Var;
        this.e = list;
        this.f = ya8Var;
        this.g = list2;
        this.h = list3;
        this.i = ma8Var;
        this.j = la8Var;
        this.k = ta8Var;
        this.l = va8Var;
        this.m = wa8Var;
        this.n = za8Var;
        this.o = ab8Var;
        this.p = list4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i8h)) {
            return false;
        }
        i8h i8hVar = (i8h) obj;
        return this.a.equals(i8hVar.a) && Intrinsics.f(this.b, i8hVar.b) && Intrinsics.f(this.c, i8hVar.c) && Intrinsics.f(this.d, i8hVar.d) && this.e.equals(i8hVar.e) && Intrinsics.f(this.f, i8hVar.f) && this.g.equals(i8hVar.g) && this.h.equals(i8hVar.h) && this.i.equals(i8hVar.i) && Intrinsics.f(this.j, i8hVar.j) && Intrinsics.f(this.k, i8hVar.k) && Intrinsics.f(this.l, i8hVar.l) && Intrinsics.f(this.m, i8hVar.m) && Intrinsics.f(this.n, i8hVar.n) && Intrinsics.f(this.o, i8hVar.o) && this.p.equals(i8hVar.p);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        na8 na8Var = this.b;
        int iHashCode2 = (iHashCode + (na8Var == null ? 0 : na8Var.hashCode())) * 31;
        k8h k8hVar = this.c;
        int iHashCode3 = (iHashCode2 + (k8hVar == null ? 0 : k8hVar.hashCode())) * 31;
        oa8 oa8Var = this.d;
        int iB = fbu.b((iHashCode3 + (oa8Var == null ? 0 : oa8Var.hashCode())) * 31, 31, this.e);
        ya8 ya8Var = this.f;
        int iHashCode4 = (this.i.hashCode() + fbu.b(fbu.b((iB + (ya8Var == null ? 0 : ya8Var.hashCode())) * 31, 31, this.g), 31, this.h)) * 31;
        la8 la8Var = this.j;
        int iHashCode5 = (iHashCode4 + (la8Var == null ? 0 : la8Var.hashCode())) * 31;
        ta8 ta8Var = this.k;
        int iHashCode6 = (iHashCode5 + (ta8Var == null ? 0 : ta8Var.hashCode())) * 31;
        va8 va8Var = this.l;
        int iHashCode7 = (iHashCode6 + (va8Var == null ? 0 : va8Var.hashCode())) * 31;
        wa8 wa8Var = this.m;
        int iHashCode8 = (iHashCode7 + (wa8Var == null ? 0 : wa8Var.hashCode())) * 31;
        za8 za8Var = this.n;
        int iHashCode9 = (iHashCode8 + (za8Var == null ? 0 : za8Var.hashCode())) * 31;
        ab8 ab8Var = this.o;
        return this.p.hashCode() + ((iHashCode9 + (ab8Var != null ? ab8Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JoinModelTrail(trail=");
        sb.append(this.a);
        sb.append(", expiration=");
        sb.append(this.b);
        sb.append(", trailArea=");
        sb.append(this.c);
        sb.append(", profilePhoto=");
        sb.append(this.d);
        sb.append(", tags=");
        sb.append(this.e);
        sb.append(", trailRatingBreakdown=");
        sb.append(this.f);
        sb.append(", photos=");
        rr4.C(sb, this.g, ", reviewIdEntities=", this.h, ", coordinates=");
        sb.append(this.i);
        sb.append(", address=");
        sb.append(this.j);
        sb.append(", counts=");
        sb.append(this.k);
        sb.append(", extendedInfo=");
        sb.append(this.l);
        sb.append(", metadata=");
        sb.append(this.m);
        sb.append(", defaultActivityStats=");
        sb.append(this.n);
        sb.append(", geoStats=");
        sb.append(this.o);
        sb.append(", alerts=");
        sb.append(this.p);
        sb.append(")");
        return sb.toString();
    }
}
