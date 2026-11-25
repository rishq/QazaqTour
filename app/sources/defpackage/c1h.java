package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class c1h implements Runnable {
    public final long b;
    public final ConcurrentLinkedQueue c;
    public final al5 d;
    public final ScheduledExecutorService e;
    public final ScheduledFuture f;
    public final ThreadFactory g;

    public c1h(ThreadFactory threadFactory, long j, TimeUnit timeUnit) {
        c1h c1hVar;
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
        ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
        long nanos = timeUnit != null ? timeUnit.toNanos(j) : 0L;
        this.b = nanos;
        this.c = new ConcurrentLinkedQueue();
        this.d = new al5();
        this.g = threadFactory;
        if (timeUnit != null) {
            scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, f1h.e);
            c1hVar = this;
            scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(c1hVar, nanos, nanos, TimeUnit.NANOSECONDS);
        } else {
            c1hVar = this;
            scheduledExecutorServiceNewScheduledThreadPool = null;
            scheduledFutureScheduleWithFixedDelay = null;
        }
        c1hVar.e = scheduledExecutorServiceNewScheduledThreadPool;
        c1hVar.f = scheduledFutureScheduleWithFixedDelay;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ConcurrentLinkedQueue<e1h> concurrentLinkedQueue = this.c;
        if (concurrentLinkedQueue.isEmpty()) {
            return;
        }
        long jNanoTime = System.nanoTime();
        for (e1h e1hVar : concurrentLinkedQueue) {
            if (e1hVar.d > jNanoTime) {
                return;
            }
            if (concurrentLinkedQueue.remove(e1hVar)) {
                this.d.b(e1hVar);
            }
        }
    }
}
