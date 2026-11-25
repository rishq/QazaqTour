package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nnv implements qnv {
    public final mnv a;
    public final mnv b;
    public final mnv c;

    public nnv(mnv mnvVar, mnv mnvVar2, mnv mnvVar3) {
        this.a = mnvVar;
        this.b = mnvVar2;
        this.c = mnvVar3;
    }

    @Override // defpackage.qnv
    public final Object a() {
        return this.b;
    }

    @Override // defpackage.qnv
    public final /* bridge */ Object b(y20 y20Var) {
        return (mnv) super.b(y20Var);
    }

    @Override // defpackage.qnv
    public final Object c() {
        return this.a;
    }

    @Override // defpackage.qnv
    public final Object d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nnv)) {
            return false;
        }
        nnv nnvVar = (nnv) obj;
        return Intrinsics.f(this.a, nnvVar.a) && Intrinsics.f(this.b, nnvVar.b) && Intrinsics.f(this.c, nnvVar.c);
    }

    public final int hashCode() {
        mnv mnvVar = this.a;
        int iHashCode = (mnvVar == null ? 0 : mnvVar.hashCode()) * 31;
        mnv mnvVar2 = this.b;
        int iHashCode2 = (iHashCode + (mnvVar2 == null ? 0 : mnvVar2.hashCode())) * 31;
        mnv mnvVar3 = this.c;
        return iHashCode2 + (mnvVar3 != null ? mnvVar3.hashCode() : 0);
    }

    public final String toString() {
        return "Footer(standard=" + this.a + ", trialEligible=" + this.b + ", promo=" + this.c + ")";
    }
}
