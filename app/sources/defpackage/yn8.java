package defpackage;

import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yn8 extends l0b implements Executor {
    public static final yn8 b = new yn8();
    public static final io6 c;

    static {
        jc10 jc10Var = jc10.b;
        int i = f4y.a;
        if (64 >= i) {
            i = 64;
        }
        c = io6.limitedParallelism$default(jc10Var, al6.V0(i, 12, "kotlinx.coroutines.io.parallelism"), null, 2, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // defpackage.io6
    public final void dispatchYield(CoroutineContext coroutineContext, Runnable runnable) throws DispatchException {
        c.dispatchYield(coroutineContext, runnable);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        dispatch(h.b, runnable);
    }

    @Override // defpackage.io6
    public final io6 limitedParallelism(int i, String str) {
        return jc10.b.limitedParallelism(i, str);
    }

    @Override // defpackage.io6
    public final String toString() {
        return "Dispatchers.IO";
    }

    @Override // defpackage.l0b
    public final Executor getExecutor() {
        return this;
    }
}
