package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class qmk {
    public final rmk b(r96 r96Var, r96 r96Var2, wb wbVar) {
        cn1.d0(r96Var, "onSuccess is null");
        cn1.d0(r96Var2, "onError is null");
        cn1.d0(wbVar, "onComplete is null");
        rmk rmkVar = new rmk(r96Var, r96Var2, wbVar);
        c(rmkVar);
        return rmkVar;
    }

    public final void c(hnk hnkVar) {
        try {
            d(hnkVar);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            hvo.K(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void d(hnk hnkVar);

    public final gnk e(qvu qvuVar) {
        cn1.d0(qvuVar, "scheduler is null");
        return new gnk(this, qvuVar, (byte) 1);
    }
}
