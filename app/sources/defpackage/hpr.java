package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hpr extends lhx {
    public static final gpr[] d = new gpr[0];
    public static final gpr[] e = new gpr[0];
    public final AtomicReference b = new AtomicReference(e);
    public Throwable c;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.qgn
    public final void D(mzn mznVar) {
        gpr gprVar = new gpr(mznVar, this);
        mznVar.c(gprVar);
        while (true) {
            AtomicReference atomicReference = this.b;
            gpr[] gprVarArr = (gpr[]) atomicReference.get();
            if (gprVarArr == d) {
                Throwable th = this.c;
                if (th != null) {
                    mznVar.onError(th);
                    return;
                } else {
                    mznVar.a();
                    return;
                }
            }
            int length = gprVarArr.length;
            gpr[] gprVarArr2 = new gpr[length + 1];
            System.arraycopy(gprVarArr, 0, gprVarArr2, 0, length);
            gprVarArr2[length] = gprVar;
            do {
                if (atomicReference.compareAndSet(gprVarArr, gprVarArr2)) {
                    if (gprVar.get()) {
                        J(gprVar);
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == gprVarArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J(gpr gprVar) {
        gpr[] gprVarArr;
        while (true) {
            AtomicReference atomicReference = this.b;
            gpr[] gprVarArr2 = (gpr[]) atomicReference.get();
            if (gprVarArr2 == d || gprVarArr2 == (gprVarArr = e)) {
                return;
            }
            int length = gprVarArr2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (gprVarArr2[i] == gprVar) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length != 1) {
                gprVarArr = new gpr[length - 1];
                System.arraycopy(gprVarArr2, 0, gprVarArr, 0, i);
                System.arraycopy(gprVarArr2, i + 1, gprVarArr, i, (length - i) - 1);
            }
            while (!atomicReference.compareAndSet(gprVarArr2, gprVarArr)) {
                if (atomicReference.get() != gprVarArr2) {
                }
            }
            return;
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        AtomicReference atomicReference = this.b;
        Object obj = atomicReference.get();
        Object obj2 = d;
        if (obj == obj2) {
            return;
        }
        gpr[] gprVarArr = (gpr[]) atomicReference.getAndSet(obj2);
        for (gpr gprVar : gprVarArr) {
            if (!gprVar.get()) {
                gprVar.b.a();
            }
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        if (this.b.get() == d) {
            cj9Var.dispose();
        }
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        cn1.d0(obj, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        for (gpr gprVar : (gpr[]) this.b.get()) {
            if (!gprVar.get()) {
                gprVar.b.g(obj);
            }
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        cn1.d0(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        AtomicReference atomicReference = this.b;
        Object obj = atomicReference.get();
        Object obj2 = d;
        if (obj == obj2) {
            eo1.E(th);
            return;
        }
        this.c = th;
        for (gpr gprVar : (gpr[]) atomicReference.getAndSet(obj2)) {
            if (gprVar.get()) {
                eo1.E(th);
            } else {
                gprVar.b.onError(th);
            }
        }
    }
}
