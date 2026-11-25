package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hp60 extends roy {
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;
    public final AtomicReferenceFieldUpdater f;

    public hp60(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.b = atomicReferenceFieldUpdater;
        this.c = atomicReferenceFieldUpdater2;
        this.d = atomicReferenceFieldUpdater3;
        this.e = atomicReferenceFieldUpdater4;
        this.f = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.roy
    public final void o(su60 su60Var, su60 su60Var2) {
        this.c.lazySet(su60Var, su60Var2);
    }

    @Override // defpackage.roy
    public final void p(su60 su60Var, Thread thread) {
        this.b.lazySet(su60Var, thread);
    }

    @Override // defpackage.roy
    public final boolean q(lx60 lx60Var, kj60 kj60Var, kj60 kj60Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.e;
            if (n830.o(atomicReferenceFieldUpdater, lx60Var, kj60Var, kj60Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(lx60Var) == kj60Var);
        return false;
    }

    @Override // defpackage.roy
    public final boolean r(lx60 lx60Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f;
            if (n830.o(atomicReferenceFieldUpdater, lx60Var, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(lx60Var) == obj);
        return false;
    }

    @Override // defpackage.roy
    public final boolean s(lx60 lx60Var, su60 su60Var, su60 su60Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.d;
            if (n830.o(atomicReferenceFieldUpdater, lx60Var, su60Var, su60Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(lx60Var) == su60Var);
        return false;
    }
}
