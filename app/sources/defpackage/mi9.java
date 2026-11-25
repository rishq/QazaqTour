package defpackage;

import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mi9 {
    public ThreadPoolExecutor b;
    public int a = 5;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();
    public final ArrayDeque e = new ArrayDeque();

    public final synchronized ExecutorService a() {
        ThreadPoolExecutor threadPoolExecutor;
        threadPoolExecutor = this.b;
        if (threadPoolExecutor == null) {
            ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new oa20(ua20.h + " Dispatcher", false));
            this.b = threadPoolExecutor2;
            threadPoolExecutor = threadPoolExecutor2;
        }
        return threadPoolExecutor;
    }

    public final void b(ArrayDeque arrayDeque, Object obj) {
        synchronized (this) {
            if (!arrayDeque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            Unit unit = Unit.a;
        }
        d();
    }

    public final void c(k1s k1sVar) {
        k1sVar.c.decrementAndGet();
        b(this.d, k1sVar);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    public final void d() {
        int size;
        int i;
        k1s k1sVar;
        byte[] bArr = ua20.a;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = this.c.iterator();
                it.getClass();
                while (it.hasNext()) {
                    k1s k1sVar2 = (k1s) it.next();
                    if (this.d.size() >= 64) {
                        break;
                    }
                    if (k1sVar2.c.get() < this.a) {
                        it.remove();
                        k1sVar2.c.incrementAndGet();
                        arrayList.add(k1sVar2);
                        this.d.add(k1sVar2);
                    }
                }
                synchronized (this) {
                    this.d.size();
                    this.e.size();
                }
                size = arrayList.size();
                for (i = 0; i < size; i++) {
                    k1sVar = (k1s) arrayList.get(i);
                    ExecutorService executorServiceA = a();
                    k1sVar.getClass();
                    n1s n1sVar = k1sVar.d;
                    n1sVar.b.dispatcher();
                    byte[] bArr2 = ua20.a;
                    try {
                        try {
                            executorServiceA.execute(k1sVar);
                        } catch (RejectedExecutionException e) {
                            InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                            interruptedIOException.initCause(e);
                            n1sVar.h(interruptedIOException);
                            k1sVar.b.onFailure(n1sVar, interruptedIOException);
                            n1sVar.b.dispatcher().c(k1sVar);
                        }
                    } catch (Throwable th) {
                        n1sVar.b.dispatcher().c(k1sVar);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Unit unit = Unit.a;
        size = arrayList.size();
        while (i < size) {
            k1sVar = (k1s) arrayList.get(i);
            ExecutorService executorServiceA2 = a();
            k1sVar.getClass();
            n1s n1sVar2 = k1sVar.d;
            n1sVar2.b.dispatcher();
            byte[] bArr3 = ua20.a;
            executorServiceA2.execute(k1sVar);
        }
    }

    public final void e(int i) {
        if (i < 1) {
            wg3.l(fbu.f(i, "max < 1: "));
            return;
        }
        synchronized (this) {
            this.a = i;
            Unit unit = Unit.a;
        }
        d();
    }
}
