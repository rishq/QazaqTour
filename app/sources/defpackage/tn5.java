package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tn5 implements un5 {
    public final lz20 a;
    public final ln5 b;
    public final tfg c;
    public final ny20 d;
    public final sn5 e;
    public final i1r f;

    public tn5(lz20 lz20Var, ln5 ln5Var, tfg tfgVar, ny20 ny20Var, sn5 sn5Var, i1r i1rVar) {
        lz20Var.getClass();
        tfgVar.getClass();
        ny20Var.getClass();
        sn5Var.getClass();
        i1rVar.getClass();
        this.a = lz20Var;
        this.b = ln5Var;
        this.c = tfgVar;
        this.d = ny20Var;
        this.e = sn5Var;
        this.f = i1rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tn5)) {
            return false;
        }
        tn5 tn5Var = (tn5) obj;
        return Intrinsics.f(this.a, tn5Var.a) && Intrinsics.f(this.b, tn5Var.b) && Intrinsics.f(this.c, tn5Var.c) && Intrinsics.f(this.d, tn5Var.d) && this.e == tn5Var.e && this.f == tn5Var.f;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        ln5 ln5Var = this.b;
        return this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + fbu.b((iHashCode + (ln5Var == null ? 0 : ln5Var.hashCode())) * 31, 31, this.c.b)) * 31)) * 31);
    }

    public final String toString() {
        return "Ready(weatherSummarySectionViewState=" + this.a + ", alert=" + this.b + ", conditions=" + this.c + ", weatherMapButtonViewState=" + this.d + ", theme=" + this.e + ", premiumBadge=" + this.f + ")";
    }
}
