package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class iin extends qgn implements Callable {
    public final Callable b;

    public iin(Callable callable) {
        this.b = callable;
    }

    @Override // defpackage.qgn
    public final void D(mzn mznVar) {
        ft8 ft8Var = new ft8(mznVar);
        mznVar.c(ft8Var);
        if (ft8Var.isDisposed()) {
            return;
        }
        try {
            Object objCall = this.b.call();
            cn1.d0(objCall, "Callable returned null");
            ft8Var.b(objCall);
        } catch (Throwable th) {
            hvo.K(th);
            if (ft8Var.isDisposed()) {
                eo1.E(th);
            } else {
                mznVar.onError(th);
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Exception {
        Object objCall = this.b.call();
        cn1.d0(objCall, "The callable returned a null value");
        return objCall;
    }
}
