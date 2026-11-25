package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qc5 {
    public final i1r a;
    public final cpy b;
    public final cpy c;
    public final pc5 d;
    public final boolean e;

    static {
        i1r i1rVar = i1r.Plus;
        oc5 oc5Var = oc5.a;
        new qc5(i1rVar, null, null, oc5Var, false);
        new qc5(i1r.Peak, new apy("New member deals"), new apy("Save up to 50% on gear and travel"), oc5Var, true);
        new qc5(i1rVar, new apy("New member deals"), new apy("Save up to 50% on gear and travel"), oc5Var, true);
    }

    public qc5(i1r i1rVar, cpy cpyVar, cpy cpyVar2, pc5 pc5Var, boolean z) {
        i1rVar.getClass();
        this.a = i1rVar;
        this.b = cpyVar;
        this.c = cpyVar2;
        this.d = pc5Var;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qc5)) {
            return false;
        }
        qc5 qc5Var = (qc5) obj;
        return this.a == qc5Var.a && Intrinsics.f(this.b, qc5Var.b) && Intrinsics.f(this.c, qc5Var.c) && this.d.equals(qc5Var.d) && this.e == qc5Var.e;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        cpy cpyVar = this.b;
        int iHashCode2 = (iHashCode + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31;
        cpy cpyVar2 = this.c;
        return Boolean.hashCode(this.e) + ((this.d.hashCode() + ((iHashCode2 + (cpyVar2 != null ? cpyVar2.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CompactPremiumBannerViewState(premiumBadge=");
        sb.append(this.a);
        sb.append(", tout=");
        sb.append(this.b);
        sb.append(", message=");
        sb.append(this.c);
        sb.append(", config=");
        sb.append(this.d);
        sb.append(", isVisible=");
        return u.m(")", sb, this.e);
    }
}
