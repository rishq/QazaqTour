package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class v2 extends d0f {
    public final AtomicReferenceFieldUpdater l;
    public final AtomicReferenceFieldUpdater m;
    public final AtomicReferenceFieldUpdater n;
    public final AtomicReferenceFieldUpdater o;
    public final AtomicReferenceFieldUpdater p;

    public v2(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.l = atomicReferenceFieldUpdater;
        this.m = atomicReferenceFieldUpdater2;
        this.n = atomicReferenceFieldUpdater3;
        this.o = atomicReferenceFieldUpdater4;
        this.p = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.d0f
    public final boolean F(g3 g3Var, t2 t2Var, t2 t2Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.o;
            if (atomicReferenceFieldUpdater.compareAndSet(g3Var, t2Var, t2Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(g3Var) == t2Var);
        return false;
    }

    @Override // defpackage.d0f
    public final boolean G(g3 g3Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.p;
            if (atomicReferenceFieldUpdater.compareAndSet(g3Var, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(g3Var) == obj);
        return false;
    }

    @Override // defpackage.d0f
    public final boolean H(g3 g3Var, e3 e3Var, e3 e3Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.n;
            if (atomicReferenceFieldUpdater.compareAndSet(g3Var, e3Var, e3Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(g3Var) == e3Var);
        return false;
    }

    @Override // defpackage.d0f
    public final t2 S(g3 g3Var) {
        return (t2) this.o.getAndSet(g3Var, t2.d);
    }

    @Override // defpackage.d0f
    public final void S0(e3 e3Var, e3 e3Var2) {
        this.m.lazySet(e3Var, e3Var2);
    }

    @Override // defpackage.d0f
    public final e3 T(g3 g3Var) {
        return (e3) this.n.getAndSet(g3Var, e3.c);
    }

    @Override // defpackage.d0f
    public final void T0(e3 e3Var, Thread thread) {
        this.l.lazySet(e3Var, thread);
    }
}
