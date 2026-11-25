package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rew extends ddw {
    public final /* synthetic */ byte b;
    public final Object c;

    public /* synthetic */ rew(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.ddw
    public final void k(hfw hfwVar) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                qew qewVar = new qew(hfwVar);
                hfwVar.c(qewVar);
                try {
                    ((ifw) obj).c(qewVar);
                } catch (Throwable th) {
                    hvo.K(th);
                    qewVar.a(th);
                    return;
                }
                break;
            case 1:
                cj9 e74Var = new e74(cn1.d, (byte) 2);
                hfwVar.c(e74Var);
                if (!e74Var.isDisposed()) {
                    try {
                        Object objCall = ((Callable) obj).call();
                        cn1.d0(objCall, "The callable returned a null value");
                        if (!e74Var.isDisposed()) {
                            hfwVar.onSuccess(objCall);
                        }
                        break;
                    } catch (Throwable th2) {
                        hvo.K(th2);
                        if (e74Var.isDisposed()) {
                            eo1.E(th2);
                            return;
                        } else {
                            hfwVar.onError(th2);
                            return;
                        }
                    }
                }
                break;
            default:
                hfwVar.c(v9a.INSTANCE);
                hfwVar.onSuccess(obj);
                break;
        }
    }
}
