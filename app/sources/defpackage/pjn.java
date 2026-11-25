package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class pjn extends AtomicInteger implements mzn, cj9 {
    public static final ojn k;
    public final mzn b;
    public final x3e c;
    public final int d;
    public volatile boolean f;
    public volatile boolean g;
    public cj9 h;
    public volatile long j;
    public final AtomicReference i = new AtomicReference();
    public final c92 e = new c92();

    static {
        ojn ojnVar = new ojn(null, -1L, 1);
        k = ojnVar;
        jj9.dispose(ojnVar);
    }

    public pjn(mzn mznVar, x3e x3eVar, int i) {
        this.b = mznVar;
        this.c = x3eVar;
        this.d = i;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        if (this.f) {
            return;
        }
        this.f = true;
        d();
    }

    public final void b() {
        ojn ojnVar;
        AtomicReference atomicReference = this.i;
        ojn ojnVar2 = (ojn) atomicReference.get();
        ojn ojnVar3 = k;
        if (ojnVar2 == ojnVar3 || (ojnVar = (ojn) atomicReference.getAndSet(ojnVar3)) == ojnVar3 || ojnVar == null) {
            return;
        }
        jj9.dispose(ojnVar);
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        if (jj9.validate(this.h, cj9Var)) {
            this.h = cj9Var;
            this.b.c(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:92:0x00e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x000e A[SYNTHETIC] */
    public final void d() {
        rcw rcwVar;
        Object objPoll;
        if (getAndIncrement() != 0) {
            return;
        }
        mzn mznVar = this.b;
        AtomicReference atomicReference = this.i;
        int iAddAndGet = 1;
        while (!this.g) {
            if (this.f) {
                boolean z = atomicReference.get() == null;
                if (((Throwable) this.e.get()) != null) {
                    mznVar.onError(jza.b(this.e));
                    return;
                } else if (z) {
                    mznVar.a();
                    return;
                }
            }
            ojn ojnVar = (ojn) atomicReference.get();
            if (ojnVar != null && (rcwVar = ojnVar.e) != null) {
                if (ojnVar.f) {
                    boolean zIsEmpty = rcwVar.isEmpty();
                    if (((Throwable) this.e.get()) != null) {
                        mznVar.onError(jza.b(this.e));
                        return;
                    } else if (zIsEmpty) {
                        while (!atomicReference.compareAndSet(ojnVar, null) && atomicReference.get() == ojnVar) {
                        }
                    }
                }
                boolean z2 = false;
                while (!this.g) {
                    if (ojnVar == atomicReference.get()) {
                        if (((Throwable) this.e.get()) != null) {
                            mznVar.onError(jza.b(this.e));
                            return;
                        }
                        boolean z3 = ojnVar.f;
                        try {
                            objPoll = rcwVar.poll();
                        } catch (Throwable th) {
                            hvo.K(th);
                            jza.a(this.e, th);
                            while (!atomicReference.compareAndSet(ojnVar, null) && atomicReference.get() == ojnVar) {
                            }
                            b();
                            this.h.dispose();
                            this.f = true;
                            z2 = true;
                            objPoll = null;
                        }
                        boolean z4 = objPoll == null;
                        if (z3 && z4) {
                            while (!atomicReference.compareAndSet(ojnVar, null) && atomicReference.get() == ojnVar) {
                            }
                        } else if (!z4) {
                            mznVar.g(objPoll);
                        }
                        if (z2) {
                            continue;
                        }
                    }
                    z2 = true;
                    if (z2) {
                        continue;
                    }
                }
                return;
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        if (this.g) {
            return;
        }
        this.g = true;
        this.h.dispose();
        b();
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        long j = this.j + 1;
        this.j = j;
        ojn ojnVar = (ojn) this.i.get();
        if (ojnVar != null) {
            jj9.dispose(ojnVar);
        }
        try {
            Object objApply = this.c.apply(obj);
            cn1.d0(objApply, "The ObservableSource returned is null");
            njn njnVar = (njn) objApply;
            ojn ojnVar2 = new ojn(this, j, this.d);
            while (true) {
                ojn ojnVar3 = (ojn) this.i.get();
                if (ojnVar3 == k) {
                    return;
                }
                AtomicReference atomicReference = this.i;
                do {
                    if (atomicReference.compareAndSet(ojnVar3, ojnVar2)) {
                        njnVar.b(ojnVar2);
                        return;
                    }
                } while (atomicReference.get() == ojnVar3);
            }
        } catch (Throwable th) {
            hvo.K(th);
            this.h.dispose();
            onError(th);
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.g;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        if (this.f || !jza.a(this.e, th)) {
            eo1.E(th);
            return;
        }
        b();
        this.f = true;
        d();
    }
}
