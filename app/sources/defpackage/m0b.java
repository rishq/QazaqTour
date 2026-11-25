package defpackage;

import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m0b extends l0b implements rt8 {
    public final Executor b;

    public m0b(Executor executor) {
        Method method;
        this.b = executor;
        Method method2 = en5.a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = en5.a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.b;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // defpackage.io6
    public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        try {
            this.b.execute(runnable);
        } catch (RejectedExecutionException e) {
            cn3.y(coroutineContext, cn3.c("The task was rejected", e));
            pi9 pi9Var = pi9.a;
            yn8.b.dispatch(coroutineContext, runnable);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof m0b) && ((m0b) obj).b == this.b;
    }

    @Override // defpackage.l0b
    public final Executor getExecutor() {
        return this.b;
    }

    public final int hashCode() {
        return System.identityHashCode(this.b);
    }

    @Override // defpackage.rt8
    public final void i(long j, d74 d74Var) {
        Executor executor = this.b;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            d660 d660Var = new d660(this, d74Var, (byte) 10);
            CoroutineContext coroutineContext = d74Var.f;
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(d660Var, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                cn3.y(coroutineContext, cn3.c("The task was rejected", e));
            }
        }
        if (scheduledFutureSchedule != null) {
            d74Var.t(new l64(scheduledFutureSchedule, (byte) 0));
        } else {
            pm8.j.i(j, d74Var);
        }
    }

    @Override // defpackage.rt8
    public final ij9 o(long j, Runnable runnable, CoroutineContext coroutineContext) {
        Executor executor = this.b;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                cn3.y(coroutineContext, cn3.c("The task was rejected", e));
            }
        }
        return scheduledFutureSchedule != null ? new hj9(scheduledFutureSchedule) : pm8.j.o(j, runnable, coroutineContext);
    }

    @Override // defpackage.io6
    public final String toString() {
        return this.b.toString();
    }
}
