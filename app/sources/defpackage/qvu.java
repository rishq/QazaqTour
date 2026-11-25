package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class qvu {
    public static final boolean a = Boolean.getBoolean("rx2.scheduler.use-nanotime");
    public static final long b = TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15).longValue());

    public static long a(TimeUnit timeUnit) {
        return !a ? timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS) : timeUnit.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
    }

    public abstract pvu b();

    public cj9 c(Runnable runnable) {
        return d(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public cj9 d(Runnable runnable, long j, TimeUnit timeUnit) {
        pvu pvuVarB = b();
        mvu mvuVar = new mvu(runnable, pvuVarB);
        pvuVarB.b(mvuVar, j, timeUnit);
        return mvuVar;
    }

    public cj9 e(ggd ggdVar, long j, long j2) {
        pvu pvuVarB = b();
        nvu nvuVar = new nvu(ggdVar, pvuVarB);
        cj9 cj9VarC = pvuVarB.c(nvuVar, j, j2);
        return cj9VarC == v9a.INSTANCE ? cj9VarC : nvuVar;
    }
}
