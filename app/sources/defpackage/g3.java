package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import io.ktor.sse.ServerSentEventKt;
import java.util.Locale;
import java.util.Objects;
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
public abstract class g3 implements lpi {
    public static final boolean e;
    public static final i1i f;
    public static final d0f g;
    public static final Object h;
    public volatile Object b;
    public volatile t2 c;
    public volatile e3 d;

    static {
        boolean z;
        Throwable th;
        d0f z2Var;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        e = z;
        f = new i1i(g3.class, (byte) 0);
        Throwable th2 = null;
        try {
            z2Var = new d3();
            th = null;
        } catch (Error | Exception e2) {
            th = e2;
            try {
                z2Var = new v2(AtomicReferenceFieldUpdater.newUpdater(e3.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(e3.class, e3.class, "b"), AtomicReferenceFieldUpdater.newUpdater(g3.class, e3.class, DateTokenConverter.CONVERTER_KEY), AtomicReferenceFieldUpdater.newUpdater(g3.class, t2.class, "c"), AtomicReferenceFieldUpdater.newUpdater(g3.class, Object.class, "b"));
            } catch (Error | Exception e3) {
                th2 = e3;
                z2Var = new z2();
            }
        }
        g = z2Var;
        if (th2 != null) {
            i1i i1iVar = f;
            Logger loggerB = i1iVar.b();
            Level level = Level.SEVERE;
            loggerB.log(level, "UnsafeAtomicHelper is broken!", th);
            i1iVar.b().log(level, "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(g3 g3Var, boolean z) {
        t2 t2Var = null;
        while (true) {
            for (e3 e3VarT = g.T(g3Var); e3VarT != null; e3VarT = e3VarT.b) {
                Thread thread = e3VarT.a;
                if (thread != null) {
                    e3VarT.a = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z) {
                z = false;
            }
            g3Var.b();
            t2 t2Var2 = t2Var;
            t2 t2VarS = g.S(g3Var);
            t2 t2Var3 = t2Var2;
            while (t2VarS != null) {
                t2 t2Var4 = t2VarS.c;
                t2VarS.c = t2Var3;
                t2Var3 = t2VarS;
                t2VarS = t2Var4;
            }
            while (t2Var3 != null) {
                t2Var = t2Var3.c;
                Runnable runnable = t2Var3.a;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof x2) {
                    x2 x2Var = (x2) runnable2;
                    g3Var = x2Var.b;
                    if (g3Var.b == x2Var) {
                        if (g.G(g3Var, x2Var, g(x2Var.c))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = t2Var3.b;
                    Objects.requireNonNull(executor);
                    e(runnable2, executor);
                }
                t2Var3 = t2Var;
            }
            return;
        }
    }

    public static void e(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e2) {
            f.b().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    public static Object f(Object obj) throws ExecutionException {
        if (obj instanceof o2) {
            Throwable th = ((o2) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof r2) {
            throw new ExecutionException(((r2) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    public static Object g(lpi lpiVar) {
        Object obj;
        Throwable th;
        if (lpiVar instanceof b3) {
            Object o2Var = ((g3) lpiVar).b;
            if (o2Var instanceof o2) {
                o2 o2Var2 = (o2) o2Var;
                if (o2Var2.a) {
                    o2Var = o2Var2.b != null ? new o2(o2Var2.b, false) : o2.d;
                }
            }
            Objects.requireNonNull(o2Var);
            return o2Var;
        }
        if (lpiVar instanceof g3) {
            g3 g3Var = (g3) lpiVar;
            if (g3Var instanceof b3) {
                Object obj2 = g3Var.b;
                if (obj2 instanceof r2) {
                    th = ((r2) obj2).a;
                } else {
                    th = null;
                }
            } else {
                th = null;
            }
            if (th != null) {
                return new r2(th);
            }
        }
        boolean zIsCancelled = lpiVar.isCancelled();
        boolean z = true;
        if ((!e) && zIsCancelled) {
            o2 o2Var3 = o2.d;
            Objects.requireNonNull(o2Var3);
            return o2Var3;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    try {
                        obj = lpiVar.get();
                        break;
                    } catch (Error e2) {
                        e = e2;
                        return new r2(e);
                    }
                } catch (InterruptedException unused) {
                    z2 = z;
                } catch (Throwable th2) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            } catch (Error | Exception e3) {
                e = e3;
                return new r2(e);
            } catch (CancellationException e4) {
                if (zIsCancelled) {
                    return new o2(e4, false);
                }
                return new r2(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + lpiVar, e4));
            } catch (ExecutionException e5) {
                if (!zIsCancelled) {
                    return new r2(e5.getCause());
                }
                return new o2(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + lpiVar, e5), false);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        if (!zIsCancelled) {
            return obj == null ? h : obj;
        }
        return new o2(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + lpiVar), false);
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
            } catch (ExecutionException e2) {
                sb.append("FAILURE, cause=[");
                sb.append(e2.getCause());
                sb.append("]");
                return;
            } catch (Exception e3) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e3.getClass());
                sb.append(" thrown from get()]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        c(sb, obj);
        sb.append("]");
    }

    public final void c(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append("null");
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        o2 o2Var;
        Object obj = this.b;
        if (!(obj == null) && !(obj instanceof x2)) {
            return false;
        }
        if (e) {
            o2Var = new o2(new CancellationException("Future.cancel() was called."), z);
        } else {
            o2Var = z ? o2.c : o2.d;
            Objects.requireNonNull(o2Var);
        }
        boolean z2 = false;
        while (true) {
            if (g.G(this, obj, o2Var)) {
                d(this, z);
                if (obj instanceof x2) {
                    lpi lpiVar = ((x2) obj).c;
                    if (lpiVar instanceof b3) {
                        this = (g3) lpiVar;
                        obj = this.b;
                        if ((obj == null) | (obj instanceof x2)) {
                            z2 = true;
                        }
                    } else {
                        lpiVar.cancel(z);
                    }
                }
                return true;
            }
            obj = this.b;
            if (!(obj instanceof x2)) {
                return z2;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        boolean z;
        long j2;
        Object obj;
        e3 e3Var = e3.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            ea20.s();
            return null;
        }
        Object obj2 = this.b;
        boolean z2 = true;
        if ((obj2 != null) && (!(obj2 instanceof x2))) {
            return f(obj2);
        }
        long j3 = 0;
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            e3 e3Var2 = this.d;
            if (e3Var2 != e3Var) {
                obj = null;
                e3 e3Var3 = new e3();
                while (true) {
                    d0f d0fVar = g;
                    d0fVar.S0(e3Var3, e3Var2);
                    if (d0fVar.H(this, e3Var2, e3Var3)) {
                        z = z2;
                        j2 = j3;
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                i(e3Var3);
                                ea20.s();
                                return null;
                            }
                            Object obj3 = this.b;
                            if ((obj3 != null ? z : false) && ((obj3 instanceof x2) ^ z)) {
                                return f(obj3);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        i(e3Var3);
                        break;
                    }
                    boolean z3 = z2;
                    long j4 = j3;
                    e3 e3Var4 = this.d;
                    if (e3Var4 != e3Var) {
                        z2 = z3;
                        e3Var2 = e3Var4;
                        j3 = j4;
                    }
                }
            }
            Object obj4 = this.b;
            Objects.requireNonNull(obj4);
            return f(obj4);
        }
        z = true;
        j2 = 0;
        obj = null;
        while (nanos > j2) {
            Object obj5 = this.b;
            if ((obj5 != null ? z : false) && ((obj5 instanceof x2) ^ z)) {
                return f(obj5);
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
        if (nanos + 1000 < j2) {
            String strConcat = string3.concat(" (plus ");
            long j5 = -nanos;
            long jConvert = timeUnit.convert(j5, TimeUnit.NANOSECONDS);
            long nanos2 = j5 - timeUnit.toNanos(jConvert);
            boolean z4 = (jConvert == j2 || nanos2 > 1000) ? z : false;
            if (jConvert > j2) {
                String strI = cy3.i(jConvert, strConcat, ServerSentEventKt.SPACE, lowerCase);
                if (z4) {
                    strI = strI.concat(",");
                }
                strConcat = strI.concat(ServerSentEventKt.SPACE);
            }
            if (z4) {
                strConcat = d6e.j(nanos2, strConcat, " nanoseconds ");
            }
            string3 = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(d6e.B(string3, " for ", string));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String h() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void i(e3 e3Var) {
        e3Var.a = null;
        while (true) {
            e3 e3Var2 = this.d;
            if (e3Var2 == e3.c) {
                return;
            }
            e3 e3Var3 = null;
            while (e3Var2 != null) {
                e3 e3Var4 = e3Var2.b;
                if (e3Var2.a != null) {
                    e3Var3 = e3Var2;
                } else if (e3Var3 != null) {
                    e3Var3.b = e3Var4;
                    if (e3Var3.a == null) {
                    }
                } else if (!g.H(this, e3Var2, e3Var4)) {
                }
                e3Var2 = e3Var4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.b instanceof o2;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object obj = this.b;
        return (!(obj instanceof x2)) & (obj != null);
    }

    public boolean j(Throwable th) {
        th.getClass();
        if (!g.G(this, null, new r2(th))) {
            return false;
        }
        d(this, false);
        return true;
    }

    @Override // defpackage.lpi
    public void k(Runnable runnable, Executor executor) {
        t2 t2Var;
        t2 t2Var2 = t2.d;
        ln1.B(executor, "Executor was null.");
        if (!isDone() && (t2Var = this.c) != t2Var2) {
            t2 t2Var3 = new t2(runnable, executor);
            do {
                t2Var3.c = t2Var;
                if (g.F(this, t2Var, t2Var3)) {
                    return;
                } else {
                    t2Var = this.c;
                }
            } while (t2Var != t2Var2);
        }
        e(runnable, executor);
    }

    public final String toString() {
        String strH;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.b;
            if (obj instanceof x2) {
                sb.append(", setFuture=[");
                lpi lpiVar = ((x2) obj).c;
                try {
                    if (lpiVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(lpiVar);
                    }
                } catch (Exception e2) {
                    e = e2;
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e.getClass());
                } catch (StackOverflowError e3) {
                    e = e3;
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e.getClass());
                }
                sb.append("]");
            } else {
                try {
                    strH = h();
                    if (strH == null || strH.isEmpty()) {
                        strH = null;
                    }
                } catch (Exception | StackOverflowError e4) {
                    strH = "Exception thrown from implementation: " + e4.getClass();
                }
                if (strH != null) {
                    cy3.s(sb, ", info=[", strH, "]");
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                a(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void b() {
    }

    @Override // java.util.concurrent.Future
    public Object get() throws InterruptedException {
        Object obj;
        e3 e3Var = e3.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.b;
            if ((obj2 != null) & (!(obj2 instanceof x2))) {
                return f(obj2);
            }
            e3 e3Var2 = this.d;
            if (e3Var2 != e3Var) {
                e3 e3Var3 = new e3();
                do {
                    d0f d0fVar = g;
                    d0fVar.S0(e3Var3, e3Var2);
                    if (d0fVar.H(this, e3Var2, e3Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.b;
                            } else {
                                i(e3Var3);
                                ea20.s();
                                return null;
                            }
                        } while (!((obj != null) & (!(obj instanceof x2))));
                        return f(obj);
                    }
                    e3Var2 = this.d;
                } while (e3Var2 != e3Var);
            }
            Object obj3 = this.b;
            Objects.requireNonNull(obj3);
            return f(obj3);
        }
        ea20.s();
        return null;
    }
}
