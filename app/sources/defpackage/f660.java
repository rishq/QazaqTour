package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class f660 implements lpi {
    public static final f660 c = new f660(null);
    public static final i1i d = new i1i(f660.class, (byte) 3);
    public final Object b;

    public f660(Object obj) {
        this.b = obj;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.b;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    @Override // defpackage.lpi
    public final void k(Runnable runnable, Executor executor) {
        oz50.e(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            d.c().logp(Level.SEVERE, "com.google.common.util.concurrent.ImmediateFuture", "addListener", u.j("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    public final String toString() {
        return fbu.j(super.toString(), "[status=SUCCESS, result=[", String.valueOf(this.b), "]]");
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.b;
    }
}
