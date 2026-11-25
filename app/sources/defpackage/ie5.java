package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ie5 extends xd5 {
    public final /* synthetic */ byte b;
    public final Object c;

    public /* synthetic */ ie5(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.xd5
    public final void j(oe5 oe5Var) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                v9a.error((Throwable) obj, oe5Var);
                break;
            default:
                e74 e74Var = new e74(cn1.d, (byte) 2);
                oe5Var.c(e74Var);
                try {
                    ((Callable) obj).call();
                    if (!e74Var.isDisposed()) {
                        oe5Var.a();
                    }
                    break;
                } catch (Throwable th) {
                    hvo.K(th);
                    if (!e74Var.isDisposed()) {
                        oe5Var.onError(th);
                        return;
                    }
                    eo1.E(th);
                }
                break;
        }
    }
}
