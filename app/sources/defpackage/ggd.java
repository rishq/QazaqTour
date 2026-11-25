package defpackage;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ggd extends aur implements bix, Runnable, cj9 {
    public final Callable p;
    public final long q;
    public final qvu r;
    public bix s;
    public Collection t;
    public final AtomicReference u;

    public ggd(anv anvVar, Callable callable, long j, qvu qvuVar) {
        super(anvVar, new z930((byte) 14));
        this.u = new AtomicReference();
        this.p = callable;
        this.q = j;
        this.r = qvuVar;
    }

    @Override // defpackage.aur
    public final void V(anv anvVar, Object obj) {
        this.l.g((Collection) obj);
    }

    @Override // defpackage.xhx
    public final void a() {
        jj9.dispose(this.u);
        synchronized (this) {
            try {
                Collection collection = this.t;
                if (collection == null) {
                    return;
                }
                this.t = null;
                this.m.offer(collection);
                this.o = true;
                if (W()) {
                    mbj.Z(this.m, this.l, null, this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.bix
    public final void cancel() {
        this.n = true;
        this.s.cancel();
        jj9.dispose(this.u);
    }

    @Override // defpackage.cj9
    public final void dispose() {
        cancel();
    }

    @Override // defpackage.xhx
    public final void e(bix bixVar) {
        if (zjx.validate(this.s, bixVar)) {
            this.s = bixVar;
            try {
                Object objCall = this.p.call();
                cn1.d0(objCall, "The supplied buffer is null");
                this.t = (Collection) objCall;
                this.l.e(this);
                if (this.n) {
                    return;
                }
                bixVar.request(Long.MAX_VALUE);
                qvu qvuVar = this.r;
                long j = this.q;
                cj9 cj9VarE = qvuVar.e(this, j, j);
                AtomicReference atomicReference = this.u;
                while (!atomicReference.compareAndSet(null, cj9VarE)) {
                    if (atomicReference.get() != null) {
                        cj9VarE.dispose();
                        return;
                    }
                }
            } catch (Throwable th) {
                hvo.K(th);
                cancel();
                laa.error(th, this.l);
            }
        }
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        synchronized (this) {
            try {
                Collection collection = this.t;
                if (collection != null) {
                    collection.add(obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.u.get() == jj9.DISPOSED;
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        jj9.dispose(this.u);
        synchronized (this) {
            this.t = null;
        }
        this.l.onError(th);
    }

    @Override // defpackage.bix
    public final void request(long j) {
        if (zjx.validate(j)) {
            isg.o(this.k, j);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Object objCall = this.p.call();
            cn1.d0(objCall, "The supplied buffer is null");
            Collection collection = (Collection) objCall;
            synchronized (this) {
                try {
                    Collection collection2 = this.t;
                    if (collection2 == null) {
                        return;
                    }
                    this.t = collection;
                    anv anvVar = this.l;
                    z930 z930Var = this.m;
                    AtomicInteger atomicInteger = this.j;
                    if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
                        long j = this.k.get();
                        if (j == 0) {
                            cancel();
                            anvVar.onError(new MissingBackpressureException("Could not emit buffer due to lack of requests"));
                            return;
                        } else {
                            V(anvVar, collection2);
                            if (j != Long.MAX_VALUE) {
                                this.k.addAndGet(-1L);
                            }
                            if (this.j.addAndGet(-1) == 0) {
                                return;
                            }
                        }
                    } else {
                        z930Var.offer(collection2);
                        if (!W()) {
                            return;
                        }
                    }
                    mbj.Z(z930Var, anvVar, this, this);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            hvo.K(th2);
            cancel();
            this.l.onError(th2);
        }
    }
}
