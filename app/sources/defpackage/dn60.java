package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dn60 extends vp60 {
    public static final AtomicLong m = new AtomicLong(Long.MIN_VALUE);
    public nn60 e;
    public nn60 f;
    public final PriorityBlockingQueue g;
    public final LinkedBlockingQueue h;
    public final in60 i;
    public final in60 j;
    public final Object k;
    public final Semaphore l;

    public dn60(ln60 ln60Var) {
        super(ln60Var);
        this.k = new Object();
        this.l = new Semaphore(2);
        this.g = new PriorityBlockingQueue();
        this.h = new LinkedBlockingQueue();
        this.i = new in60(this, "Thread death: Uncaught exception on worker thread");
        this.j = new in60(this, "Thread death: Uncaught exception on network thread");
    }

    @Override // defpackage.x0
    public final void S1() {
        if (Thread.currentThread() == this.e) {
            return;
        }
        k530.f("Call expected from worker thread");
    }

    @Override // defpackage.vp60
    public final boolean X1() {
        return false;
    }

    public final Object Y1(AtomicReference atomicReference, long j, String str, Runnable runnable) {
        synchronized (atomicReference) {
            m().d2(runnable);
            try {
                atomicReference.wait(j);
            } catch (InterruptedException unused) {
                j().k.b("Interrupted waiting for ".concat(str));
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            j().k.b("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    public final gn60 Z1(Callable callable) {
        V1();
        gn60 gn60Var = new gn60(this, callable, false);
        if (Thread.currentThread() != this.e) {
            a2(gn60Var);
            return gn60Var;
        }
        if (!this.g.isEmpty()) {
            j().k.b("Callable skipped the worker queue.");
        }
        gn60Var.run();
        return gn60Var;
    }

    public final void a2(gn60 gn60Var) {
        synchronized (this.k) {
            try {
                this.g.add(gn60Var);
                nn60 nn60Var = this.e;
                if (nn60Var == null) {
                    nn60 nn60Var2 = new nn60(this, "Measurement Worker", this.g);
                    this.e = nn60Var2;
                    nn60Var2.setUncaughtExceptionHandler(this.i);
                    this.e.start();
                } else {
                    synchronized (nn60Var.b) {
                        nn60Var.b.notifyAll();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b2(Runnable runnable) {
        V1();
        gn60 gn60Var = new gn60(this, runnable, false, "Task exception on network thread");
        synchronized (this.k) {
            try {
                this.h.add(gn60Var);
                nn60 nn60Var = this.f;
                if (nn60Var == null) {
                    nn60 nn60Var2 = new nn60(this, "Measurement Network", this.h);
                    this.f = nn60Var2;
                    nn60Var2.setUncaughtExceptionHandler(this.j);
                    this.f.start();
                } else {
                    synchronized (nn60Var.b) {
                        nn60Var.b.notifyAll();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final gn60 c2(Callable callable) {
        V1();
        gn60 gn60Var = new gn60(this, callable, true);
        if (Thread.currentThread() == this.e) {
            gn60Var.run();
            return gn60Var;
        }
        a2(gn60Var);
        return gn60Var;
    }

    public final void d2(Runnable runnable) {
        V1();
        cn1.x(runnable);
        a2(new gn60(this, runnable, false, "Task exception on worker thread"));
    }

    public final void e2(Runnable runnable) {
        V1();
        a2(new gn60(this, runnable, true, "Task exception on worker thread"));
    }

    public final boolean f2() {
        return Thread.currentThread() == this.e;
    }

    public final void g2() {
        if (Thread.currentThread() == this.f) {
            return;
        }
        k530.f("Call expected from network thread");
    }
}
