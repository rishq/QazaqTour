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
/* JADX INFO: loaded from: classes.dex */
public abstract class h3 implements lpi {
    public static final boolean e = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger f = Logger.getLogger(h3.class.getName());
    public static final jq6 g;
    public static final Object h;
    public volatile Object b;
    public volatile u2 c;
    public volatile f3 d;

    static {
        jq6 a3Var;
        try {
            a3Var = new w2(AtomicReferenceFieldUpdater.newUpdater(f3.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(f3.class, f3.class, "b"), AtomicReferenceFieldUpdater.newUpdater(h3.class, f3.class, DateTokenConverter.CONVERTER_KEY), AtomicReferenceFieldUpdater.newUpdater(h3.class, u2.class, "c"), AtomicReferenceFieldUpdater.newUpdater(h3.class, Object.class, "b"));
            th = null;
        } catch (Throwable th) {
            th = th;
            a3Var = new a3();
        }
        g = a3Var;
        if (th != null) {
            f.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static void b(h3 h3Var) {
        u2 u2Var;
        u2 u2Var2;
        u2 u2Var3 = null;
        while (true) {
            f3 f3Var = h3Var.d;
            if (g.s(h3Var, f3Var, f3.c)) {
                while (f3Var != null) {
                    Thread thread = f3Var.a;
                    if (thread != null) {
                        f3Var.a = null;
                        LockSupport.unpark(thread);
                    }
                    f3Var = f3Var.b;
                }
                do {
                    u2Var = h3Var.c;
                } while (!g.q(h3Var, u2Var, u2.d));
                while (true) {
                    u2Var2 = u2Var3;
                    u2Var3 = u2Var;
                    if (u2Var3 == null) {
                        break;
                    }
                    u2Var = u2Var3.c;
                    u2Var3.c = u2Var2;
                }
                while (u2Var2 != null) {
                    u2Var3 = u2Var2.c;
                    Runnable runnable = u2Var2.a;
                    if (runnable instanceof y2) {
                        y2 y2Var = (y2) runnable;
                        h3Var = y2Var.b;
                        if (h3Var.b == y2Var) {
                            if (g.r(h3Var, y2Var, e(y2Var.c))) {
                            }
                        } else {
                            continue;
                        }
                    } else {
                        c(runnable, u2Var2.b);
                    }
                    u2Var2 = u2Var3;
                }
                return;
            }
        }
    }

    public static void c(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            f.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    public static Object d(Object obj) throws ExecutionException {
        if (obj instanceof p2) {
            Throwable th = ((p2) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof s2) {
            throw new ExecutionException(((s2) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    public static Object e(lpi lpiVar) {
        Object obj;
        if (lpiVar instanceof h3) {
            Object obj2 = ((h3) lpiVar).b;
            if (!(obj2 instanceof p2)) {
                return obj2;
            }
            p2 p2Var = (p2) obj2;
            if (p2Var.a) {
                return p2Var.b != null ? new p2(p2Var.b, false) : p2.d;
            }
            return obj2;
        }
        boolean zIsCancelled = lpiVar.isCancelled();
        boolean z = true;
        if ((!e) && zIsCancelled) {
            return p2.d;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = lpiVar.get();
                    break;
                } catch (InterruptedException unused) {
                    z2 = z;
                } catch (Throwable th) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException e2) {
                if (zIsCancelled) {
                    return new p2(e2, false);
                }
                return new s2(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + lpiVar, e2));
            } catch (ExecutionException e3) {
                return new s2(e3.getCause());
            } catch (Throwable th2) {
                return new s2(th2);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return obj == null ? h : obj;
    }

    public final void a(StringBuilder sb) {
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
        p2 p2Var;
        Object obj = this.b;
        if (!(obj == null) && !(obj instanceof y2)) {
            return false;
        }
        if (e) {
            p2Var = new p2(new CancellationException("Future.cancel() was called."), z);
        } else {
            p2Var = z ? p2.c : p2.d;
        }
        boolean z2 = false;
        while (true) {
            if (g.r(this, obj, p2Var)) {
                b(this);
                if (!(obj instanceof y2)) {
                    break;
                }
                lpi lpiVar = ((y2) obj).c;
                if (!(lpiVar instanceof h3)) {
                    lpiVar.cancel(z);
                    break;
                }
                this = (h3) lpiVar;
                obj = this.b;
                if (!(obj == null) && !(obj instanceof y2)) {
                    break;
                }
                z2 = true;
            } else {
                obj = this.b;
                if (!(obj instanceof y2)) {
                    return z2;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String f() {
        Object obj = this.b;
        if (obj instanceof y2) {
            StringBuilder sb = new StringBuilder("setFuture=[");
            lpi lpiVar = ((y2) obj).c;
            return u.p(sb, lpiVar == this ? "this future" : String.valueOf(lpiVar), "]");
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void g(f3 f3Var) {
        f3Var.a = null;
        while (true) {
            f3 f3Var2 = this.d;
            if (f3Var2 == f3.c) {
                return;
            }
            f3 f3Var3 = null;
            while (f3Var2 != null) {
                f3 f3Var4 = f3Var2.b;
                if (f3Var2.a != null) {
                    f3Var3 = f3Var2;
                } else if (f3Var3 != null) {
                    f3Var3.b = f3Var4;
                    if (f3Var3.a == null) {
                    }
                } else if (!g.s(this, f3Var2, f3Var4)) {
                }
                f3Var2 = f3Var4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        Object obj;
        f3 f3Var = f3.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            ea20.s();
            return null;
        }
        Object obj2 = this.b;
        if ((obj2 != null) && (!(obj2 instanceof y2))) {
            return d(obj2);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            f3 f3Var2 = this.d;
            if (f3Var2 != f3Var) {
                obj = null;
                f3 f3Var3 = new f3();
                while (true) {
                    jq6 jq6Var = g;
                    jq6Var.U(f3Var3, f3Var2);
                    if (jq6Var.s(this, f3Var2, f3Var3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                g(f3Var3);
                                ea20.s();
                                return null;
                            }
                            Object obj3 = this.b;
                            if ((obj3 != null) && (!(obj3 instanceof y2))) {
                                return d(obj3);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        g(f3Var3);
                        break;
                    }
                    f3Var2 = this.d;
                    if (f3Var2 == f3Var) {
                    }
                }
            }
            return d(this.b);
        }
        obj = null;
        while (nanos > 0) {
            Object obj4 = this.b;
            if ((obj4 != null) && (!(obj4 instanceof y2))) {
                return d(obj4);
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
        StringBuilder sbP = fbu.p(j, "Waited ", ServerSentEventKt.SPACE);
        sbP.append(timeUnit.toString().toLowerCase(locale));
        String string3 = sbP.toString();
        if (nanos + 1000 < 0) {
            String strConcat = string3.concat(" (plus ");
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strI = cy3.i(jConvert, strConcat, ServerSentEventKt.SPACE, lowerCase);
                if (z) {
                    strI = strI.concat(",");
                }
                strConcat = strI.concat(ServerSentEventKt.SPACE);
            }
            if (z) {
                strConcat = d6e.j(nanos2, strConcat, " nanoseconds ");
            }
            string3 = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(d6e.B(string3, " for ", string));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.b instanceof p2;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.b;
        return (!(obj instanceof y2)) & (obj != null);
    }

    @Override // defpackage.lpi
    public final void k(Runnable runnable, Executor executor) {
        executor.getClass();
        u2 u2Var = this.c;
        u2 u2Var2 = u2.d;
        if (u2Var != u2Var2) {
            u2 u2Var3 = new u2(runnable, executor);
            do {
                u2Var3.c = u2Var;
                if (g.q(this, u2Var, u2Var3)) {
                    return;
                } else {
                    u2Var = this.c;
                }
            } while (u2Var != u2Var2);
        }
        c(runnable, executor);
    }

    public final String toString() {
        String strF;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.b instanceof p2) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                strF = f();
            } catch (RuntimeException e2) {
                strF = "Exception thrown from implementation: " + e2.getClass();
            }
            if (strF != null && !strF.isEmpty()) {
                cy3.s(sb, "PENDING, info=[", strF, "]");
            } else if (isDone()) {
                a(sb);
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
        f3 f3Var = f3.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.b;
            if ((obj2 != null) & (!(obj2 instanceof y2))) {
                return d(obj2);
            }
            f3 f3Var2 = this.d;
            if (f3Var2 != f3Var) {
                f3 f3Var3 = new f3();
                do {
                    jq6 jq6Var = g;
                    jq6Var.U(f3Var3, f3Var2);
                    if (jq6Var.s(this, f3Var2, f3Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.b;
                            } else {
                                g(f3Var3);
                                ea20.s();
                                return null;
                            }
                        } while (!((obj != null) & (!(obj instanceof y2))));
                        return d(obj);
                    }
                    f3Var2 = this.d;
                } while (f3Var2 != f3Var);
            }
            return d(this.b);
        }
        ea20.s();
        return null;
    }
}
