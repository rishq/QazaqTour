package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pid extends AtomicInteger implements vid, bix {
    public final xhx b;
    public bix c;
    public volatile boolean d;
    public Throwable e;
    public volatile boolean f;
    public final AtomicLong g = new AtomicLong();
    public final AtomicReference h = new AtomicReference();

    public pid(xhx xhxVar) {
        this.b = xhxVar;
    }

    @Override // defpackage.xhx
    public final void a() {
        this.d = true;
        c();
    }

    public final boolean b(boolean z, boolean z2, xhx xhxVar, AtomicReference atomicReference) {
        if (this.f) {
            atomicReference.lazySet(null);
            return true;
        }
        if (!z) {
            return false;
        }
        Throwable th = this.e;
        if (th != null) {
            atomicReference.lazySet(null);
            xhxVar.onError(th);
            return true;
        }
        if (!z2) {
            return false;
        }
        xhxVar.a();
        return true;
    }

    public final void c() {
        if (getAndIncrement() != 0) {
            return;
        }
        xhx xhxVar = this.b;
        AtomicLong atomicLong = this.g;
        AtomicReference atomicReference = this.h;
        int iAddAndGet = 1;
        do {
            long j = 0;
            while (true) {
                if (j == atomicLong.get()) {
                    break;
                }
                boolean z = this.d;
                Object andSet = atomicReference.getAndSet(null);
                boolean z2 = andSet == null;
                if (b(z, z2, xhxVar, atomicReference)) {
                    return;
                }
                if (z2) {
                    break;
                }
                xhxVar.g(andSet);
                j++;
            }
            if (j == atomicLong.get()) {
                if (b(this.d, atomicReference.get() == null, xhxVar, atomicReference)) {
                    return;
                }
            }
            if (j != 0) {
                isg.T(atomicLong, j);
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // defpackage.bix
    public final void cancel() {
        if (this.f) {
            return;
        }
        this.f = true;
        this.c.cancel();
        if (getAndIncrement() == 0) {
            this.h.lazySet(null);
        }
    }

    @Override // defpackage.xhx
    public final void e(bix bixVar) {
        if (zjx.validate(this.c, bixVar)) {
            this.c = bixVar;
            this.b.e(this);
            bixVar.request(Long.MAX_VALUE);
        }
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        this.h.lazySet(obj);
        c();
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        this.e = th;
        this.d = true;
        c();
    }

    @Override // defpackage.bix
    public final void request(long j) {
        if (zjx.validate(j)) {
            isg.o(this.g, j);
            c();
        }
    }
}
