package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.e;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oa10 extends fxu {
    public final ThreadLocal g;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public oa10(Continuation continuation, CoroutineContext coroutineContext) {
        pa10 pa10Var = pa10.b;
        super(continuation, coroutineContext.get(pa10Var) == null ? coroutineContext.plus(pa10Var) : coroutineContext);
        this.g = new ThreadLocal();
        if (continuation.getContext().get(e.m1) instanceof io6) {
            return;
        }
        Object objC = dry.c(coroutineContext, null);
        dry.a(coroutineContext, objC);
        k0(coroutineContext, objC);
    }

    @Override // defpackage.fxu
    public final void h0() {
        j0();
    }

    public final boolean i0() {
        boolean z = this.threadLocalIsSet && this.g.get() == null;
        this.g.remove();
        return !z;
    }

    public final void j0() {
        if (this.threadLocalIsSet) {
            Pair pair = (Pair) this.g.get();
            if (pair != null) {
                dry.a((CoroutineContext) pair.b, pair.c);
            }
            this.g.remove();
        }
    }

    public final void k0(CoroutineContext coroutineContext, Object obj) {
        this.threadLocalIsSet = true;
        this.g.set(new Pair(coroutineContext, obj));
    }

    @Override // defpackage.fxu, defpackage.u7h
    public final void p(Object obj) {
        j0();
        Object objL0 = ut3.L0(obj);
        Continuation continuation = this.f;
        CoroutineContext context = continuation.getContext();
        Object objC = dry.c(context, null);
        oa10 oa10VarC = objC != dry.a ? go6.c(continuation, context, objC) : null;
        try {
            continuation.resumeWith(objL0);
            Unit unit = Unit.a;
        } finally {
            if (oa10VarC == null || oa10VarC.i0()) {
                dry.a(context, objC);
            }
        }
    }
}
