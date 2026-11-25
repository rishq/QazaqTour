package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xqr {
    public final nnx a;
    public final jk4 b;

    public xqr(nnx nnxVar, jk4 jk4Var) {
        this.a = nnxVar;
        this.b = jk4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xqr)) {
            return false;
        }
        xqr xqrVar = (xqr) obj;
        return Intrinsics.f(this.a, xqrVar.a) && this.b.equals(xqrVar.b);
    }

    public final int hashCode() {
        nnx nnxVar = this.a;
        return this.b.hashCode() + ((nnxVar == null ? 0 : nnxVar.hashCode()) * 31);
    }

    public final String toString() {
        return "PurchaseFlowState(targetTier=" + this.a + ", subscriptionChangeContext=" + this.b + ")";
    }
}
