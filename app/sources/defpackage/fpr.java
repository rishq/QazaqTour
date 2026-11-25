package defpackage;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fpr extends rid {
    public static final epr[] e = new epr[0];
    public static final epr[] f = new epr[0];
    public final AtomicReference c = new AtomicReference(f);
    public Throwable d;

    @Override // defpackage.xhx
    public final void a() {
        AtomicReference atomicReference = this.c;
        Object obj = atomicReference.get();
        Object obj2 = e;
        if (obj == obj2) {
            return;
        }
        epr[] eprVarArr = (epr[]) atomicReference.getAndSet(obj2);
        for (epr eprVar : eprVarArr) {
            if (eprVar.get() != Long.MIN_VALUE) {
                eprVar.b.a();
            }
        }
    }

    @Override // defpackage.xhx
    public final void e(bix bixVar) {
        if (this.c.get() == e) {
            bixVar.cancel();
        } else {
            bixVar.request(Long.MAX_VALUE);
        }
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        long j;
        long j2;
        cn1.d0(obj, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        for (epr eprVar : (epr[]) this.c.get()) {
            xhx xhxVar = eprVar.b;
            long j3 = eprVar.get();
            if (j3 != Long.MIN_VALUE) {
                if (j3 != 0) {
                    xhxVar.g(obj);
                    do {
                        j = eprVar.get();
                        if (j == Long.MIN_VALUE || j == Long.MAX_VALUE) {
                            break;
                        }
                        j2 = j - 1;
                        if (j2 < 0) {
                            eo1.E(new IllegalStateException(d6e.i(j2, "More produced than requested: ")));
                            j2 = 0;
                        }
                    } while (!eprVar.compareAndSet(j, j2));
                } else {
                    eprVar.cancel();
                    xhxVar.onError(new MissingBackpressureException("Could not emit value due to lack of requests"));
                }
            }
        }
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        cn1.d0(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        AtomicReference atomicReference = this.c;
        Object obj = atomicReference.get();
        Object obj2 = e;
        if (obj == obj2) {
            eo1.E(th);
            return;
        }
        this.d = th;
        for (epr eprVar : (epr[]) atomicReference.getAndSet(obj2)) {
            if (eprVar.get() != Long.MIN_VALUE) {
                eprVar.b.onError(th);
            } else {
                eo1.E(th);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.egd
    public final void p(xhx xhxVar) {
        epr eprVar = new epr(xhxVar, this);
        xhxVar.e(eprVar);
        while (true) {
            AtomicReference atomicReference = this.c;
            epr[] eprVarArr = (epr[]) atomicReference.get();
            if (eprVarArr == e) {
                Throwable th = this.d;
                if (th != null) {
                    xhxVar.onError(th);
                    return;
                } else {
                    xhxVar.a();
                    return;
                }
            }
            int length = eprVarArr.length;
            epr[] eprVarArr2 = new epr[length + 1];
            System.arraycopy(eprVarArr, 0, eprVarArr2, 0, length);
            eprVarArr2[length] = eprVar;
            do {
                if (atomicReference.compareAndSet(eprVarArr, eprVarArr2)) {
                    if (eprVar.get() == Long.MIN_VALUE) {
                        r(eprVar);
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == eprVarArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r(epr eprVar) {
        epr[] eprVarArr;
        while (true) {
            AtomicReference atomicReference = this.c;
            epr[] eprVarArr2 = (epr[]) atomicReference.get();
            if (eprVarArr2 == e || eprVarArr2 == (eprVarArr = f)) {
                return;
            }
            int length = eprVarArr2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (eprVarArr2[i] == eprVar) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length != 1) {
                eprVarArr = new epr[length - 1];
                System.arraycopy(eprVarArr2, 0, eprVarArr, 0, i);
                System.arraycopy(eprVarArr2, i + 1, eprVarArr, i, (length - i) - 1);
            }
            while (!atomicReference.compareAndSet(eprVarArr2, eprVarArr)) {
                if (atomicReference.get() != eprVarArr2) {
                }
            }
            return;
        }
    }
}
