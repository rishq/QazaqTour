package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gm10 {
    public final String a;
    public final cpy b;
    public final cpy c;
    public final i1r d;
    public final cpy e;

    public gm10(String str, cpy cpyVar, xoy xoyVar, i1r i1rVar, voy voyVar) {
        str.getClass();
        cpyVar.getClass();
        i1rVar.getClass();
        this.a = str;
        this.b = cpyVar;
        this.c = xoyVar;
        this.d = i1rVar;
        this.e = voyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gm10)) {
            return false;
        }
        gm10 gm10Var = (gm10) obj;
        return Intrinsics.f(this.a, gm10Var.a) && Intrinsics.f(this.b, gm10Var.b) && Intrinsics.f(this.c, gm10Var.c) && this.d == gm10Var.d && Intrinsics.f(this.e, gm10Var.e);
    }

    public final int hashCode() {
        int iB = rr4.b(this.b, this.a.hashCode() * 31, 31);
        cpy cpyVar = this.c;
        int iHashCode = (this.d.hashCode() + ((iB + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31)) * 31;
        cpy cpyVar2 = this.e;
        return iHashCode + (cpyVar2 != null ? cpyVar2.hashCode() : 0);
    }

    public final String toString() {
        return "Plan(productId=" + this.a + ", pricingText=" + this.b + ", descriptionText=" + this.c + ", premiumBadge=" + this.d + ", reminderText=" + this.e + ")";
    }
}
