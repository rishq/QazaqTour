package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vs10 {
    public final onx a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public vs10(onx onxVar, boolean z, boolean z2, boolean z3) {
        onxVar.getClass();
        this.a = onxVar;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    public final onx a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vs10)) {
            return false;
        }
        vs10 vs10Var = (vs10) obj;
        return Intrinsics.f(this.a, vs10Var.a) && this.b == vs10Var.b && this.c == vs10Var.c && this.d == vs10Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + jg3.b(jg3.b(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SubscriptionInfo(subscriptionTier=");
        sb.append(this.a);
        sb.append(", isTrialEligible=");
        sb.append(this.b);
        sb.append(", isPlusToPeakDiscountEligible=");
        return rr4.m(", canPurchaseNewSubscription=", ")", sb, this.c, this.d);
    }
}
