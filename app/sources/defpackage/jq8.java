package defpackage;

import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jq8 extends l0b {
    public static final jq8 c;
    public so6 b;

    static {
        int i = oey.c;
        int i2 = oey.d;
        long j = oey.e;
        String str = oey.a;
        jq8 jq8Var = new jq8();
        jq8Var.b = new so6(j, str, i, i2);
        c = jq8Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // defpackage.io6
    public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        so6.c(this.b, runnable, 6);
    }

    @Override // defpackage.io6
    public final void dispatchYield(CoroutineContext coroutineContext, Runnable runnable) {
        so6.c(this.b, runnable, 2);
    }

    @Override // defpackage.l0b
    public final Executor getExecutor() {
        return this.b;
    }

    @Override // defpackage.io6
    public final io6 limitedParallelism(int i, String str) {
        bb20.n(i);
        if (i >= oey.c) {
            return str != null ? new ikl(this, str) : this;
        }
        return super.limitedParallelism(i, str);
    }

    @Override // defpackage.io6
    public final String toString() {
        return "Dispatchers.Default";
    }
}
