package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class w24 implements Executor {
    public static final v24 d = new v24((byte) 0);
    public final Object b = new Object();
    public ThreadPoolExecutor c;

    public w24() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), d);
        threadPoolExecutor.setRejectedExecutionHandler(new u24());
        this.c = threadPoolExecutor;
    }

    public final void a(oy3 oy3Var) {
        ThreadPoolExecutor threadPoolExecutor;
        oy3Var.getClass();
        synchronized (this.b) {
            try {
                if (this.c.isShutdown()) {
                    ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), d);
                    threadPoolExecutor2.setRejectedExecutionHandler(new u24());
                    this.c = threadPoolExecutor2;
                }
                threadPoolExecutor = this.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        int iMax = Math.max(1, oy3Var.a().size());
        threadPoolExecutor.setMaximumPoolSize(iMax);
        threadPoolExecutor.setCorePoolSize(iMax);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.b) {
            this.c.execute(runnable);
        }
    }
}
