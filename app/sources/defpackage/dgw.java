package defpackage;

import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dgw extends qvu {
    public static final gfu d;
    public static final ScheduledExecutorService e;
    public final AtomicReference c;

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        e = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        d = new gfu("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), true);
    }

    public dgw() {
        AtomicReference atomicReference = new AtomicReference();
        this.c = atomicReference;
        boolean z = uvu.a;
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, d);
        if (uvu.a && (scheduledExecutorServiceNewScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            uvu.d.put((ScheduledThreadPoolExecutor) scheduledExecutorServiceNewScheduledThreadPool, scheduledExecutorServiceNewScheduledThreadPool);
        }
        atomicReference.lazySet(scheduledExecutorServiceNewScheduledThreadPool);
    }

    @Override // defpackage.qvu
    public final pvu b() {
        return new cgw((ScheduledExecutorService) this.c.get());
    }

    @Override // defpackage.qvu
    public final cj9 d(Runnable runnable, long j, TimeUnit timeUnit) {
        kvu kvuVar = new kvu(runnable);
        AtomicReference atomicReference = this.c;
        try {
            kvuVar.a(j <= 0 ? ((ScheduledExecutorService) atomicReference.get()).submit(kvuVar) : ((ScheduledExecutorService) atomicReference.get()).schedule(kvuVar, j, timeUnit));
            return kvuVar;
        } catch (RejectedExecutionException e2) {
            eo1.E(e2);
            return v9a.INSTANCE;
        }
    }

    @Override // defpackage.qvu
    public final cj9 e(ggd ggdVar, long j, long j2) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        AtomicReference atomicReference = this.c;
        if (j2 > 0) {
            jvu jvuVar = new jvu(ggdVar);
            try {
                jvuVar.a(((ScheduledExecutorService) atomicReference.get()).scheduleAtFixedRate(jvuVar, j, j2, timeUnit));
                return jvuVar;
            } catch (RejectedExecutionException e2) {
                eo1.E(e2);
                return v9a.INSTANCE;
            }
        }
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) atomicReference.get();
        vsg vsgVar = new vsg(ggdVar, scheduledExecutorService);
        try {
            vsgVar.a(j <= 0 ? scheduledExecutorService.submit(vsgVar) : scheduledExecutorService.schedule(vsgVar, j, timeUnit));
            return vsgVar;
        } catch (RejectedExecutionException e3) {
            eo1.E(e3);
            return v9a.INSTANCE;
        }
    }
}
