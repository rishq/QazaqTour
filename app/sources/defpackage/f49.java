package defpackage;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lf49;", "Lw7l;", "Lg49;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class f49 extends w7l {
    public final g430 c;
    public final sh20 d;

    public f49(g430 g430Var, sh20 sh20Var) {
        this.c = g430Var;
        this.d = sh20Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f49)) {
            return false;
        }
        f49 f49Var = (f49) obj;
        return Intrinsics.f(this.c, f49Var.c) && this.d == f49Var.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + (this.c.hashCode() * 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        g49 g49Var = new g49();
        g49Var.r = this.c;
        g49Var.s = this.d;
        g49Var.t = uq50.f;
        return g49Var;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        Unit unit = Unit.a;
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        g49 g49Var = (g49) n7lVar;
        g430 g430Var = g49Var.r;
        g430 g430Var2 = this.c;
        boolean zF = Intrinsics.f(g430Var, g430Var2);
        sh20 sh20Var = this.d;
        if (zF && sh20Var == g49Var.s) {
            return;
        }
        g49Var.r = g430Var2;
        g49Var.s = sh20Var;
        g49Var.t = new rza(g430Var2, g49Var.p);
        a930.H(g49Var);
    }
}
