package defpackage;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hid extends c83 implements vid {
    public final xhx b;
    public final ocw c;
    public bix d;
    public volatile boolean e;
    public volatile boolean f;
    public Throwable g;
    public final AtomicLong h = new AtomicLong();
    public boolean i;

    public hid(xhx xhxVar, int i, boolean z) {
        this.b = xhxVar;
        this.c = z ? new tzw(i) : new szw(i);
    }

    @Override // defpackage.xhx
    public final void a() {
        this.f = true;
        if (this.i) {
            this.b.a();
        } else {
            d();
        }
    }

    public final boolean b(boolean z, boolean z2, xhx xhxVar) {
        if (this.e) {
            this.c.clear();
            return true;
        }
        if (!z) {
            return false;
        }
        Throwable th = this.g;
        if (th != null) {
            this.c.clear();
            xhxVar.onError(th);
            return true;
        }
        if (!z2) {
            return false;
        }
        xhxVar.a();
        return true;
    }

    @Override // defpackage.bix
    public final void cancel() {
        if (this.e) {
            return;
        }
        this.e = true;
        this.d.cancel();
        if (this.i || getAndIncrement() != 0) {
            return;
        }
        this.c.clear();
    }

    @Override // defpackage.rcw
    public final void clear() {
        this.c.clear();
    }

    public final void d() {
        if (getAndIncrement() == 0) {
            ocw ocwVar = this.c;
            xhx xhxVar = this.b;
            int iAddAndGet = 1;
            while (!b(this.f, ocwVar.isEmpty(), xhxVar)) {
                long j = this.h.get();
                long j2 = 0;
                while (j2 != j) {
                    boolean z = this.f;
                    Object objPoll = ocwVar.poll();
                    boolean z2 = objPoll == null;
                    if (b(z, z2, xhxVar)) {
                        return;
                    }
                    if (z2) {
                        break;
                    }
                    xhxVar.g(objPoll);
                    j2++;
                }
                if (j2 == j && b(this.f, ocwVar.isEmpty(), xhxVar)) {
                    return;
                }
                if (j2 != 0 && j != Long.MAX_VALUE) {
                    this.h.addAndGet(-j2);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }

    @Override // defpackage.xhx
    public final void e(bix bixVar) {
        if (zjx.validate(this.d, bixVar)) {
            this.d = bixVar;
            this.b.e(this);
            bixVar.request(Long.MAX_VALUE);
        }
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        if (!this.c.offer(obj)) {
            this.d.cancel();
            onError(new MissingBackpressureException("Buffer is full"));
        } else if (this.i) {
            this.b.g(null);
        } else {
            d();
        }
    }

    @Override // defpackage.rcw
    public final boolean isEmpty() {
        return this.c.isEmpty();
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        this.g = th;
        this.f = true;
        if (this.i) {
            this.b.onError(th);
        } else {
            d();
        }
    }

    @Override // defpackage.rcw
    public final Object poll() {
        return this.c.poll();
    }

    @Override // defpackage.bix
    public final void request(long j) {
        if (this.i || !zjx.validate(j)) {
            return;
        }
        isg.o(this.h, j);
        d();
    }

    @Override // defpackage.hur
    public final int requestFusion(int i) {
        this.i = true;
        return 2;
    }
}
