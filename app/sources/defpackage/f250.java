package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class f250 implements r250 {
    public static final i1i c = new i1i(f250.class, (byte) 2);
    public final Object b;

    public f250(Object obj) {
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

    @Override // defpackage.r250
    public final void l(Runnable runnable, Executor executor) {
        uhj.X(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            c.c().logp(Level.SEVERE, "com.google.common.util.concurrent.ImmediateFuture", "addListener", u.j("RuntimeException while executing runnable ", runnable.toString(), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    public final String toString() {
        return fbu.j(super.toString(), "[status=SUCCESS, result=[", this.b.toString(), "]]");
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.b;
    }
}
