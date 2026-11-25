package defpackage;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qhj extends ThreadPoolExecutor implements AutoCloseable {
    public final String b;

    public qhj(p930 p930Var, lkl lklVar) {
        super(10, 100, 15L, TimeUnit.SECONDS, p930Var, lklVar);
        this.b = "SH-TPE-worker";
        setRejectedExecutionHandler(new RejectedExecutionHandler() { // from class: phj
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                qhj qhjVar = this.b;
                String str = qhjVar.b;
                int poolSize = qhjVar.getPoolSize();
                int activeCount = qhjVar.getActiveCount();
                long taskCount = qhjVar.getTaskCount();
                long completedTaskCount = qhjVar.getCompletedTaskCount();
                StringBuilder sbS = d6e.s(poolSize, activeCount, "Pool: ", " Tasks: ", " active, ");
                sbS.append(taskCount);
                y.e(str, hza.c(completedTaskCount, " total, ", " completed", sbS));
                str.getClass();
                y.c(str, "Rejected execution of runnable " + runnable + " for tpe " + threadPoolExecutor + " -", true);
            }
        });
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        boolean zIsTerminated;
        if (this == ForkJoinPool.commonPool() || (zIsTerminated = isTerminated())) {
            return;
        }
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
}
