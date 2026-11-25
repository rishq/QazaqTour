package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ue5 extends xd5 implements oe5 {
    public static final te5[] e = new te5[0];
    public static final te5[] f = new te5[0];
    public Throwable d;
    public final AtomicBoolean c = new AtomicBoolean();
    public final AtomicReference b = new AtomicReference(e);

    @Override // defpackage.oe5, defpackage.hnk
    public final void a() {
        if (this.c.compareAndSet(false, true)) {
            for (te5 te5Var : (te5[]) this.b.getAndSet(f)) {
                te5Var.b.a();
            }
        }
    }

    @Override // defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        if (this.b.get() == f) {
            cj9Var.dispose();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.xd5
    public final void j(oe5 oe5Var) {
        te5 te5Var = new te5(oe5Var, this);
        oe5Var.c(te5Var);
        while (true) {
            AtomicReference atomicReference = this.b;
            te5[] te5VarArr = (te5[]) atomicReference.get();
            if (te5VarArr == f) {
                Throwable th = this.d;
                if (th != null) {
                    oe5Var.onError(th);
                    return;
                } else {
                    oe5Var.a();
                    return;
                }
            }
            int length = te5VarArr.length;
            te5[] te5VarArr2 = new te5[length + 1];
            System.arraycopy(te5VarArr, 0, te5VarArr2, 0, length);
            te5VarArr2[length] = te5Var;
            do {
                if (atomicReference.compareAndSet(te5VarArr, te5VarArr2)) {
                    if (te5Var.isDisposed()) {
                        m(te5Var);
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == te5VarArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m(te5 te5Var) {
        te5[] te5VarArr;
        while (true) {
            AtomicReference atomicReference = this.b;
            te5[] te5VarArr2 = (te5[]) atomicReference.get();
            int length = te5VarArr2.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (te5VarArr2[i] == te5Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                te5VarArr = e;
            } else {
                te5[] te5VarArr3 = new te5[length - 1];
                System.arraycopy(te5VarArr2, 0, te5VarArr3, 0, i);
                System.arraycopy(te5VarArr2, i + 1, te5VarArr3, i, (length - i) - 1);
                te5VarArr = te5VarArr3;
            }
            while (!atomicReference.compareAndSet(te5VarArr2, te5VarArr)) {
                if (atomicReference.get() != te5VarArr2) {
                }
            }
            return;
        }
    }

    @Override // defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        cn1.d0(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.c.compareAndSet(false, true)) {
            eo1.E(th);
            return;
        }
        this.d = th;
        for (te5 te5Var : (te5[]) this.b.getAndSet(f)) {
            te5Var.b.onError(th);
        }
    }
}
