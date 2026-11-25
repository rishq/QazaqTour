package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class u5e implements lpi {
    public final lpi b;
    public tw3 c;

    public u5e() {
        this.b = dl5.G(new kx50((Object) this, (byte) 25));
    }

    public static u5e a(lpi lpiVar) {
        return lpiVar instanceof u5e ? (u5e) lpiVar : new u5e(lpiVar);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return this.b.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.b.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.b.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.b.isDone();
    }

    @Override // defpackage.lpi
    public final void k(Runnable runnable, Executor executor) {
        this.b.k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        return this.b.get(j, timeUnit);
    }

    public u5e(lpi lpiVar) {
        lpiVar.getClass();
        this.b = lpiVar;
    }
}
