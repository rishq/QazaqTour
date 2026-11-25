package defpackage;

import io.ktor.sse.ServerSentEventKt;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class z450 extends nw40 {
    public r250 i;
    public ScheduledFuture j;

    public static Object c(Object obj) throws ExecutionException {
        if (obj instanceof uv40) {
            Throwable th = ((uv40) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (!(obj instanceof xv40)) {
            if (obj == nw40.e) {
                return null;
            }
            return obj;
        }
        Throwable th2 = ((xv40) obj).a;
        if (th2 != null) {
            throw new ExecutionException(th2);
        }
        nw40.f.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(xv40.c.a);
    }

    public static boolean e(Object obj) {
        return !(obj instanceof vv40);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object g(r250 r250Var) {
        Object obj;
        Throwable thA;
        if (r250Var instanceof z450) {
            Object uv40Var = ((z450) r250Var).b;
            if (uv40Var instanceof uv40) {
                uv40 uv40Var2 = (uv40) uv40Var;
                if (uv40Var2.a) {
                    Throwable th = uv40Var2.b;
                    uv40Var = th != null ? new uv40(th, false) : uv40.d;
                }
            }
            Objects.requireNonNull(uv40Var);
            return uv40Var;
        }
        if ((r250Var instanceof k550) && (thA = ((k550) r250Var).a()) != null) {
            return new xv40(thA);
        }
        boolean zIsCancelled = r250Var.isCancelled();
        boolean z = true;
        if ((!nw40.g) && zIsCancelled) {
            uv40 uv40Var3 = uv40.d;
            Objects.requireNonNull(uv40Var3);
            return uv40Var3;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    try {
                        obj = r250Var.get();
                        break;
                    } catch (Error e) {
                        e = e;
                        return new xv40(e);
                    }
                } catch (InterruptedException unused) {
                    z2 = z;
                } catch (Throwable th2) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            } catch (Error | Exception e2) {
                e = e2;
                return new xv40(e);
            } catch (CancellationException e3) {
                return !zIsCancelled ? new xv40(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(r250Var)), e3)) : new uv40(e3, false);
            } catch (ExecutionException e4) {
                return zIsCancelled ? new uv40(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(r250Var)), e4), false) : new xv40(e4.getCause());
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        if (zIsCancelled) {
            return new uv40(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(r250Var))), false);
        }
        return obj == null ? nw40.e : obj;
    }

    public static void i(z450 z450Var) {
        yv40 yv40Var = null;
        while (true) {
            for (kw40 kw40VarD = nw40.h.d(z450Var); kw40VarD != null; kw40VarD = kw40VarD.b) {
                Thread thread = kw40VarD.a;
                if (thread != null) {
                    kw40VarD.a = null;
                    LockSupport.unpark(thread);
                }
            }
            r250 r250Var = z450Var.i;
            if ((z450Var.b instanceof uv40) & (r250Var != null)) {
                Object obj = z450Var.b;
                r250Var.cancel((obj instanceof uv40) && ((uv40) obj).a);
            }
            ScheduledFuture scheduledFuture = z450Var.j;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            z450Var.i = null;
            z450Var.j = null;
            yv40 yv40Var2 = yv40Var;
            yv40 yv40VarB = nw40.h.b(z450Var);
            yv40 yv40Var3 = yv40Var2;
            while (yv40VarB != null) {
                yv40 yv40Var4 = yv40VarB.c;
                yv40VarB.c = yv40Var3;
                yv40Var3 = yv40VarB;
                yv40VarB = yv40Var4;
            }
            while (yv40Var3 != null) {
                Runnable runnable = yv40Var3.a;
                yv40 yv40Var5 = yv40Var3.c;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof vv40) {
                    vv40 vv40Var = (vv40) runnable2;
                    z450Var = vv40Var.b;
                    if (z450Var.b != vv40Var) {
                        continue;
                    } else if (nw40.h.j(z450Var, vv40Var, g(vv40Var.c))) {
                        yv40Var = yv40Var5;
                    }
                } else {
                    Executor executor = yv40Var3.b;
                    Objects.requireNonNull(executor);
                    j(runnable2, executor);
                }
                yv40Var3 = yv40Var5;
            }
            return;
        }
    }

    public static void j(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            nw40.f.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", u.j("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override // defpackage.k550
    public final Throwable a() {
        if (!(this instanceof z450)) {
            return null;
        }
        Object obj = this.b;
        if (obj instanceof xv40) {
            return ((xv40) obj).a;
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        uv40 uv40Var;
        Object obj = this.b;
        if (!(obj instanceof vv40) && !(obj == null)) {
            return false;
        }
        if (nw40.g) {
            uv40Var = new uv40(new CancellationException("Future.cancel() was called."), z);
        } else {
            uv40Var = z ? uv40.c : uv40.d;
            Objects.requireNonNull(uv40Var);
        }
        boolean z2 = false;
        while (true) {
            if (nw40.h.j(this, obj, uv40Var)) {
                i(this);
                if (obj instanceof vv40) {
                    r250 r250Var = ((vv40) obj).c;
                    if (r250Var instanceof z450) {
                        this = (z450) r250Var;
                        obj = this.b;
                        if ((obj == null) | (obj instanceof vv40)) {
                            z2 = true;
                        }
                    } else {
                        r250Var.cancel(z);
                    }
                }
                return true;
            }
            obj = this.b;
            if (e(obj)) {
                return z2;
            }
        }
    }

    public final String d() {
        r250 r250Var = this.i;
        ScheduledFuture scheduledFuture = this.j;
        if (r250Var == null) {
            return null;
        }
        String strB = d6e.B("inputFuture=[", r250Var.toString(), "]");
        if (scheduledFuture != null) {
            long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
            if (delay > 0) {
                return strB + ", remaining delay=[" + delay + " ms]";
            }
        }
        return strB;
    }

    public final void f(l450 l450Var) {
        if (nw40.h.j(this, null, new xv40(l450Var))) {
            i(this);
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long j2;
        Object obj;
        kw40 kw40Var = kw40.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            ea20.s();
            return null;
        }
        Object obj2 = this.b;
        if ((obj2 != null) && e(obj2)) {
            return c(obj2);
        }
        long j3 = 0;
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            kw40 kw40Var2 = this.d;
            if (kw40Var2 != kw40Var) {
                obj = null;
                kw40 kw40Var3 = new kw40();
                while (true) {
                    gw40 gw40Var = nw40.h;
                    gw40Var.f(kw40Var3, kw40Var2);
                    if (gw40Var.k(this, kw40Var2, kw40Var3)) {
                        j2 = j3;
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                b(kw40Var3);
                                ea20.s();
                                return null;
                            }
                            Object obj3 = this.b;
                            if ((obj3 != null) && e(obj3)) {
                                return c(obj3);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        b(kw40Var3);
                        break;
                    }
                    long j4 = j3;
                    kw40 kw40Var4 = this.d;
                    if (kw40Var4 != kw40Var) {
                        kw40Var2 = kw40Var4;
                        j3 = j4;
                    }
                }
            }
            Object obj4 = this.b;
            Objects.requireNonNull(obj4);
            return c(obj4);
        }
        j2 = 0;
        obj = null;
        while (nanos > j2) {
            Object obj5 = this.b;
            if ((obj5 != null) && e(obj5)) {
                return c(obj5);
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
        if (nanos + 1000 < j2) {
            String strConcat = strI.concat(" (plus ");
            long j5 = -nanos;
            long jConvert = timeUnit.convert(j5, TimeUnit.NANOSECONDS);
            long nanos2 = j5 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == j2 || nanos2 > 1000;
            if (jConvert > j2) {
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

    public final void h(StringBuilder sb) {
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
            } catch (ExecutionException e) {
                sb.append("FAILURE, cause=[");
                sb.append(e.getCause());
                sb.append("]");
                return;
            } catch (Exception e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        if (obj == null) {
            sb.append("null");
        } else if (obj == this) {
            sb.append("this future");
        } else {
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
        sb.append("]");
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.b instanceof uv40;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.b;
        return (obj != null) & e(obj);
    }

    @Override // defpackage.r250
    public final void l(Runnable runnable, Executor executor) {
        yv40 yv40Var;
        yv40 yv40Var2 = yv40.d;
        uhj.X(executor, "Executor was null.");
        if (!isDone() && (yv40Var = this.c) != yv40Var2) {
            yv40 yv40Var3 = new yv40(runnable, executor);
            do {
                yv40Var3.c = yv40Var;
                if (nw40.h.i(this, yv40Var, yv40Var3)) {
                    return;
                } else {
                    yv40Var = this.c;
                }
            } while (yv40Var != yv40Var2);
        }
        j(runnable, executor);
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (this.b instanceof uv40) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            h(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.b;
            if (obj instanceof vv40) {
                sb.append(", setFuture=[");
                r250 r250Var = ((vv40) obj).c;
                try {
                    if (r250Var == this) {
                        sb.append("this future");
                    } else {
                        sb.append(r250Var);
                    }
                } catch (Throwable th) {
                    if ((th instanceof Error) && !(th instanceof StackOverflowError)) {
                        throw th;
                    }
                    sb.append("Exception thrown from implementation: ");
                    sb.append(th.getClass());
                }
                sb.append("]");
            } else {
                try {
                    strConcat = d();
                    if (strConcat == null || strConcat.isEmpty()) {
                        strConcat = null;
                    }
                } catch (Throwable th2) {
                    if ((th2 instanceof Error) && !(th2 instanceof StackOverflowError)) {
                        throw th2;
                    }
                    strConcat = "Exception thrown from implementation: ".concat(String.valueOf(th2.getClass()));
                }
                if (strConcat != null) {
                    cy3.s(sb, ", info=[", strConcat, "]");
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                h(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        kw40 kw40Var = kw40.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.b;
            if ((obj2 != null) & e(obj2)) {
                return c(obj2);
            }
            kw40 kw40Var2 = this.d;
            if (kw40Var2 != kw40Var) {
                kw40 kw40Var3 = new kw40();
                do {
                    gw40 gw40Var = nw40.h;
                    gw40Var.f(kw40Var3, kw40Var2);
                    if (gw40Var.k(this, kw40Var2, kw40Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.b;
                            } else {
                                b(kw40Var3);
                                ea20.s();
                                return null;
                            }
                        } while (!((obj != null) & e(obj)));
                        return c(obj);
                    }
                    kw40Var2 = this.d;
                } while (kw40Var2 != kw40Var);
            }
            Object obj3 = this.b;
            Objects.requireNonNull(obj3);
            return c(obj3);
        }
        ea20.s();
        return null;
    }
}
