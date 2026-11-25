package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f9t {
    public final nnx a;
    public final onx b;
    public final smx c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public f9t(nnx nnxVar, onx onxVar, smx smxVar, boolean z, boolean z2, boolean z3) {
        nnxVar.getClass();
        this.a = nnxVar;
        this.b = onxVar;
        this.c = smxVar;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f9t)) {
            return false;
        }
        f9t f9tVar = (f9t) obj;
        return Intrinsics.f(this.a, f9tVar.a) && this.b.equals(f9tVar.b) && this.c == f9tVar.c && this.d == f9tVar.d && this.e == f9tVar.e && this.f == f9tVar.f;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        smx smxVar = this.c;
        return Boolean.hashCode(this.f) + jg3.b(jg3.b((iHashCode + (smxVar == null ? 0 : smxVar.hashCode())) * 31, 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Params(tierToPurchase=");
        sb.append(this.a);
        sb.append(", serverUserTier=");
        sb.append(this.b);
        sb.append(", subscriptionPlatform=");
        sb.append(this.c);
        sb.append(", canUpgradeExistingSubscription=");
        sb.append(this.d);
        sb.append(", canPurchaseNewSubscription=");
        return rr4.m(", manageSubscription=", ")", sb, this.e, this.f);
    }
}
