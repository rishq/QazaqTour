package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class b660 extends a660 {
    public final lpi i;

    public b660(lpi lpiVar) {
        lpiVar.getClass();
        this.i = lpiVar;
    }

    @Override // defpackage.x460, java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return this.i.cancel(z);
    }

    @Override // defpackage.x460, java.util.concurrent.Future
    public final Object get() {
        return this.i.get();
    }

    @Override // defpackage.x460, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.i.isCancelled();
    }

    @Override // defpackage.x460, java.util.concurrent.Future
    public final boolean isDone() {
        return this.i.isDone();
    }

    @Override // defpackage.x460, defpackage.lpi
    public final void k(Runnable runnable, Executor executor) {
        this.i.k(runnable, executor);
    }

    @Override // defpackage.x460
    public final String toString() {
        return this.i.toString();
    }

    @Override // defpackage.x460, java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.i.get(j, timeUnit);
    }
}
