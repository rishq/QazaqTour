package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pnv implements qnv {
    public final String a;
    public final onv b;
    public final onv c;
    public final onv d;

    public pnv(String str, onv onvVar, onv onvVar2, onv onvVar3) {
        this.a = str;
        this.b = onvVar;
        this.c = onvVar2;
        this.d = onvVar3;
    }

    @Override // defpackage.qnv
    public final Object a() {
        return this.c;
    }

    @Override // defpackage.qnv
    public final /* bridge */ Object b(y20 y20Var) {
        return (onv) super.b(y20Var);
    }

    @Override // defpackage.qnv
    public final Object c() {
        return this.b;
    }

    @Override // defpackage.qnv
    public final Object d() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pnv)) {
            return false;
        }
        pnv pnvVar = (pnv) obj;
        return Intrinsics.f(this.a, pnvVar.a) && Intrinsics.f(this.b, pnvVar.b) && Intrinsics.f(this.c, pnvVar.c) && Intrinsics.f(this.d, pnvVar.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        onv onvVar = this.b;
        int iHashCode2 = (iHashCode + (onvVar == null ? 0 : onvVar.hashCode())) * 31;
        onv onvVar2 = this.c;
        int iHashCode3 = (iHashCode2 + (onvVar2 == null ? 0 : onvVar2.hashCode())) * 31;
        onv onvVar3 = this.d;
        return iHashCode3 + (onvVar3 != null ? onvVar3.hashCode() : 0);
    }

    public final String toString() {
        return "Header(type=" + this.a + ", standard=" + this.b + ", trialEligible=" + this.c + ", promo=" + this.d + ")";
    }
}
