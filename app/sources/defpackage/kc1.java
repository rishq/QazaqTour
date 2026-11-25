package defpackage;

import ch.qos.logback.core.joran.action.Action;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00030\u0002¨\u0006\u0004"}, d2 = {"Lkc1;", "S", "Lw7l;", "Lnc1;", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class kc1<S> extends w7l {
    public final cp00 c;
    public final uhl d;
    public final qc1 e;

    public kc1(cp00 cp00Var, uhl uhlVar, qc1 qc1Var) {
        this.c = cp00Var;
        this.d = uhlVar;
        this.e = qc1Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kc1)) {
            return false;
        }
        kc1 kc1Var = (kc1) obj;
        return Intrinsics.f(kc1Var.c, this.c) && kc1Var.d.equals(this.d);
    }

    public final int hashCode() {
        int iHashCode = this.e.hashCode() * 31;
        cp00 cp00Var = this.c;
        return this.d.hashCode() + ((iHashCode + (cp00Var != null ? cp00Var.hashCode() : 0)) * 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        nc1 nc1Var = new nc1((byte) 1);
        nc1Var.q = this.c;
        nc1Var.r = this.d;
        nc1Var.s = this.e;
        nc1Var.t = -9223372034707292160L;
        return nc1Var;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "sizeTransform";
        v52 v52Var = logVar.c;
        v52Var.c(this.c, "sizeAnimation");
        v52Var.c(this.d, "sizeTransform");
        v52Var.c(this.e, Action.SCOPE_ATTRIBUTE);
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        nc1 nc1Var = (nc1) n7lVar;
        nc1Var.q = this.c;
        nc1Var.r = this.d;
        nc1Var.s = this.e;
    }
}
