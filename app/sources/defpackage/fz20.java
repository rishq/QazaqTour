package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fz20 implements gz20 {
    public final g47 a;
    public final pp5 b;
    public final ip5 c;
    public final eq5 d;
    public final tfg e;
    public final o48 f;
    public final srx g;
    public final vws h;
    public final uws i;
    public final cpy j;
    public final ez20 k;

    public fz20(g47 g47Var, pp5 pp5Var, ip5 ip5Var, eq5 eq5Var, tfg tfgVar, o48 o48Var, srx srxVar, vws vwsVar, uws uwsVar, apy apyVar, ez20 ez20Var) {
        this.a = g47Var;
        this.b = pp5Var;
        this.c = ip5Var;
        this.d = eq5Var;
        this.e = tfgVar;
        this.f = o48Var;
        this.g = srxVar;
        this.h = vwsVar;
        this.i = uwsVar;
        this.j = apyVar;
        this.k = ez20Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fz20)) {
            return false;
        }
        fz20 fz20Var = (fz20) obj;
        return this.a == fz20Var.a && this.b.equals(fz20Var.b) && this.c.equals(fz20Var.c) && this.d.equals(fz20Var.d) && this.e.equals(fz20Var.e) && Intrinsics.f(this.f, fz20Var.f) && Intrinsics.f(this.g, fz20Var.g) && Intrinsics.f(this.h, fz20Var.h) && Intrinsics.f(this.i, fz20Var.i) && Intrinsics.f(this.j, fz20Var.j) && Intrinsics.f(this.k, fz20Var.k);
    }

    public final int hashCode() {
        g47 g47Var = this.a;
        int iB = fbu.b((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + ((g47Var == null ? 0 : g47Var.hashCode()) * 31)) * 31)) * 31)) * 31, 31, this.e.b);
        o48 o48Var = this.f;
        int iHashCode = (iB + (o48Var == null ? 0 : o48Var.hashCode())) * 31;
        srx srxVar = this.g;
        int iHashCode2 = (iHashCode + (srxVar == null ? 0 : srxVar.hashCode())) * 31;
        vws vwsVar = this.h;
        int iHashCode3 = (iHashCode2 + (vwsVar == null ? 0 : vwsVar.hashCode())) * 31;
        uws uwsVar = this.i;
        int iHashCode4 = (iHashCode3 + (uwsVar == null ? 0 : uwsVar.hashCode())) * 31;
        cpy cpyVar = this.j;
        int iHashCode5 = (iHashCode4 + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31;
        ez20 ez20Var = this.k;
        return iHashCode5 + (ez20Var != null ? ez20Var.hashCode() : 0);
    }

    public final String toString() {
        return "Ready(currentSheet=" + this.a + ", conditionsHeaderViewState=" + this.b + ", conditionsGraphViewState=" + this.c + ", conditionsParametersViewState=" + this.d + ", dailyOverlayDetailsCardViewStateList=" + this.e + ", dailyOverlayAqiViewState=" + this.f + ", sunAndMoonViewState=" + this.g + ", relatedReviewsViewState=" + this.h + ", relatedReview=" + this.i + ", alertMessage=" + this.j + ", sourceAndTimeStamp=" + this.k + ")";
    }
}
