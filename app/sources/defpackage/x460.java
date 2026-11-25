package defpackage;

import io.ktor.sse.ServerSentEventKt;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class x460 implements lpi {
    public static final boolean e;
    public static final i1i f;
    public static final a050 g;
    public static final Object h;
    public volatile Object b;
    public volatile q460 c;
    public volatile w460 d;

    static {
        boolean z;
        a050 s460Var;
        Throwable th;
        Throwable th2;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        e = z;
        f = new i1i(x460.class, (byte) 3);
        Throwable th3 = null;
        try {
            s460Var = new v460();
            th = null;
            th2 = null;
        } catch (Error | Exception e2) {
            try {
                s460Var = new n460();
            } catch (Error | Exception e3) {
                th3 = e3;
                s460Var = new s460();
            }
            th = th3;
            th2 = e2;
        }
        g = s460Var;
        if (th != null) {
            i1i i1iVar = f;
            Logger loggerC = i1iVar.c();
            Level level = Level.SEVERE;
            loggerC.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            i1iVar.c().logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static final Object a(Object obj) throws ExecutionException {
        if (obj instanceof o460) {
            Throwable th = ((o460) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof p460) {
            throw new ExecutionException(((p460) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    public static Object f(lpi lpiVar) {
        Object obj;
        Throwable thG;
        if (lpiVar instanceof t460) {
            Object o460Var = ((x460) lpiVar).b;
            if (o460Var instanceof o460) {
                o460 o460Var2 = (o460) o460Var;
                if (o460Var2.a) {
                    Throwable th = o460Var2.b;
                    o460Var = th != null ? new o460(th, false) : o460.d;
                }
            }
            Objects.requireNonNull(o460Var);
            return o460Var;
        }
        if ((lpiVar instanceof x460) && (thG = ((x460) lpiVar).g()) != null) {
            return new p460(thG);
        }
        boolean zIsCancelled = lpiVar.isCancelled();
        boolean z = true;
        if ((!e) && zIsCancelled) {
            o460 o460Var3 = o460.d;
            Objects.requireNonNull(o460Var3);
            return o460Var3;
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
                        return new p460(e);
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
                return new p460(e);
            } catch (CancellationException e4) {
                return !zIsCancelled ? new p460(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(lpiVar)), e4)) : new o460(e4, false);
            } catch (ExecutionException e5) {
                return zIsCancelled ? new o460(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(lpiVar)), e5), false) : new p460(e5.getCause());
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        if (zIsCancelled) {
            return new o460(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(lpiVar))), false);
        }
        return obj == null ? h : obj;
    }

    public static void o(x460 x460Var, boolean z) {
        q460 q460Var = null;
        while (true) {
            for (w460 w460VarC = g.c(x460Var); w460VarC != null; w460VarC = w460VarC.b) {
                Thread thread = w460VarC.a;
                if (thread != null) {
                    w460VarC.a = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z) {
                x460Var.h();
            }
            x460Var.c();
            q460 q460Var2 = q460Var;
            q460 q460VarA = g.a(x460Var);
            q460 q460Var3 = q460Var2;
            while (q460VarA != null) {
                q460 q460Var4 = q460VarA.c;
                q460VarA.c = q460Var3;
                q460Var3 = q460VarA;
                q460VarA = q460Var4;
            }
            while (q460Var3 != null) {
                q460Var = q460Var3.c;
                Runnable runnable = q460Var3.a;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof r460) {
                    r460 r460Var = (r460) runnable2;
                    x460Var = r460Var.b;
                    if (x460Var.b == r460Var) {
                        if (g.h(x460Var, r460Var, f(r460Var.c))) {
                            z = false;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = q460Var3.b;
                    Objects.requireNonNull(executor);
                    p(runnable2, executor);
                }
                q460Var3 = q460Var;
            }
            return;
        }
    }

    public static void p(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e2) {
            f.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", u.j("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String b() {
        if (this instanceof ScheduledFuture) {
            return d6e.j(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        o460 o460Var;
        Object obj = this.b;
        if (!(obj instanceof r460) && !(obj == null)) {
            return false;
        }
        if (e) {
            o460Var = new o460(new CancellationException("Future.cancel() was called."), z);
        } else {
            o460Var = z ? o460.c : o460.d;
            Objects.requireNonNull(o460Var);
        }
        boolean z2 = false;
        while (true) {
            if (g.h(this, obj, o460Var)) {
                o(this, z);
                if (obj instanceof r460) {
                    lpi lpiVar = ((r460) obj).c;
                    if (lpiVar instanceof t460) {
                        this = (x460) lpiVar;
                        obj = this.b;
                        if ((obj == null) | (obj instanceof r460)) {
                            z2 = true;
                        }
                    } else {
                        lpiVar.cancel(z);
                    }
                }
                return true;
            }
            obj = this.b;
            if (!(obj instanceof r460)) {
                return z2;
            }
        }
    }

    public boolean d(Object obj) {
        if (obj == null) {
            obj = h;
        }
        if (!g.h(this, null, obj)) {
            return false;
        }
        o(this, false);
        return true;
    }

    public boolean e(Throwable th) {
        th.getClass();
        if (!g.h(this, null, new p460(th))) {
            return false;
        }
        o(this, false);
        return true;
    }

    public final Throwable g() {
        if (!(this instanceof t460)) {
            return null;
        }
        Object obj = this.b;
        if (obj instanceof p460) {
            return ((p460) obj).a;
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        boolean z;
        long j2;
        Object obj;
        w460 w460Var = w460.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            ea20.s();
            return null;
        }
        Object obj2 = this.b;
        boolean z2 = true;
        if ((obj2 != null) && (!(obj2 instanceof r460))) {
            return a(obj2);
        }
        long j3 = 0;
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            w460 w460Var2 = this.d;
            if (w460Var2 != w460Var) {
                obj = null;
                w460 w460Var3 = new w460();
                while (true) {
                    a050 a050Var = g;
                    a050Var.e(w460Var3, w460Var2);
                    if (a050Var.i(this, w460Var2, w460Var3)) {
                        z = z2;
                        j2 = j3;
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                q(w460Var3);
                                ea20.s();
                                return null;
                            }
                            Object obj3 = this.b;
                            if ((obj3 != null ? z : false) && ((obj3 instanceof r460) ^ z)) {
                                return a(obj3);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        q(w460Var3);
                        break;
                    }
                    boolean z3 = z2;
                    long j4 = j3;
                    w460 w460Var4 = this.d;
                    if (w460Var4 != w460Var) {
                        z2 = z3;
                        w460Var2 = w460Var4;
                        j3 = j4;
                    }
                }
            }
            Object obj4 = this.b;
            Objects.requireNonNull(obj4);
            return a(obj4);
        }
        z = true;
        j2 = 0;
        obj = null;
        while (nanos > j2) {
            Object obj5 = this.b;
            if ((obj5 != null ? z : false) && ((obj5 instanceof r460) ^ z)) {
                return a(obj5);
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
            if (jConvert != j2 && nanos2 <= 1000) {
                z = false;
            }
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

    public final void i(Future future) {
        if ((future != null) && (this.b instanceof o460)) {
            future.cancel(m());
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.b instanceof o460;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object obj = this.b;
        return (obj != null) & (!(obj instanceof r460));
    }

    public final void j(lpi lpiVar) {
        p460 p460Var;
        lpiVar.getClass();
        Object obj = this.b;
        if (obj == null) {
            if (lpiVar.isDone()) {
                if (g.h(this, null, f(lpiVar))) {
                    o(this, false);
                    return;
                }
                return;
            }
            r460 r460Var = new r460(this, lpiVar);
            if (g.h(this, null, r460Var)) {
                try {
                    lpiVar.k(r460Var, y560.zza);
                    return;
                } catch (Throwable th) {
                    try {
                        p460Var = new p460(th);
                    } catch (Error | Exception unused) {
                        p460Var = p460.b;
                    }
                    g.h(this, r460Var, p460Var);
                    return;
                }
            }
            obj = this.b;
        }
        if (obj instanceof o460) {
            lpiVar.cancel(((o460) obj).a);
        }
    }

    @Override // defpackage.lpi
    public void k(Runnable runnable, Executor executor) {
        q460 q460Var;
        q460 q460Var2 = q460.d;
        oz50.e(runnable, "Runnable was null.");
        oz50.e(executor, "Executor was null.");
        if (!isDone() && (q460Var = this.c) != q460Var2) {
            q460 q460Var3 = new q460(runnable, executor);
            do {
                q460Var3.c = q460Var;
                if (g.g(this, q460Var, q460Var3)) {
                    return;
                } else {
                    q460Var = this.c;
                }
            } while (q460Var != q460Var2);
        }
        p(runnable, executor);
    }

    public final boolean m() {
        Object obj = this.b;
        return (obj instanceof o460) && ((o460) obj).a;
    }

    public final void n(StringBuilder sb) {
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

    public final void q(w460 w460Var) {
        w460Var.a = null;
        while (true) {
            w460 w460Var2 = this.d;
            if (w460Var2 != w460.c) {
                w460 w460Var3 = null;
                while (w460Var2 != null) {
                    w460 w460Var4 = w460Var2.b;
                    if (w460Var2.a != null) {
                        w460Var3 = w460Var2;
                    } else if (w460Var3 != null) {
                        w460Var3.b = w460Var4;
                        if (w460Var3.a == null) {
                        }
                    } else if (!g.i(this, w460Var2, w460Var4)) {
                    }
                    w460Var2 = w460Var4;
                }
                return;
            }
            return;
        }
    }

    public String toString() {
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
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            n(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.b;
            if (obj instanceof r460) {
                sb.append(", setFuture=[");
                lpi lpiVar = ((r460) obj).c;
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
                    strConcat = b();
                    if (nz50.c(strConcat)) {
                        strConcat = null;
                    }
                } catch (Exception | StackOverflowError e4) {
                    strConcat = "Exception thrown from implementation: ".concat(String.valueOf(e4.getClass()));
                }
                if (strConcat != null) {
                    cy3.s(sb, ", info=[", strConcat, "]");
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                n(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void c() {
    }

    public void h() {
    }

    @Override // java.util.concurrent.Future
    public Object get() throws InterruptedException {
        Object obj;
        w460 w460Var = w460.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.b;
            if ((obj2 != null) & (!(obj2 instanceof r460))) {
                return a(obj2);
            }
            w460 w460Var2 = this.d;
            if (w460Var2 != w460Var) {
                w460 w460Var3 = new w460();
                do {
                    a050 a050Var = g;
                    a050Var.e(w460Var3, w460Var2);
                    if (a050Var.i(this, w460Var2, w460Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.b;
                            } else {
                                q(w460Var3);
                                ea20.s();
                                return null;
                            }
                        } while (!((obj != null) & (!(obj instanceof r460))));
                        return a(obj);
                    }
                    w460Var2 = this.d;
                } while (w460Var2 != w460Var);
            }
            Object obj3 = this.b;
            Objects.requireNonNull(obj3);
            return a(obj3);
        }
        ea20.s();
        return null;
    }
}
