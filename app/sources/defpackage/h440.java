package defpackage;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class h440 implements ThreadFactory {
    public final /* synthetic */ byte b = 1;
    public final ThreadFactory c = Executors.defaultThreadFactory();
    public final AtomicInteger d = new AtomicInteger(1);

    public h440() {
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        byte b = this.b;
        ThreadFactory threadFactory = this.c;
        AtomicInteger atomicInteger = this.d;
        switch (b) {
            case 0:
                Thread threadNewThread = threadFactory.newThread(runnable);
                threadNewThread.setName("PlayBillingLibrary-" + atomicInteger.getAndIncrement());
                return threadNewThread;
            default:
                Thread threadNewThread2 = threadFactory.newThread(runnable);
                threadNewThread2.setName("gads-" + atomicInteger.getAndIncrement());
                return threadNewThread2;
        }
    }

    public h440(ua3 ua3Var) {
    }
}
