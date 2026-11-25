package defpackage;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class f1h extends qvu {
    public static final gfu d;
    public static final gfu e;
    public static final long f = Long.getLong("rx2.io-keep-alive-time", 60).longValue();
    public static final e1h g;
    public static final boolean h;
    public static final c1h i;
    public final AtomicReference c;

    static {
        e1h e1hVar = new e1h(new gfu("RxCachedThreadSchedulerShutdown"));
        g = e1hVar;
        e1hVar.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        gfu gfuVar = new gfu("RxCachedThreadScheduler", iMax, false);
        d = gfuVar;
        e = new gfu("RxCachedWorkerPoolEvictor", iMax, false);
        h = Boolean.getBoolean("rx2.io-scheduled-release");
        c1h c1hVar = new c1h(gfuVar, 0L, null);
        i = c1hVar;
        c1hVar.d.dispose();
        ScheduledFuture scheduledFuture = c1hVar.f;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = c1hVar.e;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    public f1h() {
        c1h c1hVar = i;
        AtomicReference atomicReference = new AtomicReference(c1hVar);
        this.c = atomicReference;
        c1h c1hVar2 = new c1h(d, f, TimeUnit.SECONDS);
        while (!atomicReference.compareAndSet(c1hVar, c1hVar2)) {
            if (atomicReference.get() != c1hVar) {
                c1hVar2.d.dispose();
                ScheduledFuture scheduledFuture = c1hVar2.f;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                }
                ScheduledExecutorService scheduledExecutorService = c1hVar2.e;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdownNow();
                    return;
                }
                return;
            }
        }
    }

    @Override // defpackage.qvu
    public final pvu b() {
        return new d1h((c1h) this.c.get());
    }
}
