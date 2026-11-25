package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class th4 extends nbv {
    public final sm3 h;
    public final /* synthetic */ AtomicReferenceArray i;

    public th4(long j, th4 th4Var, sm3 sm3Var, int i) {
        super(j, th4Var, i);
        this.h = sm3Var;
        this.i = new AtomicReferenceArray(um3.b * 2);
    }

    @Override // defpackage.nbv
    public final int g() {
        return um3.b;
    }

    @Override // defpackage.nbv
    public final void h(int i, CoroutineContext coroutineContext) {
        sm3 sm3Var;
        int i2 = um3.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        Object obj = this.i.get(i * 2);
        while (true) {
            Object objL = l(i);
            boolean z2 = objL instanceof hq20;
            sm3Var = this.h;
            if (z2 || (objL instanceof iq20)) {
                if (k(i, objL, z ? um3.j : um3.k)) {
                    n(i, null);
                    m(i, !z);
                    if (z) {
                        sm3Var.getClass();
                        Function1 function1 = sm3Var.c;
                        if (function1 != null) {
                            rzi.B(function1, obj, coroutineContext);
                            return;
                        }
                        return;
                    }
                    return;
                }
            } else {
                if (objL == um3.j || objL == um3.k) {
                    break;
                }
                if (objL != um3.g && objL != um3.f) {
                    if (objL == um3.i || objL == um3.d || objL == um3.l) {
                        return;
                    }
                    lr6.i(objL, "unexpected state: ");
                    return;
                }
            }
        }
        n(i, null);
        if (z) {
            sm3Var.getClass();
            Function1 function2 = sm3Var.c;
            if (function2 != null) {
                rzi.B(function2, obj, coroutineContext);
            }
        }
    }

    public final boolean k(int i, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i2 = (i * 2) + 1;
        do {
            atomicReferenceArray = this.i;
            if (atomicReferenceArray.compareAndSet(i2, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i2) == obj);
        return false;
    }

    public final Object l(int i) {
        return this.i.get((i * 2) + 1);
    }

    public final void m(int i, boolean z) {
        if (z) {
            sm3 sm3Var = this.h;
            sm3Var.getClass();
            sm3Var.L((this.e * ((long) um3.b)) + ((long) i));
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.i.set(i * 2, obj);
    }

    public final void o(int i, Object obj) {
        this.i.set((i * 2) + 1, obj);
    }
}
