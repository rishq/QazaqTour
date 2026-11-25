package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class p0b extends pvu implements Runnable {
    public final Executor b;
    public volatile boolean d;
    public final AtomicInteger e = new AtomicInteger();
    public final al5 f = new al5();
    public final z930 c = new z930((byte) 14);

    public p0b(Executor executor) {
        this.b = executor;
    }

    @Override // defpackage.pvu
    public final cj9 a(Runnable runnable) {
        if (this.d) {
            return v9a.INSTANCE;
        }
        o0b o0bVar = new o0b(runnable);
        this.c.offer(o0bVar);
        if (this.e.getAndIncrement() != 0) {
            return o0bVar;
        }
        try {
            this.b.execute(this);
            return o0bVar;
        } catch (RejectedExecutionException e) {
            this.d = true;
            this.c.clear();
            eo1.E(e);
            return v9a.INSTANCE;
        }
    }

    @Override // defpackage.pvu
    public final cj9 b(Runnable runnable, long j, TimeUnit timeUnit) {
        if (j <= 0) {
            return a(runnable);
        }
        if (this.d) {
            return v9a.INSTANCE;
        }
        e74 e74Var = new e74((byte) 3);
        e74 e74Var2 = new e74(e74Var);
        lvu lvuVar = new lvu(new c86(this, e74Var2, runnable, false, (byte) 1), this.f);
        this.f.a(lvuVar);
        Executor executor = this.b;
        if (executor instanceof ScheduledExecutorService) {
            try {
                lvuVar.a(((ScheduledExecutorService) executor).schedule((Callable) lvuVar, j, timeUnit));
            } catch (RejectedExecutionException e) {
                this.d = true;
                eo1.E(e);
                return v9a.INSTANCE;
            }
        } else {
            lvuVar.a(new pj9(q0b.d.d(lvuVar, j, timeUnit)));
        }
        jj9.replace(e74Var, lvuVar);
        return e74Var2;
    }

    @Override // defpackage.cj9
    public final void dispose() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.f.dispose();
        if (this.e.getAndIncrement() == 0) {
            this.c.clear();
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z930 z930Var = this.c;
        int iAddAndGet = 1;
        while (!this.d) {
            while (true) {
                Runnable runnable = (Runnable) z930Var.poll();
                if (runnable == null) {
                    break;
                }
                runnable.run();
                if (this.d) {
                    z930Var.clear();
                    return;
                }
            }
            if (this.d) {
                z930Var.clear();
                return;
            } else {
                iAddAndGet = this.e.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
        z930Var.clear();
    }
}
