package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class sjn extends AtomicInteger implements mzn, cj9, Runnable {
    public final mzn b;
    public final pvu c;
    public final AtomicReference d = new AtomicReference();
    public cj9 e;
    public volatile boolean f;
    public Throwable g;
    public volatile boolean h;
    public volatile boolean i;
    public boolean j;

    public sjn(mzn mznVar, pvu pvuVar) {
        this.b = mznVar;
        this.c = pvuVar;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        this.f = true;
        b();
    }

    public final void b() {
        if (getAndIncrement() != 0) {
            return;
        }
        AtomicReference atomicReference = this.d;
        mzn mznVar = this.b;
        int iAddAndGet = 1;
        while (!this.h) {
            boolean z = this.f;
            if (z && this.g != null) {
                atomicReference.lazySet(null);
                mznVar.onError(this.g);
                this.c.dispose();
                return;
            }
            boolean z2 = atomicReference.get() == null;
            if (z) {
                atomicReference.getAndSet(null);
                mznVar.a();
                this.c.dispose();
                return;
            }
            if (z2) {
                if (this.i) {
                    this.j = false;
                    this.i = false;
                }
            } else if (!this.j || this.i) {
                mznVar.g(atomicReference.getAndSet(null));
                this.i = false;
                this.j = true;
                this.c.b(this, 50L, TimeUnit.MILLISECONDS);
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
        atomicReference.lazySet(null);
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        if (jj9.validate(this.e, cj9Var)) {
            this.e = cj9Var;
            this.b.c(this);
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        this.h = true;
        this.e.dispose();
        this.c.dispose();
        if (getAndIncrement() == 0) {
            this.d.lazySet(null);
        }
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        this.d.set(obj);
        b();
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.h;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        this.g = th;
        this.f = true;
        b();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.i = true;
        b();
    }
}
