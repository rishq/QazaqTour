package defpackage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lbzu;", "Lw7l;", "Lczu;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class bzu extends w7l {
    public final ozu c;
    public final lbo d;
    public final boolean e;
    public final nbd f;
    public final lgl g;
    public final rl3 h;
    public final boolean i;
    public final t51 j;

    public bzu(t51 t51Var, rl3 rl3Var, nbd nbdVar, lgl lglVar, lbo lboVar, ozu ozuVar, boolean z, boolean z2) {
        this.c = ozuVar;
        this.d = lboVar;
        this.e = z;
        this.f = nbdVar;
        this.g = lglVar;
        this.h = rl3Var;
        this.i = z2;
        this.j = t51Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bzu.class != obj.getClass()) {
            return false;
        }
        bzu bzuVar = (bzu) obj;
        return this.c.equals(bzuVar.c) && this.d == bzuVar.d && this.e == bzuVar.e && Intrinsics.f(this.f, bzuVar.f) && Intrinsics.f(this.g, bzuVar.g) && Intrinsics.f(this.h, bzuVar.h) && this.i == bzuVar.i && Intrinsics.f(this.j, bzuVar.j);
    }

    public final int hashCode() {
        int iB = jg3.b(jg3.b((this.d.hashCode() + (this.c.hashCode() * 31)) * 31, 31, this.e), 31, false);
        nbd nbdVar = this.f;
        int iHashCode = (iB + (nbdVar != null ? nbdVar.hashCode() : 0)) * 31;
        lgl lglVar = this.g;
        int iHashCode2 = (iHashCode + (lglVar != null ? lglVar.hashCode() : 0)) * 31;
        rl3 rl3Var = this.h;
        int iB2 = jg3.b((iHashCode2 + (rl3Var != null ? rl3Var.hashCode() : 0)) * 31, 31, this.i);
        t51 t51Var = this.j;
        return iB2 + (t51Var != null ? t51Var.hashCode() : 0);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        czu czuVar = new czu();
        czuVar.r = this.c;
        czuVar.s = this.d;
        czuVar.t = this.e;
        czuVar.u = this.f;
        czuVar.v = this.g;
        czuVar.w = this.h;
        czuVar.x = this.i;
        czuVar.y = this.j;
        return czuVar;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "scrollableArea";
        v52 v52Var = logVar.c;
        v52Var.c(this.c, "state");
        v52Var.c(this.d, "orientation");
        if (!this.i) {
            v52Var.c(this.j, "overscrollEffect");
        }
        v52Var.c(Boolean.valueOf(this.e), "enabled");
        v52Var.c(Boolean.FALSE, "reverseScrolling");
        v52Var.c(this.f, "flingBehavior");
        v52Var.c(this.g, "interactionSource");
        v52Var.c(this.h, "bringIntoViewSpec");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        lgl lglVar = this.g;
        ((czu) n7lVar).h1(this.j, this.h, this.f, lglVar, this.d, this.c, this.i, this.e);
    }
}
