package defpackage;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pm8 extends xxa implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final pm8 j;
    public static final long k;

    static {
        Long l;
        pm8 pm8Var = new pm8();
        j = pm8Var;
        pm8Var.E(false);
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        k = TimeUnit.MILLISECONDS.toNanos(l.longValue());
    }

    @Override // defpackage.xxa
    public final void P(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.P(runnable);
    }

    @Override // defpackage.xxa
    public final Thread T() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setContextClassLoader(j.getClass().getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // defpackage.xxa
    public final void Y(long j2, vxa vxaVar) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    public final synchronized void a0() {
        int i = debugStatus;
        if (i == 2 || i == 3) {
            debugStatus = 3;
            Unsafe unsafe = rp.a;
            unsafe.putObjectVolatile(this, xxa.h, (Object) null);
            unsafe.putObjectVolatile(this, xxa.f, (Object) null);
            notifyAll();
        }
    }

    @Override // defpackage.rt8
    public final ij9 o(long j2, Runnable runnable, CoroutineContext coroutineContext) {
        long j3 = 0;
        if (j2 > 0) {
            j3 = j2 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j2;
        }
        if (j3 >= 4611686018427387903L) {
            return f5n.b;
        }
        long jNanoTime = System.nanoTime();
        uxa uxaVar = new uxa(runnable, j3 + jNanoTime);
        Z(jNanoTime, uxaVar);
        return uxaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mry.a.set(this);
        try {
            synchronized (this) {
                int i = debugStatus;
                if (i == 2 || i == 3) {
                    _thread = null;
                    a0();
                    if (X()) {
                        return;
                    }
                    T();
                    return;
                }
                debugStatus = 1;
                notifyAll();
                long j2 = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jG = G();
                    if (jG == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j2 == Long.MAX_VALUE) {
                            j2 = k + jNanoTime;
                        }
                        long j3 = j2 - jNanoTime;
                        if (j3 <= 0) {
                            _thread = null;
                            a0();
                            if (X()) {
                                return;
                            }
                            T();
                            return;
                        }
                        if (jG > j3) {
                            jG = j3;
                        }
                    } else {
                        j2 = Long.MAX_VALUE;
                    }
                    if (jG > 0) {
                        int i2 = debugStatus;
                        if (i2 == 2 || i2 == 3) {
                            _thread = null;
                            a0();
                            if (X()) {
                                return;
                            }
                            T();
                            return;
                        }
                        LockSupport.parkNanos(this, jG);
                    }
                }
            }
        } catch (Throwable th) {
            _thread = null;
            a0();
            if (!X()) {
                T();
            }
            throw th;
        }
    }

    @Override // defpackage.xxa, defpackage.sxa
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // defpackage.io6
    public final String toString() {
        return "DefaultExecutor";
    }
}
