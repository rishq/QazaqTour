package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class vsg implements Callable, cj9 {
    public static final FutureTask g = new FutureTask(cn1.d, null);
    public final ggd b;
    public final ExecutorService e;
    public Thread f;
    public final AtomicReference d = new AtomicReference();
    public final AtomicReference c = new AtomicReference();

    public vsg(ggd ggdVar, ScheduledExecutorService scheduledExecutorService) {
        this.b = ggdVar;
        this.e = scheduledExecutorService;
    }

    public final void a(Future future) {
        while (true) {
            AtomicReference atomicReference = this.d;
            Future future2 = (Future) atomicReference.get();
            if (future2 == g) {
                future.cancel(this.f != Thread.currentThread());
                return;
            } else {
                while (!atomicReference.compareAndSet(future2, future)) {
                    if (atomicReference.get() != future2) {
                    }
                }
                return;
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        this.f = Thread.currentThread();
        try {
            this.b.run();
            Future futureSubmit = this.e.submit(this);
            AtomicReference atomicReference = this.c;
            loop0: while (true) {
                Future future = (Future) atomicReference.get();
                if (future == g) {
                    futureSubmit.cancel(this.f != Thread.currentThread());
                    break;
                }
                do {
                    if (atomicReference.compareAndSet(future, futureSubmit)) {
                        break loop0;
                    }
                } while (atomicReference.get() == future);
            }
            this.f = null;
            return null;
        } catch (Throwable th) {
            this.f = null;
            eo1.E(th);
            return null;
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        AtomicReference atomicReference = this.d;
        FutureTask futureTask = g;
        Future future = (Future) atomicReference.getAndSet(futureTask);
        if (future != null && future != futureTask) {
            future.cancel(this.f != Thread.currentThread());
        }
        Future future2 = (Future) this.c.getAndSet(futureTask);
        if (future2 == null || future2 == futureTask) {
            return;
        }
        future2.cancel(this.f != Thread.currentThread());
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.d.get() == g;
    }
}
