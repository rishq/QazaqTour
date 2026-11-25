package defpackage;

import io.ktor.sse.ServerSentEventKt;
import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class jza {
    public static final iza a = new iza("No further exceptions");

    public static boolean a(AtomicReference atomicReference, Throwable th) {
        Throwable th2;
        do {
            th2 = (Throwable) atomicReference.get();
            if (th2 == a) {
                return false;
            }
        } while (!hza.l(atomicReference, th2, th2 == null ? th : new CompositeException(th2, th)));
        return true;
    }

    public static Throwable b(AtomicReference atomicReference) {
        Throwable th = (Throwable) atomicReference.get();
        iza izaVar = a;
        return th != izaVar ? (Throwable) atomicReference.getAndSet(izaVar) : th;
    }

    public static String c(long j, TimeUnit timeUnit) {
        StringBuilder sbP = fbu.p(j, "The source did not signal an event for ", ServerSentEventKt.SPACE);
        sbP.append(timeUnit.toString().toLowerCase());
        sbP.append(" and has been terminated.");
        return sbP.toString();
    }

    public static RuntimeException d(Throwable th) {
        if (th instanceof Error) {
            throw ((Error) th);
        }
        return th instanceof RuntimeException ? (RuntimeException) th : new RuntimeException(th);
    }
}
