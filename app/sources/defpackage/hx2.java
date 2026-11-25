package defpackage;

import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lhx2;", "Lw7l;", "Lgx2;", "<init>", "()V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class hx2 extends w7l {
    public gx2 c;
    public ge5 d;

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return 234;
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new gx2(this);
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c("AwaitFirstLayoutModifier");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
    }

    public final Object o(yk6 yk6Var) {
        ge5 ge5VarD = this.d;
        if (ge5VarD == null) {
            ge5VarD = cn3.d();
            this.d = ge5VarD;
            gx2 gx2Var = this.c;
            if (gx2Var != null && gx2Var.o) {
                gx2Var.c1();
            }
        }
        Object objS = ge5VarD.s(yk6Var);
        return objS == vo6.COROUTINE_SUSPENDED ? objS : Unit.a;
    }
}
