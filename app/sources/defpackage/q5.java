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
public abstract class q5 implements lpi {
    public static final boolean e = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger f = Logger.getLogger(q5.class.getName());
    public static final psg g;
    public static final Object h;
    public volatile Object b;
    public volatile l5 c;
    public volatile p5 d;

    static {
        psg o5Var;
        try {
            o5Var = new m5(AtomicReferenceFieldUpdater.newUpdater(p5.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(p5.class, p5.class, "b"), AtomicReferenceFieldUpdater.newUpdater(q5.class, p5.class, DateTokenConverter.CONVERTER_KEY), AtomicReferenceFieldUpdater.newUpdater(q5.class, l5.class, "c"), AtomicReferenceFieldUpdater.newUpdater(q5.class, Object.class, "b"));
            th = null;
        } catch (Throwable th) {
            th = th;
            o5Var = new o5();
        }
        g = o5Var;
        if (th != null) {
            f.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static void c(q5 q5Var) {
        p5 p5Var;
        l5 l5Var;
        l5 l5Var2;
        l5 l5Var3;
        do {
            p5Var = q5Var.d;
        } while (!g.v(q5Var, p5Var, p5.c));
        while (true) {
            l5Var = null;
            if (p5Var == null) {
                break;
            }
            Thread thread = p5Var.a;
            if (thread != null) {
                p5Var.a = null;
                LockSupport.unpark(thread);
            }
            p5Var = p5Var.b;
        }
        q5Var.b();
        do {
            l5Var2 = q5Var.c;
        } while (!g.t(q5Var, l5Var2, l5.d));
        while (true) {
            l5Var3 = l5Var;
            l5Var = l5Var2;
            if (l5Var == null) {
                break;
            }
            l5Var2 = l5Var.c;
            l5Var.c = l5Var3;
        }
        while (l5Var3 != null) {
            l5 l5Var4 = l5Var3.c;
            Runnable runnable = l5Var3.a;
            if (runnable instanceof n5) {
                rbc.f();
                return;
            } else {
                d(runnable, l5Var3.b);
                l5Var3 = l5Var4;
            }
        }
    }

    public static void d(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            f.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    public static Object e(Object obj) throws ExecutionException {
        if (obj instanceof j5) {
            Throwable th = ((j5) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof k5) {
            throw new ExecutionException(((k5) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    public static Object f(lpi lpiVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = lpiVar.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public final void a(StringBuilder sb) {
        try {
            Object objF = f(this);
            sb.append("SUCCESS, result=[");
            sb.append(objF == this ? "this future" : String.valueOf(objF));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e3) {
            sb.append("FAILURE, cause=[");
            sb.append(e3.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        j5 j5Var;
        Object obj = this.b;
        if (obj == null) {
            if (e) {
                j5Var = new j5(new CancellationException("Future.cancel() was called."), z);
            } else {
                j5Var = z ? j5.c : j5.d;
            }
            if (g.u(this, obj, j5Var)) {
                c(this);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String g() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        Object obj;
        p5 p5Var = p5.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            ea20.s();
            return null;
        }
        Object obj2 = this.b;
        if (obj2 != null) {
            return e(obj2);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            p5 p5Var2 = this.d;
            if (p5Var2 != p5Var) {
                p5 p5Var3 = new p5();
                obj = null;
                while (true) {
                    psg psgVar = g;
                    psgVar.W(p5Var3, p5Var2);
                    if (psgVar.v(this, p5Var2, p5Var3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                h(p5Var3);
                                ea20.s();
                                return null;
                            }
                            Object obj3 = this.b;
                            if (obj3 != null) {
                                return e(obj3);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        h(p5Var3);
                        break;
                    }
                    p5Var2 = this.d;
                    if (p5Var2 == p5Var) {
                    }
                }
            }
            return e(this.b);
        }
        obj = null;
        while (nanos > 0) {
            Object obj4 = this.b;
            if (obj4 != null) {
                return e(obj4);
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

    public final void h(p5 p5Var) {
        p5Var.a = null;
        while (true) {
            p5 p5Var2 = this.d;
            if (p5Var2 == p5.c) {
                return;
            }
            p5 p5Var3 = null;
            while (p5Var2 != null) {
                p5 p5Var4 = p5Var2.b;
                if (p5Var2.a != null) {
                    p5Var3 = p5Var2;
                } else if (p5Var3 != null) {
                    p5Var3.b = p5Var4;
                    if (p5Var3.a == null) {
                    }
                } else if (!g.v(this, p5Var2, p5Var4)) {
                }
                p5Var2 = p5Var4;
            }
            return;
        }
    }

    public boolean i(Object obj) {
        if (obj == null) {
            obj = h;
        }
        if (!g.u(this, null, obj)) {
            return false;
        }
        c(this);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.b instanceof j5;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.b != null;
    }

    public boolean j(Throwable th) {
        th.getClass();
        if (!g.u(this, null, new k5(th))) {
            return false;
        }
        c(this);
        return true;
    }

    @Override // defpackage.lpi
    public final void k(Runnable runnable, Executor executor) {
        executor.getClass();
        l5 l5Var = this.c;
        l5 l5Var2 = l5.d;
        if (l5Var != l5Var2) {
            l5 l5Var3 = new l5(runnable, executor);
            do {
                l5Var3.c = l5Var;
                if (g.t(this, l5Var, l5Var3)) {
                    return;
                } else {
                    l5Var = this.c;
                }
            } while (l5Var != l5Var2);
        }
        d(runnable, executor);
    }

    public final String toString() {
        String strG;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.b instanceof j5) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                strG = g();
            } catch (RuntimeException e2) {
                strG = "Exception thrown from implementation: " + e2.getClass();
            }
            if (strG != null && !strG.isEmpty()) {
                cy3.s(sb, "PENDING, info=[", strG, "]");
            } else if (isDone()) {
                a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void b() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        p5 p5Var = p5.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.b;
            if (obj2 != null) {
                return e(obj2);
            }
            p5 p5Var2 = this.d;
            if (p5Var2 != p5Var) {
                p5 p5Var3 = new p5();
                do {
                    psg psgVar = g;
                    psgVar.W(p5Var3, p5Var2);
                    if (psgVar.v(this, p5Var2, p5Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.b;
                            } else {
                                h(p5Var3);
                                ea20.s();
                                return null;
                            }
                        } while (obj == null);
                        return e(obj);
                    }
                    p5Var2 = this.d;
                } while (p5Var2 != p5Var);
            }
            return e(this.b);
        }
        ea20.s();
        return null;
    }
}
