package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wid extends AtomicLong implements vid, bix {
    public final xhx b;
    public final pvu c;
    public final e74 d = new e74((byte) 3);
    public final AtomicReference e = new AtomicReference();
    public final AtomicLong f = new AtomicLong();

    public wid(xhx xhxVar, pvu pvuVar) {
        this.b = xhxVar;
        this.c = pvuVar;
    }

    @Override // defpackage.xhx
    public final void a() {
        if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
            jj9.dispose(this.d);
            this.b.a();
            this.c.dispose();
        }
    }

    @Override // defpackage.bix
    public final void cancel() {
        zjx.cancel(this.e);
        this.c.dispose();
    }

    @Override // defpackage.xhx
    public final void e(bix bixVar) {
        zjx.deferredSetOnce(this.e, this.f, bixVar);
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        long j = get();
        if (j != Long.MAX_VALUE) {
            long j2 = 1 + j;
            if (compareAndSet(j, j2)) {
                e74 e74Var = this.d;
                ((cj9) e74Var.get()).dispose();
                this.b.g(obj);
                jj9.replace(e74Var, this.c.b(new xid(j2, this), 2000L, TimeUnit.MILLISECONDS));
            }
        }
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
            eo1.E(th);
            return;
        }
        jj9.dispose(this.d);
        this.b.onError(th);
        this.c.dispose();
    }

    @Override // defpackage.bix
    public final void request(long j) {
        zjx.deferredRequest(this.e, this.f, j);
    }
}
