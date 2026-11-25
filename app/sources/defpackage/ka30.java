package defpackage;

import java.io.Closeable;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ka30 implements RejectedExecutionHandler, Closeable {
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final ConcurrentHashMap c = new ConcurrentHashMap();
    public final ConcurrentHashMap d = new ConcurrentHashMap();
    public final AtomicReference e = new AtomicReference();

    public final vy2 a(da30 da30Var) {
        ConcurrentHashMap concurrentHashMap = this.d;
        Object vy2Var = concurrentHashMap.get(da30Var);
        if (vy2Var == null) {
            vy2Var = new vy2((ScheduledExecutorService) b(da30Var));
            concurrentHashMap.put(da30Var, vy2Var);
        }
        return (vy2) vy2Var;
    }

    public final ExecutorService b(final k92 k92Var) {
        ConcurrentHashMap concurrentHashMap = this.b;
        Object v5rVar = concurrentHashMap.get(k92Var);
        if (v5rVar == null) {
            ThreadFactory threadFactory = new ThreadFactory() { // from class: ja30
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    runnable.getClass();
                    Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
                    da30 da30Var = da30.h;
                    k92 k92Var2 = k92Var;
                    if (k92Var2.equals(da30Var)) {
                        this.e.set(threadNewThread);
                    }
                    threadNewThread.setName("emb-".concat(k92Var2.a));
                    return threadNewThread;
                }
            };
            if (k92Var instanceof ea30) {
                v5rVar = new v5r(1, 1, 60L, TimeUnit.SECONDS, new PriorityBlockingQueue(100, uwm.h), threadFactory, this);
            } else {
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, threadFactory, this);
                scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
                v5rVar = scheduledThreadPoolExecutor;
            }
            concurrentHashMap.put(k92Var, v5rVar);
        }
        return (ExecutorService) v5rVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Iterator it = this.b.values().iterator();
        while (it.hasNext()) {
            ((ExecutorService) it.next()).shutdown();
        }
    }

    @Override // java.util.concurrent.RejectedExecutionHandler
    public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        runnable.getClass();
        threadPoolExecutor.getClass();
    }
}
