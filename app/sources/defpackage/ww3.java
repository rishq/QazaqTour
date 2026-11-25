package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ww3 implements lpi {
    public final WeakReference b;
    public final vw3 c = new vw3(this);

    public ww3(tw3 tw3Var) {
        this.b = new WeakReference(tw3Var);
    }

    public final boolean a(Throwable th) {
        return this.c.j(th);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        tw3 tw3Var = (tw3) this.b.get();
        boolean zCancel = this.c.cancel(z);
        if (zCancel && tw3Var != null) {
            tw3Var.a = null;
            tw3Var.b = null;
            tw3Var.c.i(null);
        }
        return zCancel;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.c.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.c.b instanceof j5;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.c.isDone();
    }

    @Override // defpackage.lpi
    public final void k(Runnable runnable, Executor executor) {
        this.c.k(runnable, executor);
    }

    public final String toString() {
        return this.c.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.c.get(j, timeUnit);
    }
}
