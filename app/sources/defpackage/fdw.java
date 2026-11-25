package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class fdw extends ddw implements hfw {
    public static final edw[] g = new edw[0];
    public static final edw[] h = new edw[0];
    public final ddw b;
    public final AtomicInteger c = new AtomicInteger();
    public final AtomicReference d = new AtomicReference(g);
    public Object e;
    public Throwable f;

    public fdw(ddw ddwVar) {
        this.b = ddwVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ddw
    public final void k(hfw hfwVar) {
        edw edwVar = new edw(hfwVar, this);
        hfwVar.c(edwVar);
        while (true) {
            AtomicReference atomicReference = this.d;
            edw[] edwVarArr = (edw[]) atomicReference.get();
            if (edwVarArr == h) {
                Throwable th = this.f;
                if (th != null) {
                    hfwVar.onError(th);
                    return;
                } else {
                    hfwVar.onSuccess(this.e);
                    return;
                }
            }
            int length = edwVarArr.length;
            edw[] edwVarArr2 = new edw[length + 1];
            System.arraycopy(edwVarArr, 0, edwVarArr2, 0, length);
            edwVarArr2[length] = edwVar;
            do {
                if (atomicReference.compareAndSet(edwVarArr, edwVarArr2)) {
                    if (edwVar.get()) {
                        o(edwVar);
                    }
                    if (this.c.getAndIncrement() == 0) {
                        this.b.j(this);
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == edwVarArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o(edw edwVar) {
        edw[] edwVarArr;
        while (true) {
            AtomicReference atomicReference = this.d;
            edw[] edwVarArr2 = (edw[]) atomicReference.get();
            int length = edwVarArr2.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (edwVarArr2[i] == edwVar) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                edwVarArr = g;
            } else {
                edw[] edwVarArr3 = new edw[length - 1];
                System.arraycopy(edwVarArr2, 0, edwVarArr3, 0, i);
                System.arraycopy(edwVarArr2, i + 1, edwVarArr3, i, (length - i) - 1);
                edwVarArr = edwVarArr3;
            }
            while (!atomicReference.compareAndSet(edwVarArr2, edwVarArr)) {
                if (atomicReference.get() != edwVarArr2) {
                }
            }
            return;
        }
    }

    @Override // defpackage.hfw
    public final void onError(Throwable th) {
        this.f = th;
        for (edw edwVar : (edw[]) this.d.getAndSet(h)) {
            if (!edwVar.get()) {
                edwVar.b.onError(th);
            }
        }
    }

    @Override // defpackage.hfw
    public final void onSuccess(Object obj) {
        this.e = obj;
        for (edw edwVar : (edw[]) this.d.getAndSet(h)) {
            if (!edwVar.get()) {
                edwVar.b.onSuccess(obj);
            }
        }
    }

    @Override // defpackage.hfw
    public final void c(cj9 cj9Var) {
    }
}
