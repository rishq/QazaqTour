package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class hhn extends xd5 {
    public final dfw b;
    public final lgk c;
    public final tta d;

    public hhn(dfw dfwVar, lgk lgkVar, tta ttaVar) {
        this.b = dfwVar;
        this.c = lgkVar;
        this.d = ttaVar;
    }

    @Override // defpackage.xd5
    public final void j(oe5 oe5Var) {
        njn njnVar = this.b;
        boolean z = njnVar instanceof Callable;
        lgk lgkVar = this.c;
        if (!z) {
            njnVar.b(new ghn(oe5Var, lgkVar, this.d));
            return;
        }
        try {
            Object objCall = ((Callable) njnVar).call();
            xd5 xd5Var = objCall != null ? (xd5) lgkVar.apply(objCall) : null;
            if (xd5Var == null) {
                v9a.complete(oe5Var);
            } else {
                xd5Var.i(oe5Var);
            }
        } catch (Throwable th) {
            hvo.K(th);
            v9a.error(th, oe5Var);
        }
    }
}
