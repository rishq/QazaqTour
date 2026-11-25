package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ovu implements Runnable {
    public final Runnable b;
    public final e74 c;
    public final long d;
    public long e;
    public long f;
    public long g;
    public final /* synthetic */ pvu h;

    public ovu(pvu pvuVar, long j, Runnable runnable, long j2, e74 e74Var, long j3) {
        this.h = pvuVar;
        this.b = runnable;
        this.c = e74Var;
        this.d = j3;
        this.f = j2;
        this.g = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        this.b.run();
        e74 e74Var = this.c;
        if (e74Var.isDisposed()) {
            return;
        }
        pvu pvuVar = this.h;
        pvuVar.getClass();
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        long jA = qvu.a(timeUnit);
        long j2 = qvu.b;
        long j3 = jA + j2;
        long j4 = this.f;
        long j5 = this.d;
        if (j3 < j4 || jA >= j4 + j5 + j2) {
            j = jA + j5;
            long j6 = this.e + 1;
            this.e = j6;
            this.g = j - (j5 * j6);
        } else {
            long j7 = this.g;
            long j8 = this.e + 1;
            this.e = j8;
            j = (j8 * j5) + j7;
        }
        this.f = jA;
        jj9.replace(e74Var, pvuVar.b(this, j - jA, timeUnit));
    }
}
