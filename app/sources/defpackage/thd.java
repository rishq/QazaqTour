package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class thd extends n2 {
    public final int d;

    public thd(zgd zgdVar, int i) {
        super(zgdVar);
        this.d = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.egd
    public final void p(xhx xhxVar) {
        egd egdVar = this.c;
        if (!(egdVar instanceof Callable)) {
            egdVar.o(new shd(xhxVar, this.d));
            return;
        }
        try {
            Object objCall = ((Callable) egdVar).call();
            if (objCall == null) {
                laa.complete(xhxVar);
                return;
            }
            try {
                vhd.r(xhxVar, ((Iterable) objCall).iterator());
            } catch (Throwable th) {
                hvo.K(th);
                laa.error(th, xhxVar);
            }
        } catch (Throwable th2) {
            hvo.K(th2);
            laa.error(th2, xhxVar);
        }
    }
}
