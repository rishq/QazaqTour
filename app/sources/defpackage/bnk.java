package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bnk extends qmk implements Callable {
    public final Callable b;

    public bnk(Callable callable) {
        this.b = callable;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.b.call();
    }

    @Override // defpackage.qmk
    public final void d(hnk hnkVar) {
        e74 e74Var = new e74(cn1.d, (byte) 2);
        hnkVar.c(e74Var);
        if (e74Var.isDisposed()) {
            return;
        }
        try {
            Object objCall = this.b.call();
            if (e74Var.isDisposed()) {
                return;
            }
            if (objCall == null) {
                hnkVar.a();
            } else {
                hnkVar.onSuccess(objCall);
            }
        } catch (Throwable th) {
            hvo.K(th);
            if (e74Var.isDisposed()) {
                eo1.E(th);
            } else {
                hnkVar.onError(th);
            }
        }
    }
}
