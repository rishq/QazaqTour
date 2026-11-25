package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tid extends AtomicReference implements vid, bix, Runnable {
    public final xhx b;
    public final pvu c;
    public final AtomicReference d = new AtomicReference();
    public final AtomicLong e = new AtomicLong();
    public final boolean f = false;
    public ipr g;

    public tid(xhx xhxVar, pvu pvuVar, ipr iprVar) {
        this.b = xhxVar;
        this.c = pvuVar;
        this.g = iprVar;
    }

    @Override // defpackage.xhx
    public final void a() {
        this.b.a();
        this.c.dispose();
    }

    public final void b(long j, bix bixVar) {
        if (this.f || Thread.currentThread() == get()) {
            bixVar.request(j);
        } else {
            this.c.a(new xd8(bixVar, j, (byte) 1));
        }
    }

    @Override // defpackage.bix
    public final void cancel() {
        zjx.cancel(this.d);
        this.c.dispose();
    }

    @Override // defpackage.xhx
    public final void e(bix bixVar) {
        if (zjx.setOnce(this.d, bixVar)) {
            long andSet = this.e.getAndSet(0L);
            if (andSet != 0) {
                b(andSet, bixVar);
            }
        }
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        this.b.g(obj);
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        this.b.onError(th);
        this.c.dispose();
    }

    @Override // defpackage.bix
    public final void request(long j) {
        if (zjx.validate(j)) {
            AtomicReference atomicReference = this.d;
            bix bixVar = (bix) atomicReference.get();
            if (bixVar != null) {
                b(j, bixVar);
                return;
            }
            AtomicLong atomicLong = this.e;
            isg.o(atomicLong, j);
            bix bixVar2 = (bix) atomicReference.get();
            if (bixVar2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    b(andSet, bixVar2);
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        lazySet(Thread.currentThread());
        ipr iprVar = this.g;
        this.g = null;
        iprVar.b(this);
    }
}
