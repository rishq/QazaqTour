package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class w2 extends jq6 {
    public final AtomicReferenceFieldUpdater f;
    public final AtomicReferenceFieldUpdater g;
    public final AtomicReferenceFieldUpdater h;
    public final AtomicReferenceFieldUpdater i;
    public final AtomicReferenceFieldUpdater j;

    public w2(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f = atomicReferenceFieldUpdater;
        this.g = atomicReferenceFieldUpdater2;
        this.h = atomicReferenceFieldUpdater3;
        this.i = atomicReferenceFieldUpdater4;
        this.j = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.jq6
    public final void U(f3 f3Var, f3 f3Var2) {
        this.g.lazySet(f3Var, f3Var2);
    }

    @Override // defpackage.jq6
    public final void V(f3 f3Var, Thread thread) {
        this.f.lazySet(f3Var, thread);
    }

    @Override // defpackage.jq6
    public final boolean q(h3 h3Var, u2 u2Var, u2 u2Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.i;
            if (atomicReferenceFieldUpdater.compareAndSet(h3Var, u2Var, u2Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(h3Var) == u2Var);
        return false;
    }

    @Override // defpackage.jq6
    public final boolean r(h3 h3Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.j;
            if (atomicReferenceFieldUpdater.compareAndSet(h3Var, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(h3Var) == obj);
        return false;
    }

    @Override // defpackage.jq6
    public final boolean s(h3 h3Var, f3 f3Var, f3 f3Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.h;
            if (atomicReferenceFieldUpdater.compareAndSet(h3Var, f3Var, f3Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(h3Var) == f3Var);
        return false;
    }
}
