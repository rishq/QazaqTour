package defpackage;

import com.google.android.gms.tasks.Task;
import io.ktor.sse.ServerSentEventKt;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sq40 extends xr60 {
    public Task i;

    public static Object b(Object obj) throws ExecutionException {
        if (obj instanceof ep60) {
            Throwable th = ((ep60) obj).a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof fp60) {
            throw new ExecutionException(((fp60) obj).a);
        }
        if (obj == xr60.e) {
            return null;
        }
        return obj;
    }

    public static Object c(sq40 sq40Var) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = sq40Var.get();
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

    public static void d(sq40 sq40Var) {
        for (tr60 tr60VarG = xr60.h.g(sq40Var); tr60VarG != null; tr60VarG = tr60VarG.b) {
            Thread thread = tr60VarG.a;
            if (thread != null) {
                tr60VarG.a = null;
                LockSupport.unpark(thread);
            }
        }
        sq40Var.i = null;
        gp60 gp60VarH = xr60.h.h(sq40Var);
        gp60 gp60Var = null;
        while (gp60VarH != null) {
            gp60 gp60Var2 = gp60VarH.a;
            gp60VarH.a = gp60Var;
            gp60Var = gp60VarH;
            gp60VarH = gp60Var2;
        }
        if (gp60Var != null) {
            throw null;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        ep60 ep60Var;
        Object obj = this.b;
        if (obj != null) {
            return false;
        }
        if (xr60.g) {
            ep60Var = new ep60(z, new CancellationException("Future.cancel() was called."));
        } else {
            ep60Var = z ? ep60.b : ep60.c;
            Objects.requireNonNull(ep60Var);
        }
        if (!xr60.h.k(this, obj, ep60Var)) {
            return false;
        }
        d(this);
        return true;
    }

    public final void e(StringBuilder sb) {
        try {
            Object objC = c(this);
            sb.append("SUCCESS, result=[");
            if (objC == null) {
                sb.append("null");
            } else if (objC == this) {
                sb.append("this future");
            } else {
                sb.append(objC.getClass().getName());
                sb.append("@");
                sb.append(Integer.toHexString(System.identityHashCode(objC)));
            }
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (ExecutionException e) {
            sb.append("FAILURE, cause=[");
            sb.append(e.getCause());
            sb.append("]");
        } catch (Exception e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        Object obj;
        tr60 tr60Var = tr60.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            ea20.s();
            return null;
        }
        Object obj2 = this.b;
        if (obj2 != null) {
            return b(obj2);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            tr60 tr60Var2 = this.d;
            if (tr60Var2 != tr60Var) {
                tr60 tr60Var3 = new tr60();
                obj = null;
                while (true) {
                    oz50 oz50Var = xr60.h;
                    oz50Var.d(tr60Var3, tr60Var2);
                    if (oz50Var.f(this, tr60Var2, tr60Var3)) {
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                a(tr60Var3);
                                ea20.s();
                                return null;
                            }
                            Object obj3 = this.b;
                            if (obj3 != null) {
                                return b(obj3);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        a(tr60Var3);
                        break;
                    }
                    tr60Var2 = this.d;
                    if (tr60Var2 == tr60Var) {
                    }
                }
            }
            Object obj4 = this.b;
            Objects.requireNonNull(obj4);
            return b(obj4);
        }
        obj = null;
        while (nanos > 0) {
            Object obj5 = this.b;
            if (obj5 != null) {
                return b(obj5);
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
        String lowerCase2 = timeUnit.toString().toLowerCase(locale);
        StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 8 + String.valueOf(lowerCase2).length());
        u.B(j, "Waited ", ServerSentEventKt.SPACE, sb);
        sb.append(lowerCase2);
        String string3 = sb.toString();
        if (nanos + 1000 < 0) {
            String strConcat = string3.concat(" (plus ");
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(jConvert).length() + strConcat.length() + 1 + String.valueOf(lowerCase).length());
                u.B(jConvert, strConcat, ServerSentEventKt.SPACE, sb2);
                sb2.append(lowerCase);
                String string4 = sb2.toString();
                if (z) {
                    string4 = string4.concat(",");
                }
                strConcat = string4.concat(ServerSentEventKt.SPACE);
            }
            if (z) {
                strConcat = hza.c(nanos2, strConcat, " nanoseconds ", new StringBuilder(String.valueOf(nanos2).length() + strConcat.length() + 13));
            }
            string3 = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(u.q(new StringBuilder(string3.length() + 5 + string.length()), string3, " for ", string));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.b instanceof ep60;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.b != null;
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb = new StringBuilder();
        if (sq40.class.getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(sq40.class.getSimpleName());
        } else {
            sb.append(sq40.class.getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (this.b instanceof ep60) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            e(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            try {
                Task task = this.i;
                strConcat = task == null ? "" : task.toString();
                if (strConcat == null || strConcat.isEmpty()) {
                    strConcat = null;
                }
            } catch (Throwable th) {
                if ((th instanceof Error) && !(th instanceof StackOverflowError)) {
                    throw th;
                }
                strConcat = "Exception thrown from implementation: ".concat(String.valueOf(th.getClass()));
            }
            if (strConcat != null) {
                cy3.s(sb, ", info=[", strConcat, "]");
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                e(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        tr60 tr60Var = tr60.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.b;
            if (obj2 != null) {
                return b(obj2);
            }
            tr60 tr60Var2 = this.d;
            if (tr60Var2 != tr60Var) {
                tr60 tr60Var3 = new tr60();
                do {
                    oz50 oz50Var = xr60.h;
                    oz50Var.d(tr60Var3, tr60Var2);
                    if (oz50Var.f(this, tr60Var2, tr60Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.b;
                            } else {
                                a(tr60Var3);
                                ea20.s();
                                return null;
                            }
                        } while (obj == null);
                        return b(obj);
                    }
                    tr60Var2 = this.d;
                } while (tr60Var2 != tr60Var);
            }
            Object obj3 = this.b;
            Objects.requireNonNull(obj3);
            return b(obj3);
        }
        ea20.s();
        return null;
    }
}
