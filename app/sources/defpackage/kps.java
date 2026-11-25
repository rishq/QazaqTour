package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kps {
    public final mx0 a;
    public final mps b;
    public final lps c;
    public final String d;

    public kps(mx0 mx0Var, mps mpsVar, lps lpsVar, String str) {
        mpsVar.getClass();
        this.a = mx0Var;
        this.b = mpsVar;
        this.c = lpsVar;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kps)) {
            return false;
        }
        kps kpsVar = (kps) obj;
        return this.a == kpsVar.a && this.b == kpsVar.b && this.c.equals(kpsVar.c) && Intrinsics.f(this.d, kpsVar.d);
    }

    public final int hashCode() {
        mx0 mx0Var = this.a;
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + ((mx0Var == null ? 0 : mx0Var.hashCode()) * 31)) * 31)) * 31;
        String str = this.d;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "OfferContext(analyticsTrigger=" + this.a + ", purchaseFlowContext=" + this.b + ", pricingInfo=" + this.c + ", campaignId=" + this.d + ")";
    }
}
