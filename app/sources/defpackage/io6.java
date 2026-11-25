package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.a;
import kotlin.coroutines.d;
import kotlin.coroutines.e;
import kotlin.coroutines.g;
import kotlinx.coroutines.DispatchException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class io6 extends a implements e {
    public static final ho6 Key = new ho6(e.m1, new ij(18));

    public io6() {
        super(e.m1);
    }

    public static /* synthetic */ io6 limitedParallelism$default(io6 io6Var, int i, String str, int i2, Object obj) {
        if (obj != null) {
            k530.o("Super calls with default arguments not supported in this target, function: limitedParallelism");
            return null;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        return io6Var.limitedParallelism(i, str);
    }

    public void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        yn8.c.dispatch(coroutineContext, runnable);
    }

    public void dispatchYield(CoroutineContext coroutineContext, Runnable runnable) throws DispatchException {
        al6.P0(this, coroutineContext, runnable);
    }

    @Override // kotlin.coroutines.a, kotlin.coroutines.CoroutineContext
    public /* bridge */ <E extends CoroutineContext.Element> E get(g gVar) {
        return (E) d.a(this, gVar);
    }

    @Override // kotlin.coroutines.e
    public final <T> Continuation<T> interceptContinuation(Continuation<? super T> continuation) {
        return new ji9(this, continuation);
    }

    public boolean isDispatchNeeded(CoroutineContext coroutineContext) {
        return true;
    }

    public io6 limitedParallelism(int i, String str) {
        bb20.n(i);
        return new n9i(this, i, str);
    }

    @Override // kotlin.coroutines.a, kotlin.coroutines.CoroutineContext
    public /* bridge */ CoroutineContext minusKey(g gVar) {
        return d.b(this, gVar);
    }

    @Override // kotlin.coroutines.e
    public final void releaseInterceptedContinuation(Continuation<?> continuation) {
        Unsafe unsafe;
        long j;
        continuation.getClass();
        ji9 ji9Var = (ji9) continuation;
        do {
            unsafe = rp.a;
            j = ji9.i;
        } while (unsafe.getObjectVolatile(ji9Var, j) == al6.k);
        Object objectVolatile = unsafe.getObjectVolatile(ji9Var, j);
        d74 d74Var = objectVolatile instanceof d74 ? (d74) objectVolatile : null;
        if (d74Var != null) {
            d74Var.l();
        }
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + yg8.E(this);
    }

    @v39
    public /* synthetic */ io6 limitedParallelism(int i) {
        return limitedParallelism(i, null);
    }

    @v39
    public final io6 plus(io6 io6Var) {
        return io6Var;
    }
}
