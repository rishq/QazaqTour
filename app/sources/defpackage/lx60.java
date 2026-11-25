package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import io.ktor.sse.ServerSentEventKt;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class lx60 implements r250 {
    public static final boolean e = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger f = Logger.getLogger(lx60.class.getName());
    public static final roy g;
    public static final Object h;
    public volatile Object b;
    public volatile kj60 c;
    public volatile su60 d;

    static {
        roy jt60Var;
        try {
            jt60Var = new hp60(AtomicReferenceFieldUpdater.newUpdater(su60.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(su60.class, su60.class, "b"), AtomicReferenceFieldUpdater.newUpdater(lx60.class, su60.class, DateTokenConverter.CONVERTER_KEY), AtomicReferenceFieldUpdater.newUpdater(lx60.class, kj60.class, "c"), AtomicReferenceFieldUpdater.newUpdater(lx60.class, Object.class, "b"));
            th = null;
        } catch (Throwable th) {
            th = th;
            jt60Var = new jt60();
        }
        Throwable th2 = th;
        g = jt60Var;
        if (th2 != null) {
            f.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void b(lx60 lx60Var) {
        su60 su60Var;
        roy royVar;
        kj60 kj60Var;
        kj60 kj60Var2;
        kj60 kj60Var3;
        do {
            su60Var = lx60Var.d;
            royVar = g;
        } while (!royVar.s(lx60Var, su60Var, su60.c));
        while (true) {
            kj60Var = null;
            if (su60Var == null) {
                break;
            }
            Thread thread = su60Var.a;
            if (thread != null) {
                su60Var.a = null;
                LockSupport.unpark(thread);
            }
            su60Var = su60Var.b;
        }
        do {
            kj60Var2 = lx60Var.c;
        } while (!royVar.q(lx60Var, kj60Var2, kj60.d));
        while (true) {
            kj60Var3 = kj60Var;
            kj60Var = kj60Var2;
            if (kj60Var == null) {
                break;
            }
            kj60Var2 = kj60Var.c;
            kj60Var.c = kj60Var3;
        }
        while (kj60Var3 != null) {
            Runnable runnable = kj60Var3.a;
            kj60 kj60Var4 = kj60Var3.c;
            if (runnable instanceof yr60) {
                rbc.f();
                return;
            } else {
                d(runnable, kj60Var3.b);
                kj60Var3 = kj60Var4;
            }
        }
    }

    public static void d(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            f.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", u.j("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object f(Object obj) throws ExecutionException {
        if (obj instanceof lf50) {
            Throwable th = ((lf50) obj).a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof l560) {
            throw new ExecutionException(((l560) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a() {
        if (this instanceof ScheduledFuture) {
            return d6e.j(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    public final void c(StringBuilder sb) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (RuntimeException e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (ExecutionException e3) {
                sb.append("FAILURE, cause=[");
                sb.append(e3.getCause());
                sb.append("]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        sb.append(obj == this ? "this future" : String.valueOf(obj));
        sb.append("]");
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        lf50 lf50Var;
        Object obj = this.b;
        if (obj != null) {
            return false;
        }
        if (e) {
            lf50Var = new lf50(new CancellationException("Future.cancel() was called."));
        } else {
            lf50Var = z ? lf50.b : lf50.c;
        }
        if (!g.r(this, obj, lf50Var)) {
            return false;
        }
        b(this);
        return true;
    }

    public final void e(su60 su60Var) {
        su60Var.a = null;
        while (true) {
            su60 su60Var2 = this.d;
            if (su60Var2 != su60.c) {
                su60 su60Var3 = null;
                while (su60Var2 != null) {
                    su60 su60Var4 = su60Var2.b;
                    if (su60Var2.a != null) {
                        su60Var3 = su60Var2;
                    } else if (su60Var3 != null) {
                        su60Var3.b = su60Var4;
                        if (su60Var3.a == null) {
                        }
                    } else if (!g.s(this, su60Var2, su60Var4)) {
                    }
                    su60Var2 = su60Var4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        Object obj;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            ea20.s();
            return null;
        }
        Object obj2 = this.b;
        if (obj2 != null) {
            return f(obj2);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            su60 su60Var = this.d;
            su60 su60Var2 = su60.c;
            if (su60Var != su60Var2) {
                su60 su60Var3 = new su60();
                obj = null;
                while (true) {
                    roy royVar = g;
                    royVar.o(su60Var3, su60Var);
                    if (royVar.s(this, su60Var, su60Var3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                e(su60Var3);
                                ea20.s();
                                return null;
                            }
                            Object obj3 = this.b;
                            if (obj3 != null) {
                                return f(obj3);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        e(su60Var3);
                        break;
                    }
                    su60Var = this.d;
                    if (su60Var == su60Var2) {
                    }
                }
            }
            return f(this.b);
        }
        obj = null;
        while (nanos > 0) {
            Object obj4 = this.b;
            if (obj4 != null) {
                return f(obj4);
            }
            if (Thread.interrupted()) {
                ea20.s();
                return obj;
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String strI = cy3.i(j, "Waited ", ServerSentEventKt.SPACE, timeUnit.toString().toLowerCase(locale));
        if (nanos + 1000 < 0) {
            String strConcat = strI.concat(" (plus ");
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = true;
            if (jConvert != 0 && nanos2 <= 1000) {
                z = false;
            }
            if (jConvert > 0) {
                String strI2 = cy3.i(jConvert, strConcat, ServerSentEventKt.SPACE, lowerCase);
                if (z) {
                    strI2 = strI2.concat(",");
                }
                strConcat = strI2.concat(ServerSentEventKt.SPACE);
            }
            if (z) {
                strConcat = d6e.j(nanos2, strConcat, " nanoseconds ");
            }
            strI = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(strI.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(d6e.B(strI, " for ", string));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.b instanceof lf50;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.b != null;
    }

    @Override // defpackage.r250
    public final void l(Runnable runnable, Executor executor) {
        executor.getClass();
        kj60 kj60Var = this.c;
        kj60 kj60Var2 = kj60.d;
        if (kj60Var != kj60Var2) {
            kj60 kj60Var3 = new kj60(runnable, executor);
            do {
                kj60Var3.c = kj60Var;
                if (g.q(this, kj60Var, kj60Var3)) {
                    return;
                } else {
                    kj60Var = this.c;
                }
            } while (kj60Var != kj60Var2);
        }
        d(runnable, executor);
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.b instanceof lf50) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            c(sb);
        } else {
            try {
                strConcat = a();
            } catch (RuntimeException e2) {
                strConcat = "Exception thrown from implementation: ".concat(String.valueOf(e2.getClass()));
            }
            if (strConcat != null && !strConcat.isEmpty()) {
                cy3.s(sb, "PENDING, info=[", strConcat, "]");
            } else if (isDone()) {
                c(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.b;
            if (obj2 != null) {
                return f(obj2);
            }
            su60 su60Var = this.d;
            su60 su60Var2 = su60.c;
            if (su60Var != su60Var2) {
                su60 su60Var3 = new su60();
                do {
                    roy royVar = g;
                    royVar.o(su60Var3, su60Var);
                    if (royVar.s(this, su60Var, su60Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.b;
                            } else {
                                e(su60Var3);
                                ea20.s();
                                return null;
                            }
                        } while (obj == null);
                        return f(obj);
                    }
                    su60Var = this.d;
                } while (su60Var != su60Var2);
            }
            return f(this.b);
        }
        ea20.s();
        return null;
    }
}
