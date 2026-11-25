package defpackage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lnf30;", "Lw7l;", "Lqf30;", "zoomable_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
final /* data */ class nf30 extends w7l {
    public final z2s c;
    public final pw7 d;

    public nf30(z2s z2sVar, pw7 pw7Var) {
        this.c = z2sVar;
        this.d = pw7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof nf30) {
            nf30 nf30Var = (nf30) obj;
            if (this.c == nf30Var.c && this.d.equals(nf30Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return 0 + jg3.b(this.c.hashCode() * 31, 29791, true);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new qf30(this.c, this.d);
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "zoomable";
        v52 v52Var = logVar.c;
        v52Var.c(this.c, "state");
        v52Var.c(Boolean.TRUE, "enabled");
        v52Var.c(null, "onClick");
        v52Var.c(null, "onLongClick");
        v52Var.c(this.d, "onDoubleClick");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        qf30 qf30Var = (qf30) n7lVar;
        qf30Var.getClass();
        z2s z2sVar = this.c;
        gw7 gw7Var = z2sVar.n;
        if (!Intrinsics.f(qf30Var.r, z2sVar)) {
            qf30Var.r = z2sVar;
        }
        qf30Var.s = this.d;
        qf30Var.z.f1(gw7Var, new f820(1, z2sVar, z2s.class, "canConsumePanChange", "canConsumePanChange-k-4lQ0M$zoomable_release(J)Z", 0, (byte) 11), qf30Var.x);
        qf30Var.y.f1(qf30Var.u, qf30Var.v, qf30Var.w, gw7Var);
    }

    public final String toString() {
        return "ZoomableElement(state=" + this.c + ", enabled=true, onClick=null, onLongClick=null, onDoubleClick=" + this.d + ")";
    }
}
