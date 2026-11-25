package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class s1n extends pvu {
    public final ScheduledExecutorService b;
    public volatile boolean c;

    public s1n(ThreadFactory threadFactory) {
        boolean z = uvu.a;
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        if (uvu.a && (scheduledExecutorServiceNewScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            uvu.d.put((ScheduledThreadPoolExecutor) scheduledExecutorServiceNewScheduledThreadPool, scheduledExecutorServiceNewScheduledThreadPool);
        }
        this.b = scheduledExecutorServiceNewScheduledThreadPool;
    }

    @Override // defpackage.pvu
    public final cj9 a(Runnable runnable) {
        return b(runnable, 0L, null);
    }

    @Override // defpackage.pvu
    public final cj9 b(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.c ? v9a.INSTANCE : d(runnable, j, timeUnit, null);
    }

    public final lvu d(Runnable runnable, long j, TimeUnit timeUnit, dj9 dj9Var) {
        lvu lvuVar = new lvu(runnable, dj9Var);
        if (dj9Var != null && !dj9Var.a(lvuVar)) {
            return lvuVar;
        }
        ScheduledExecutorService scheduledExecutorService = this.b;
        try {
            lvuVar.a(j <= 0 ? scheduledExecutorService.submit((Callable) lvuVar) : scheduledExecutorService.schedule((Callable) lvuVar, j, timeUnit));
            return lvuVar;
        } catch (RejectedExecutionException e) {
            if (dj9Var != null) {
                dj9Var.b(lvuVar);
            }
            eo1.E(e);
            return lvuVar;
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.b.shutdownNow();
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.c;
    }
}
