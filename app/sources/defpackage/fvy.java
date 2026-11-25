package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fvy extends fxu implements Runnable {
    public final long g;

    public fvy(long j, Continuation continuation) {
        super(continuation, continuation.getContext());
        this.g = j;
    }

    @Override // defpackage.j2, defpackage.u7h
    public final String U() {
        StringBuilder sb = new StringBuilder(super.U());
        sb.append("(timeMillis=");
        return u.n(sb, this.g, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    @Override // java.lang.Runnable
    public final void run() {
        CoroutineContext coroutineContext = this.e;
        cn1.P(coroutineContext);
        oo6 oo6Var = (oo6) coroutineContext.get(oo6.c);
        String str = oo6Var != null ? oo6Var.b : null;
        String strJ = d6e.j(this.g, "Timed out waiting for ", " ms");
        if (str != null) {
            StringBuilder sbU = u.u("Coroutine \"", str, "\" ");
            if (strJ.length() > 0) {
                strJ = Character.toLowerCase(strJ.charAt(0)) + strJ.substring(1);
            }
            sbU.append(strJ);
            strJ = sbU.toString();
        }
        t(new TimeoutCancellationException(strJ, this));
    }
}
