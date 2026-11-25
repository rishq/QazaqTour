package defpackage;

import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class k2 extends AtomicReference implements cj9 {
    public static final FutureTask d;
    public static final FutureTask e;
    public final Runnable b;
    public Thread c;

    static {
        u8a u8aVar = cn1.d;
        d = new FutureTask(u8aVar, null);
        e = new FutureTask(u8aVar, null);
    }

    public k2(Runnable runnable) {
        this.b = runnable;
    }

    public final void a(Future future) {
        Future future2;
        do {
            future2 = (Future) get();
            if (future2 == d) {
                return;
            }
            if (future2 == e) {
                future.cancel(this.c != Thread.currentThread());
                return;
            }
        } while (!compareAndSet(future2, future));
    }

    @Override // defpackage.cj9
    public final void dispose() {
        FutureTask futureTask;
        Future future = (Future) get();
        if (future == d || future == (futureTask = e) || !compareAndSet(future, futureTask) || future == null) {
            return;
        }
        future.cancel(this.c != Thread.currentThread());
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        Future future = (Future) get();
        return future == d || future == e;
    }
}
