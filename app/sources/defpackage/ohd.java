package defpackage;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ohd extends AtomicReference implements vid, cj9 {
    public final long b;
    public final qhd c;
    public final int d;
    public final int e;
    public volatile boolean f;
    public volatile rcw g;
    public long h;
    public int i;

    public ohd(qhd qhdVar, long j) {
        this.b = j;
        this.c = qhdVar;
        int i = qhdVar.e;
        this.e = i;
        this.d = i >> 2;
    }

    @Override // defpackage.xhx
    public final void a() {
        this.f = true;
        this.c.c();
    }

    public final void b(long j) {
        if (this.i != 1) {
            long j2 = this.h + j;
            if (j2 < this.d) {
                this.h = j2;
            } else {
                this.h = 0L;
                ((bix) get()).request(j2);
            }
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        zjx.cancel(this);
    }

    @Override // defpackage.xhx
    public final void e(bix bixVar) {
        if (zjx.setOnce(this, bixVar)) {
            if (bixVar instanceof iur) {
                iur iurVar = (iur) bixVar;
                int iRequestFusion = iurVar.requestFusion(7);
                if (iRequestFusion == 1) {
                    this.i = iRequestFusion;
                    this.g = iurVar;
                    this.f = true;
                    this.c.c();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.i = iRequestFusion;
                    this.g = iurVar;
                }
            }
            bixVar.request(this.e);
        }
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        int i = this.i;
        qhd qhdVar = this.c;
        if (i == 2) {
            qhdVar.c();
            return;
        }
        if (qhdVar.get() == 0 && qhdVar.compareAndSet(0, 1)) {
            long j = qhdVar.k.get();
            rcw szwVar = this.g;
            if (j == 0 || !(szwVar == null || szwVar.isEmpty())) {
                if (szwVar == null && (szwVar = this.g) == null) {
                    szwVar = new szw(qhdVar.e);
                    this.g = szwVar;
                }
                if (!szwVar.offer(obj)) {
                    qhdVar.onError(new MissingBackpressureException("Inner queue full?!"));
                    return;
                }
            } else {
                qhdVar.b.g(obj);
                if (j != Long.MAX_VALUE) {
                    qhdVar.k.decrementAndGet();
                }
                b(1L);
            }
            if (qhdVar.decrementAndGet() == 0) {
                return;
            }
        } else {
            rcw szwVar2 = this.g;
            if (szwVar2 == null) {
                szwVar2 = new szw(qhdVar.e);
                this.g = szwVar2;
            }
            if (!szwVar2.offer(obj)) {
                qhdVar.onError(new MissingBackpressureException("Inner queue full?!"));
                return;
            } else if (qhdVar.getAndIncrement() != 0) {
                return;
            }
        }
        qhdVar.d();
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return get() == zjx.CANCELLED;
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        lazySet(zjx.CANCELLED);
        qhd qhdVar = this.c;
        if (!jza.a(qhdVar.h, th)) {
            eo1.E(th);
            return;
        }
        this.f = true;
        qhdVar.l.cancel();
        for (ohd ohdVar : (ohd[]) qhdVar.j.getAndSet(qhd.s)) {
            ohdVar.getClass();
            zjx.cancel(ohdVar);
        }
        qhdVar.c();
    }
}
