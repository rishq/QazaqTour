package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.e;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class yk6 extends x23 {
    private final CoroutineContext _context;
    private transient Continuation<Object> intercepted;

    public yk6(Continuation continuation) {
        this(continuation, continuation != null ? continuation.getContext() : null);
    }

    @Override // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
        CoroutineContext coroutineContext = this._context;
        coroutineContext.getClass();
        return coroutineContext;
    }

    public final Continuation<Object> intercepted() {
        Continuation continuationInterceptContinuation = this.intercepted;
        if (continuationInterceptContinuation == null) {
            e eVar = (e) getContext().get(e.m1);
            if (eVar == null || (continuationInterceptContinuation = eVar.interceptContinuation(this)) == null) {
                continuationInterceptContinuation = this;
            }
            this.intercepted = continuationInterceptContinuation;
        }
        return continuationInterceptContinuation;
    }

    @Override // defpackage.x23
    public void releaseIntercepted() {
        Continuation<Object> continuation = this.intercepted;
        if (continuation != null && continuation != this) {
            CoroutineContext.Element element = getContext().get(e.m1);
            element.getClass();
            ((e) element).releaseInterceptedContinuation(continuation);
        }
        this.intercepted = ff5.b;
    }

    public yk6(Continuation continuation, CoroutineContext coroutineContext) {
        super(continuation);
        this._context = coroutineContext;
    }
}
