package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class q0b extends qvu {
    public static final qvu d = awu.a;
    public final Executor c;

    public q0b(Executor executor) {
        this.c = executor;
    }

    @Override // defpackage.qvu
    public final pvu b() {
        return new p0b(this.c);
    }

    @Override // defpackage.qvu
    public final cj9 c(Runnable runnable) {
        Executor executor = this.c;
        try {
            if (executor instanceof ExecutorService) {
                kvu kvuVar = new kvu(runnable);
                kvuVar.a(((ExecutorService) executor).submit(kvuVar));
                return kvuVar;
            }
            o0b o0bVar = new o0b(runnable);
            executor.execute(o0bVar);
            return o0bVar;
        } catch (RejectedExecutionException e) {
            eo1.E(e);
            return v9a.INSTANCE;
        }
    }

    @Override // defpackage.qvu
    public final cj9 d(Runnable runnable, long j, TimeUnit timeUnit) {
        Executor executor = this.c;
        if (executor instanceof ScheduledExecutorService) {
            try {
                kvu kvuVar = new kvu(runnable);
                kvuVar.a(((ScheduledExecutorService) executor).schedule(kvuVar, j, timeUnit));
                return kvuVar;
            } catch (RejectedExecutionException e) {
                eo1.E(e);
                return v9a.INSTANCE;
            }
        }
        n0b n0bVar = new n0b(runnable);
        jj9.replace((e74) n0bVar.c, d.d(new b6e(this, n0bVar, false, (byte) 6), j, timeUnit));
        return n0bVar;
    }

    @Override // defpackage.qvu
    public final cj9 e(ggd ggdVar, long j, long j2) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        Executor executor = this.c;
        if (!(executor instanceof ScheduledExecutorService)) {
            return super.e(ggdVar, j, j2);
        }
        try {
            jvu jvuVar = new jvu(ggdVar);
            jvuVar.a(((ScheduledExecutorService) executor).scheduleAtFixedRate(jvuVar, j, j2, timeUnit));
            return jvuVar;
        } catch (RejectedExecutionException e) {
            eo1.E(e);
            return v9a.INSTANCE;
        }
    }
}
