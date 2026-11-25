package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class m5 extends psg {
    public final AtomicReferenceFieldUpdater k;
    public final AtomicReferenceFieldUpdater l;
    public final AtomicReferenceFieldUpdater m;
    public final AtomicReferenceFieldUpdater n;
    public final AtomicReferenceFieldUpdater o;

    public m5(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.k = atomicReferenceFieldUpdater;
        this.l = atomicReferenceFieldUpdater2;
        this.m = atomicReferenceFieldUpdater3;
        this.n = atomicReferenceFieldUpdater4;
        this.o = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.psg
    public final void W(p5 p5Var, p5 p5Var2) {
        this.l.lazySet(p5Var, p5Var2);
    }

    @Override // defpackage.psg
    public final void X(p5 p5Var, Thread thread) {
        this.k.lazySet(p5Var, thread);
    }

    @Override // defpackage.psg
    public final boolean t(q5 q5Var, l5 l5Var, l5 l5Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.n;
            if (atomicReferenceFieldUpdater.compareAndSet(q5Var, l5Var, l5Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(q5Var) == l5Var);
        return false;
    }

    @Override // defpackage.psg
    public final boolean u(q5 q5Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.o;
            if (atomicReferenceFieldUpdater.compareAndSet(q5Var, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(q5Var) == obj);
        return false;
    }

    @Override // defpackage.psg
    public final boolean v(q5 q5Var, p5 p5Var, p5 p5Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.m;
            if (atomicReferenceFieldUpdater.compareAndSet(q5Var, p5Var, p5Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(q5Var) == p5Var);
        return false;
    }
}
