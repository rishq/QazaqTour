package defpackage;

import java.io.Serializable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class x23 implements Continuation, wo6, Serializable {
    private final Continuation<Object> completion;

    public x23(Continuation continuation) {
        this.completion = continuation;
    }

    public Continuation<Unit> create(Continuation<?> continuation) {
        continuation.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // defpackage.wo6
    public wo6 getCallerFrame() {
        Continuation<Object> continuation = this.completion;
        if (continuation instanceof wo6) {
            return (wo6) continuation;
        }
        return null;
    }

    public final Continuation<Object> getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        return tb20.G(this);
    }

    public Object invokeSuspend(Object obj) {
        hzg.W(obj);
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        ?? r2 = this;
        while (true) {
            x23 x23Var = (x23) r2;
            Continuation<Object> continuation = x23Var.completion;
            continuation.getClass();
            try {
                obj = x23Var.invokeSuspend(obj);
                if (obj == vo6.COROUTINE_SUSPENDED) {
                    return;
                } else {
                    ect ectVar = gct.c;
                }
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                obj = new fct(th);
            }
            x23Var.releaseIntercepted();
            if (!(continuation instanceof x23)) {
                continuation.resumeWith(obj);
                return;
            }
            r2 = continuation;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        continuation.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
