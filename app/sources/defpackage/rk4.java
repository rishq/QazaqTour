package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rk4 extends p7h {
    public final d74 h;

    public rk4(d74 d74Var) {
        this.h = d74Var;
    }

    @Override // defpackage.p7h
    public final boolean j() {
        return true;
    }

    @Override // defpackage.p7h
    public final void k(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        u7h u7hVarI = i();
        d74 d74Var = this.h;
        Throwable thN = d74Var.n(u7hVarI);
        if (d74Var.w()) {
            Continuation continuation = d74Var.e;
            continuation.getClass();
            ji9 ji9Var = (ji9) continuation;
            long j = ji9.i;
            loop0: while (true) {
                Object objectVolatile = rp.a.getObjectVolatile(ji9Var, j);
                pq8 pq8Var = al6.k;
                if (Intrinsics.f(objectVolatile, pq8Var)) {
                    do {
                        unsafe = rp.a;
                        if (unsafe.compareAndSwapObject(ji9Var, ji9.i, pq8Var, thN)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(ji9Var, j) == pq8Var);
                } else {
                    if (objectVolatile instanceof Throwable) {
                        return;
                    }
                    do {
                        unsafe2 = rp.a;
                        if (unsafe2.compareAndSwapObject(ji9Var, ji9.i, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(ji9Var, j) == objectVolatile);
                }
            }
        }
        d74Var.cancel(thN);
        if (d74Var.w()) {
            return;
        }
        d74Var.l();
    }
}
