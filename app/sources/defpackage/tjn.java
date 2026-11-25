package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class tjn extends AtomicLong implements mzn, cj9 {
    public final mzn b;
    public final pvu c;
    public final e74 d = new e74((byte) 3);
    public final AtomicReference e = new AtomicReference();

    public tjn(mzn mznVar, pvu pvuVar) {
        this.b = mznVar;
        this.c = pvuVar;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
            jj9.dispose(this.d);
            this.b.a();
            this.c.dispose();
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        jj9.setOnce(this.e, cj9Var);
    }

    @Override // defpackage.cj9
    public final void dispose() {
        jj9.dispose(this.e);
        this.c.dispose();
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        long j = get();
        if (j != Long.MAX_VALUE) {
            long j2 = 1 + j;
            if (compareAndSet(j, j2)) {
                e74 e74Var = this.d;
                ((cj9) e74Var.get()).dispose();
                this.b.g(obj);
                jj9.replace(e74Var, this.c.b(new xd8(j2, this), 2L, TimeUnit.SECONDS));
            }
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return jj9.isDisposed((cj9) this.e.get());
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
            eo1.E(th);
            return;
        }
        jj9.dispose(this.d);
        this.b.onError(th);
        this.c.dispose();
    }
}
