package defpackage;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class e72 implements Future {
    public final xv3 b;
    public final Function1 c;
    public volatile Object d;
    public volatile boolean e;
    public volatile Exception f;
    public final Object g = new Object();

    public e72(xv3 xv3Var, vm8 vm8Var) {
        this.b = xv3Var;
        this.c = vm8Var;
    }

    public final synchronized void a(Object obj) {
        try {
            if (!this.e) {
                this.d = obj;
                synchronized (this.g) {
                    try {
                        this.e = true;
                        Function1 function1 = this.c;
                        if (function1 != null) {
                            function1.invoke(obj);
                        }
                        this.g.notifyAll();
                        Unit unit = Unit.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void b(Exception exc) {
        try {
            if (!this.e) {
                this.f = exc;
                synchronized (this.g) {
                    this.e = true;
                    this.g.notifyAll();
                    Unit unit = Unit.a;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        xv3 xv3Var = this.b;
        if (xv3Var == null) {
            return true;
        }
        ((n1s) xv3Var).cancel();
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws ExecutionException, TimeoutException {
        timeUnit.getClass();
        long nanos = timeUnit.toNanos(j);
        long jNanoTime = System.nanoTime() + nanos;
        synchronized (this.g) {
            while (!this.e && nanos > 0) {
                try {
                    TimeUnit.NANOSECONDS.timedWait(this.g, nanos);
                    nanos = jNanoTime - System.nanoTime();
                } catch (Throwable th) {
                    throw th;
                }
            }
            Unit unit = Unit.a;
        }
        if (!this.e) {
            throw new TimeoutException();
        }
        if (this.f != null) {
            throw new ExecutionException(this.f);
        }
        Object obj = this.d;
        if (obj != null) {
            return obj;
        }
        throw new ExecutionException(new NullPointerException("Future value must not be null"));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        xv3 xv3Var = this.b;
        if (xv3Var != null) {
            return ((n1s) xv3Var).q;
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.e;
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws ExecutionException {
        synchronized (this.g) {
            while (!this.e) {
                try {
                    this.g.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
            Unit unit = Unit.a;
        }
        if (this.f == null) {
            Object obj = this.d;
            if (obj != null) {
                return obj;
            }
            throw new ExecutionException(new NullPointerException("Future value must not be null"));
        }
        throw new ExecutionException(this.f);
    }
}
