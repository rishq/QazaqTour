package defpackage;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class v5r extends ThreadPoolExecutor implements AutoCloseable {
    public final /* synthetic */ byte b = 0;

    public v5r(ArrayBlockingQueue arrayBlockingQueue) {
        super(0, 1, 30L, TimeUnit.SECONDS, arrayBlockingQueue);
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        boolean zIsTerminated;
        boolean zIsTerminated2;
        switch (this.b) {
            case 0:
                if (this != ForkJoinPool.commonPool() && !(zIsTerminated = isTerminated())) {
                    shutdown();
                    boolean z = false;
                    while (!zIsTerminated) {
                        try {
                            zIsTerminated = awaitTermination(1L, TimeUnit.DAYS);
                        } catch (InterruptedException unused) {
                            if (!z) {
                                shutdownNow();
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                }
                break;
            default:
                if (this != ForkJoinPool.commonPool() && !(zIsTerminated2 = isTerminated())) {
                    shutdown();
                    boolean z2 = false;
                    while (!zIsTerminated2) {
                        try {
                            zIsTerminated2 = awaitTermination(1L, TimeUnit.DAYS);
                        } catch (InterruptedException unused2) {
                            if (!z2) {
                                shutdownNow();
                                z2 = true;
                            }
                        }
                    }
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                }
                break;
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        switch (this.b) {
            case 0:
                runnable.getClass();
                if (!(runnable instanceof s5r)) {
                    k530.l("Runnable must be PriorityCallable");
                    return null;
                }
                RunnableFuture runnableFutureNewTaskFor = super.newTaskFor(runnable, obj);
                runnableFutureNewTaskFor.getClass();
                return new t5r(runnableFutureNewTaskFor, ((s5r) runnable).c);
            default:
                return super.newTaskFor(runnable, obj);
        }
    }

    public /* synthetic */ v5r(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i, i2, j, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public RunnableFuture newTaskFor(Callable callable) {
        switch (this.b) {
            case 0:
                callable.getClass();
                throw new IllegalArgumentException("Callable must be PriorityCallable");
            default:
                return super.newTaskFor(callable);
        }
    }
}
