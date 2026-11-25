package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class sid extends egd {
    public final Object c;
    public final x3e d;

    public sid(Object obj, x3e x3eVar) {
        this.c = obj;
        this.d = x3eVar;
    }

    @Override // defpackage.egd
    public final void p(xhx xhxVar) {
        try {
            Object objApply = this.d.apply(this.c);
            cn1.d0(objApply, "The mapper returned a null Publisher");
            ipr iprVar = (ipr) objApply;
            if (!(iprVar instanceof Callable)) {
                iprVar.b(xhxVar);
                return;
            }
            try {
                Object objCall = ((Callable) iprVar).call();
                if (objCall == null) {
                    laa.complete(xhxVar);
                } else {
                    xhxVar.e(new wtu(objCall, xhxVar));
                }
            } catch (Throwable th) {
                hvo.K(th);
                laa.error(th, xhxVar);
            }
        } catch (Throwable th2) {
            laa.error(th2, xhxVar);
        }
    }
}
