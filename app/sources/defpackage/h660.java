package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h660 extends AtomicReference implements Runnable {
    public static final hl30 b;
    public static final hl30 c;

    static {
        byte b2 = 16;
        b = new hl30(b2);
        c = new hl30(b2);
    }

    public abstract Object a();

    public abstract String b();

    public final void c(Thread thread) {
        Runnable runnable = (Runnable) get();
        g660 g660Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof g660;
            hl30 hl30Var = c;
            if (!z2) {
                if (runnable != hl30Var) {
                    break;
                }
            } else {
                g660Var = (g660) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == hl30Var || compareAndSet(runnable, hl30Var)) {
                z = Thread.interrupted() || z;
                LockSupport.park(g660Var);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    public abstract void d(Throwable th);

    public abstract void e(Object obj);

    public abstract boolean f();

    public final void g() {
        hl30 hl30Var = c;
        hl30 hl30Var2 = b;
        Runnable runnable = (Runnable) get();
        if (runnable instanceof Thread) {
            g660 g660Var = new g660(this);
            g660Var.setExclusiveOwnerThread(Thread.currentThread());
            if (compareAndSet(runnable, g660Var)) {
                try {
                    ((Thread) runnable).interrupt();
                    if (((Runnable) getAndSet(hl30Var2)) == hl30Var) {
                    }
                } finally {
                    if (((Runnable) getAndSet(hl30Var2)) == hl30Var) {
                        LockSupport.unpark((Thread) runnable);
                    }
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread threadCurrentThread = Thread.currentThread();
        Object objA = null;
        if (compareAndSet(null, threadCurrentThread)) {
            boolean zF = f();
            hl30 hl30Var = b;
            if (!zF) {
                try {
                    objA = a();
                } catch (Throwable th) {
                    try {
                        if (th instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!compareAndSet(threadCurrentThread, hl30Var)) {
                            c(threadCurrentThread);
                        }
                        d(th);
                        return;
                    } catch (Throwable th2) {
                        if (!compareAndSet(threadCurrentThread, hl30Var)) {
                            c(threadCurrentThread);
                        }
                        e(null);
                        throw th2;
                    }
                }
            }
            if (!compareAndSet(threadCurrentThread, hl30Var)) {
                c(threadCurrentThread);
            }
            if (zF) {
                return;
            }
            e(objA);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String strB;
        Runnable runnable = (Runnable) get();
        if (runnable == b) {
            strB = "running=[DONE]";
        } else if (runnable instanceof g660) {
            strB = "running=[INTERRUPTED]";
        } else {
            strB = runnable instanceof Thread ? d6e.B("running=[RUNNING ON ", ((Thread) runnable).getName(), "]") : "running=[NOT STARTED YET]";
        }
        return d6e.B(strB, ", ", b());
    }
}
