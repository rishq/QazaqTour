package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lrr {
    public final j920 a;
    public final boolean b;
    public final y20 c;
    public final boolean d;
    public final boolean e;
    public final String f;
    public final String g;
    public final irr h;

    public lrr(j920 j920Var, boolean z, y20 y20Var, boolean z2, boolean z3, String str, String str2, irr irrVar) {
        irrVar.getClass();
        this.a = j920Var;
        this.b = z;
        this.c = y20Var;
        this.d = z2;
        this.e = z3;
        this.f = str;
        this.g = str2;
        this.h = irrVar;
    }

    public static lrr a(lrr lrrVar, j920 j920Var, boolean z, y20 y20Var, boolean z2, boolean z3, String str, String str2, irr irrVar, int i) {
        if ((i & 1) != 0) {
            j920Var = lrrVar.a;
        }
        j920 j920Var2 = j920Var;
        if ((i & 2) != 0) {
            z = lrrVar.b;
        }
        boolean z4 = z;
        if ((i & 4) != 0) {
            y20Var = lrrVar.c;
        }
        y20 y20Var2 = y20Var;
        if ((i & 8) != 0) {
            z2 = lrrVar.d;
        }
        boolean z5 = z2;
        if ((i & 16) != 0) {
            z3 = lrrVar.e;
        }
        boolean z6 = z3;
        if ((i & 32) != 0) {
            str = lrrVar.f;
        }
        String str3 = str;
        String str4 = (i & 64) != 0 ? lrrVar.g : str2;
        irr irrVar2 = (i & 128) != 0 ? lrrVar.h : irrVar;
        lrrVar.getClass();
        irrVar2.getClass();
        return new lrr(j920Var2, z4, y20Var2, z5, z6, str3, str4, irrVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lrr)) {
            return false;
        }
        lrr lrrVar = (lrr) obj;
        return Intrinsics.f(this.a, lrrVar.a) && this.b == lrrVar.b && Intrinsics.f(this.c, lrrVar.c) && this.d == lrrVar.d && this.e == lrrVar.e && Intrinsics.f(this.f, lrrVar.f) && Intrinsics.f(this.g, lrrVar.g) && this.h == lrrVar.h;
    }

    public final int hashCode() {
        j920 j920Var = this.a;
        int iB = jg3.b((j920Var == null ? 0 : j920Var.hashCode()) * 31, 31, this.b);
        y20 y20Var = this.c;
        int iB2 = jg3.b(jg3.b((iB + (y20Var == null ? 0 : y20Var.hashCode())) * 31, 31, this.d), 31, this.e);
        String str = this.f;
        int iHashCode = (iB2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        return this.h.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PurchaseSandboxViewState(currentUserSubscription=");
        sb.append(this.a);
        sb.append(", isCurrentUserSubscriptionLoading=");
        sb.append(this.b);
        sb.append(", loadedOffer=");
        sb.append(this.c);
        sb.append(", isOfferLoading=");
        sb.append(this.d);
        sb.append(", isPurchaseOutcomeLoading=");
        jg3.n(", errorText=", this.f, ", successText=", sb, this.e);
        sb.append(this.g);
        sb.append(", selectedPurchaseType=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }
}
