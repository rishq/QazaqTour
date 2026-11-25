package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class gin extends AtomicInteger implements mzn, cj9 {
    public final mzn b;
    public final x3e f;
    public cj9 h;
    public volatile boolean i;
    public final al5 c = new al5();
    public final c92 e = new c92();
    public final AtomicInteger d = new AtomicInteger(1);
    public final AtomicReference g = new AtomicReference();

    public gin(mzn mznVar, x3e x3eVar) {
        this.b = mznVar;
        this.f = x3eVar;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        this.d.decrementAndGet();
        if (getAndIncrement() == 0) {
            b();
        }
    }

    public final void b() {
        mzn mznVar = this.b;
        AtomicInteger atomicInteger = this.d;
        AtomicReference atomicReference = this.g;
        int iAddAndGet = 1;
        while (!this.i) {
            if (((Throwable) this.e.get()) != null) {
                Throwable thB = jza.b(this.e);
                tzw tzwVar = (tzw) this.g.get();
                if (tzwVar != null) {
                    tzwVar.clear();
                }
                mznVar.onError(thB);
                return;
            }
            boolean z = atomicInteger.get() == 0;
            tzw tzwVar2 = (tzw) atomicReference.get();
            Object objPoll = tzwVar2 != null ? tzwVar2.poll() : null;
            boolean z2 = objPoll == null;
            if (z && z2) {
                Throwable thB2 = jza.b(this.e);
                if (thB2 != null) {
                    mznVar.onError(thB2);
                    return;
                } else {
                    mznVar.a();
                    return;
                }
            }
            if (z2) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                mznVar.g(objPoll);
            }
        }
        tzw tzwVar3 = (tzw) this.g.get();
        if (tzwVar3 != null) {
            tzwVar3.clear();
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        if (jj9.validate(this.h, cj9Var)) {
            this.h = cj9Var;
            this.b.c(this);
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        this.i = true;
        this.h.dispose();
        this.c.dispose();
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        try {
            Object objApply = this.f.apply(obj);
            cn1.d0(objApply, "The mapper returned a null SingleSource");
            lgw lgwVar = (lgw) objApply;
            this.d.getAndIncrement();
            bin binVar = new bin(this, (byte) 2);
            if (this.i || !this.c.a(binVar)) {
                return;
            }
            ((ddw) lgwVar).j(binVar);
        } catch (Throwable th) {
            hvo.K(th);
            this.h.dispose();
            onError(th);
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.i;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        this.d.decrementAndGet();
        if (!jza.a(this.e, th)) {
            eo1.E(th);
            return;
        }
        this.c.dispose();
        if (getAndIncrement() == 0) {
            b();
        }
    }
}
