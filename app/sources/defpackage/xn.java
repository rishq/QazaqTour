package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class xn extends fh4 implements yn {
    public xn(CoroutineContext coroutineContext, sm3 sm3Var, boolean z) {
        super(coroutineContext, sm3Var, false, z);
        P((m7h) coroutineContext.get(hct.j));
    }

    @Override // defpackage.u7h
    public final boolean N(Throwable th) {
        si3.E(this.e, th);
        return true;
    }

    @Override // defpackage.u7h
    public final void X(Throwable th) {
        CancellationException cancellationExceptionC = null;
        if (th != null) {
            cancellationExceptionC = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationExceptionC == null) {
                cancellationExceptionC = cn3.c(getClass().getSimpleName().concat(" was cancelled"), th);
            }
        }
        this.f.a(cancellationExceptionC);
    }
}
