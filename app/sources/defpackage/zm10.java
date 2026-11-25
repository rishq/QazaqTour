package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zm10 implements an10 {
    public final r2r a;
    public final rkx b;

    public zm10(r2r r2rVar, rkx rkxVar) {
        r2rVar.getClass();
        rkxVar.getClass();
        this.a = r2rVar;
        this.b = rkxVar;
    }

    @Override // defpackage.an10
    public final rkx a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zm10)) {
            return false;
        }
        zm10 zm10Var = (zm10) obj;
        return Intrinsics.f(this.a, zm10Var.a) && Intrinsics.f(this.b, zm10Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PeakUpsellOverride(reiPeakOffer=" + this.a + ", currentSub=" + this.b + ")";
    }
}
