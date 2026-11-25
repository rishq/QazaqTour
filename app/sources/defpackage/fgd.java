package defpackage;

import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class fgd extends aur implements bix, Runnable, cj9 {
    public final Callable p;
    public final long q;
    public final pvu r;
    public Collection s;
    public bix t;
    public long u;
    public long v;

    public fgd(anv anvVar, Callable callable, long j, pvu pvuVar) {
        super(anvVar, new z930((byte) 14));
        this.p = callable;
        this.q = j;
        this.r = pvuVar;
    }

    @Override // defpackage.xhx
    public final void a() {
        Collection collection;
        synchronized (this) {
            collection = this.s;
            this.s = null;
        }
        if (collection != null) {
            this.m.offer(collection);
            this.o = true;
            if (W()) {
                mbj.Z(this.m, this.l, this, this);
            }
            this.r.dispose();
        }
    }

    @Override // defpackage.bix
    public final void cancel() {
        if (this.n) {
            return;
        }
        this.n = true;
        dispose();
    }

    @Override // defpackage.cj9
    public final void dispose() {
        synchronized (this) {
            this.s = null;
        }
        this.t.cancel();
        this.r.dispose();
    }

    @Override // defpackage.xhx
    public final void e(bix bixVar) {
        anv anvVar = this.l;
        if (zjx.validate(this.t, bixVar)) {
            this.t = bixVar;
            try {
                Object objCall = this.p.call();
                cn1.d0(objCall, "The supplied buffer is null");
                this.s = (Collection) objCall;
                anvVar.e(this);
                pvu pvuVar = this.r;
                long j = this.q;
                pvuVar.c(this, j, j);
                bixVar.request(Long.MAX_VALUE);
            } catch (Throwable th) {
                hvo.K(th);
                this.r.dispose();
                bixVar.cancel();
                laa.error(th, anvVar);
            }
        }
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        synchronized (this) {
            try {
                Collection collection = this.s;
                if (collection == null) {
                    return;
                }
                collection.add(obj);
                if (collection.size() < Integer.MAX_VALUE) {
                    return;
                }
                this.s = null;
                this.u++;
                X(collection, this);
                try {
                    Object objCall = this.p.call();
                    cn1.d0(objCall, "The supplied buffer is null");
                    Collection collection2 = (Collection) objCall;
                    synchronized (this) {
                        this.s = collection2;
                        this.v++;
                    }
                } catch (Throwable th) {
                    hvo.K(th);
                    cancel();
                    this.l.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.r.isDisposed();
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        synchronized (this) {
            this.s = null;
        }
        this.l.onError(th);
        this.r.dispose();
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
                Collection collection2 = this.s;
                if (collection2 != null && this.u == this.v) {
                    this.s = collection;
                    X(collection2, this);
                }
            }
        } catch (Throwable th) {
            hvo.K(th);
            cancel();
            this.l.onError(th);
        }
    }
}
