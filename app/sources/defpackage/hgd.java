package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class hgd extends aur implements bix, Runnable {
    public final Callable p;
    public final long q;
    public final long r;
    public final pvu s;
    public final LinkedList t;
    public bix u;

    public hgd(anv anvVar, Callable callable, long j, long j2, pvu pvuVar) {
        super(anvVar, new z930((byte) 14));
        this.p = callable;
        this.q = j;
        this.r = j2;
        this.s = pvuVar;
        this.t = new LinkedList();
    }

    @Override // defpackage.aur
    public final void V(anv anvVar, Object obj) {
        anvVar.g((Collection) obj);
    }

    @Override // defpackage.xhx
    public final void a() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.t);
            this.t.clear();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.m.offer((Collection) it.next());
        }
        this.o = true;
        if (W()) {
            mbj.Z(this.m, this.l, this.s, this);
        }
    }

    @Override // defpackage.bix
    public final void cancel() {
        this.n = true;
        this.u.cancel();
        this.s.dispose();
        synchronized (this) {
            this.t.clear();
        }
    }

    @Override // defpackage.xhx
    public final void e(bix bixVar) {
        pvu pvuVar = this.s;
        anv anvVar = this.l;
        if (zjx.validate(this.u, bixVar)) {
            this.u = bixVar;
            try {
                Object objCall = this.p.call();
                cn1.d0(objCall, "The supplied buffer is null");
                Collection collection = (Collection) objCall;
                this.t.add(collection);
                anvVar.e(this);
                bixVar.request(Long.MAX_VALUE);
                pvu pvuVar2 = this.s;
                long j = this.r;
                pvuVar2.c(this, j, j);
                pvuVar.b(new d660(this, collection, false, (byte) 6), this.q, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                hvo.K(th);
                pvuVar.dispose();
                bixVar.cancel();
                laa.error(th, anvVar);
            }
        }
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        synchronized (this) {
            try {
                Iterator it = this.t.iterator();
                while (it.hasNext()) {
                    ((Collection) it.next()).add(obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        this.o = true;
        this.s.dispose();
        synchronized (this) {
            this.t.clear();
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
        if (this.n) {
            return;
        }
        try {
            Object objCall = this.p.call();
            cn1.d0(objCall, "The supplied buffer is null");
            Collection collection = (Collection) objCall;
            synchronized (this) {
                try {
                    if (this.n) {
                        return;
                    }
                    this.t.add(collection);
                    this.s.b(new d660(this, collection, false, (byte) 6), this.q, TimeUnit.MILLISECONDS);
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
