package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class omx implements p73 {
    public final ceq b;
    public final ae9 c;
    public final boolean d;
    public final xqr e;
    public final boolean f;
    public final boolean g;
    public final ybc h;
    public final boolean i;
    public final sct j;

    public /* synthetic */ omx(ceq ceqVar, ybc ybcVar, sct sctVar, int i) {
        this(ceqVar, null, false, null, false, false, (i & 64) != 0 ? null : ybcVar, false, (i & 256) != 0 ? null : sctVar);
    }

    public static omx c(omx omxVar, ceq ceqVar, ae9 ae9Var, boolean z, xqr xqrVar, boolean z2, boolean z3, ybc ybcVar, boolean z4, sct sctVar, int i) {
        if ((i & 1) != 0) {
            ceqVar = omxVar.b;
        }
        ceq ceqVar2 = ceqVar;
        if ((i & 2) != 0) {
            ae9Var = omxVar.c;
        }
        ae9 ae9Var2 = ae9Var;
        if ((i & 4) != 0) {
            z = omxVar.d;
        }
        boolean z5 = z;
        if ((i & 8) != 0) {
            xqrVar = omxVar.e;
        }
        xqr xqrVar2 = xqrVar;
        if ((i & 16) != 0) {
            z2 = omxVar.f;
        }
        boolean z6 = z2;
        boolean z7 = (i & 32) != 0 ? omxVar.g : z3;
        ybc ybcVar2 = (i & 64) != 0 ? omxVar.h : ybcVar;
        boolean z8 = (i & 128) != 0 ? omxVar.i : z4;
        sct sctVar2 = (i & 256) != 0 ? omxVar.j : sctVar;
        omxVar.getClass();
        ceqVar2.getClass();
        return new omx(ceqVar2, ae9Var2, z5, xqrVar2, z6, z7, ybcVar2, z8, sctVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof omx)) {
            return false;
        }
        omx omxVar = (omx) obj;
        return Intrinsics.f(this.b, omxVar.b) && Intrinsics.f(this.c, omxVar.c) && this.d == omxVar.d && Intrinsics.f(this.e, omxVar.e) && this.f == omxVar.f && this.g == omxVar.g && Intrinsics.f(this.h, omxVar.h) && this.i == omxVar.i && Intrinsics.f(this.j, omxVar.j);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        ae9 ae9Var = this.c;
        int iB = jg3.b((iHashCode + (ae9Var == null ? 0 : ae9Var.hashCode())) * 31, 31, this.d);
        xqr xqrVar = this.e;
        int iB2 = jg3.b(jg3.b((iB + (xqrVar == null ? 0 : xqrVar.hashCode())) * 31, 31, this.f), 31, this.g);
        ybc ybcVar = this.h;
        int iB3 = jg3.b((iB2 + (ybcVar == null ? 0 : ybcVar.hashCode())) * 31, 31, this.i);
        sct sctVar = this.j;
        return iB3 + (sctVar != null ? sctVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SubscriptionManagementViewState(planCardState=");
        sb.append(this.b);
        sb.append(", dialogState=");
        sb.append(this.c);
        sb.append(", showErrorToast=");
        sb.append(this.d);
        sb.append(", purchaseFlowState=");
        sb.append(this.e);
        sb.append(", disableClicks=");
        cy3.r(", isPullToRefreshActive=", ", featureBenefitsBanner=", sb, this.f, this.g);
        sb.append(this.h);
        sb.append(", featureBenefitsOpened=");
        sb.append(this.i);
        sb.append(", retentionClaimedDialog=");
        sb.append(this.j);
        sb.append(")");
        return sb.toString();
    }

    public omx(ceq ceqVar, ae9 ae9Var, boolean z, xqr xqrVar, boolean z2, boolean z3, ybc ybcVar, boolean z4, sct sctVar) {
        this.b = ceqVar;
        this.c = ae9Var;
        this.d = z;
        this.e = xqrVar;
        this.f = z2;
        this.g = z3;
        this.h = ybcVar;
        this.i = z4;
        this.j = sctVar;
    }
}
