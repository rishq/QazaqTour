package defpackage;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ikl extends io6 implements rt8 {
    public final /* synthetic */ rt8 b;
    public final io6 c;
    public final String d;

    /* JADX WARN: Multi-variable type inference failed */
    public ikl(io6 io6Var, String str) {
        rt8 rt8Var = io6Var instanceof rt8 ? (rt8) io6Var : null;
        this.b = rt8Var == null ? qm8.a : rt8Var;
        this.c = io6Var;
        this.d = str;
    }

    @Override // defpackage.io6
    public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        this.c.dispatch(coroutineContext, runnable);
    }

    @Override // defpackage.io6
    public final void dispatchYield(CoroutineContext coroutineContext, Runnable runnable) throws DispatchException {
        this.c.dispatchYield(coroutineContext, runnable);
    }

    @Override // defpackage.rt8
    public final void i(long j, d74 d74Var) {
        this.b.i(j, d74Var);
    }

    @Override // defpackage.io6
    public final boolean isDispatchNeeded(CoroutineContext coroutineContext) {
        return this.c.isDispatchNeeded(coroutineContext);
    }

    @Override // defpackage.rt8
    public final ij9 o(long j, Runnable runnable, CoroutineContext coroutineContext) {
        return this.b.o(j, runnable, coroutineContext);
    }

    @Override // defpackage.io6
    public final String toString() {
        return this.d;
    }
}
