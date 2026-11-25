package defpackage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Ljl3;", "Lw7l;", "Lml3;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class jl3 extends w7l {
    public final ll3 c;

    public jl3(ll3 ll3Var) {
        this.c = ll3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof jl3) {
            return Intrinsics.f(this.c, ((jl3) obj).c);
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.w7l
    public final n7l k() {
        ml3 ml3Var = new ml3();
        ml3Var.p = this.c;
        return ml3Var;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c("bringIntoViewRequester");
        logVar.b().c(this.c, "bringIntoViewRequester");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        ml3 ml3Var = (ml3) n7lVar;
        ll3 ll3Var = ml3Var.p;
        if (ll3Var instanceof ll3) {
            ll3Var.a.l(ml3Var);
        }
        ll3 ll3Var2 = this.c;
        if (ll3Var2 instanceof ll3) {
            ll3Var2.a.c(ml3Var);
        }
        ml3Var.p = ll3Var2;
    }
}
