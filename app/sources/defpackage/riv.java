package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public class riv {
    public static final /* synthetic */ AtomicLongFieldUpdater d;
    public static final /* synthetic */ AtomicLongFieldUpdater e;
    public static final /* synthetic */ AtomicIntegerFieldUpdater f;
    public static final /* synthetic */ long g;
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long i;
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final int b;
    public final x4u c;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = rp.a;
        h = unsafe.objectFieldOffset(riv.class.getDeclaredField("head$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(riv.class, "deqIdx$volatile");
        i = unsafe.objectFieldOffset(riv.class.getDeclaredField("tail$volatile"));
        e = AtomicLongFieldUpdater.newUpdater(riv.class, "enqIdx$volatile");
        f = AtomicIntegerFieldUpdater.newUpdater(riv.class, "_availablePermits$volatile");
        g = unsafe.objectFieldOffset(riv.class.getDeclaredField("_availablePermits$volatile"));
    }

    public riv(int i2, int i3) {
        this.b = i2;
        if (i2 <= 0) {
            wg3.l(fbu.f(i2, "Semaphore should have at least 1 permit, but had "));
            throw null;
        }
        if (i3 < 0 || i3 > i2) {
            wg3.l(fbu.f(i2, "The number of acquired permits should be in 0.."));
            throw null;
        }
        uiv uivVar = new uiv(0L, null, 2);
        this.head$volatile = uivVar;
        this.tail$volatile = uivVar;
        this._availablePermits$volatile = i2 - i3;
        this.c = new x4u(this, (byte) 8);
    }

    public final Object d(yk6 yk6Var) {
        int andDecrement;
        do {
            andDecrement = f.getAndDecrement(this);
        } while (andDecrement > this.b);
        if (andDecrement > 0) {
            return Unit.a;
        }
        d74 d74VarI = uq50.I(ozg.b(yk6Var));
        try {
            if (!f(d74VarI)) {
                e(d74VarI);
            }
            Object objO = d74VarI.o();
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            if (objO != vo6Var) {
                objO = Unit.a;
            }
            return objO == vo6Var ? objO : Unit.a;
        } catch (Throwable th) {
            d74VarI.A();
            throw th;
        }
    }

    public final void e(c74 c74Var) {
        while (true) {
            int andDecrement = f.getAndDecrement(this);
            if (andDecrement <= this.b) {
                if (andDecrement > 0) {
                    c74Var.v(Unit.a, this.c);
                    return;
                } else if (f((hq20) c74Var)) {
                    return;
                }
            }
        }
    }

    public final boolean f(hq20 hq20Var) {
        Object objN;
        Unsafe unsafe;
        riv rivVar = this;
        Unsafe unsafe2 = rp.a;
        long j = i;
        uiv uivVar = (uiv) unsafe2.getObjectVolatile(rivVar, j);
        long andIncrement = e.getAndIncrement(rivVar);
        piv pivVar = piv.b;
        long j2 = andIncrement / ((long) tiv.f);
        loop0: while (true) {
            objN = cn1.N(uivVar, j2, pivVar);
            if (p45.R(objN)) {
                break;
            }
            nbv nbvVarP = p45.P(objN);
            while (true) {
                nbv nbvVar = (nbv) rp.a.getObjectVolatile(rivVar, j);
                if (nbvVar.e >= nbvVarP.e) {
                    rivVar = this;
                    break loop0;
                }
                if (!nbvVarP.j()) {
                    break;
                }
                do {
                    unsafe = rp.a;
                    rivVar = this;
                    if (unsafe.compareAndSwapObject(rivVar, i, nbvVar, nbvVarP)) {
                        if (!nbvVar.f()) {
                            break loop0;
                        }
                        nbvVar.e();
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(rivVar, j) == nbvVar);
                if (nbvVarP.f()) {
                    nbvVarP.e();
                }
            }
            rivVar = this;
        }
        uiv uivVar2 = (uiv) p45.P(objN);
        AtomicReferenceArray atomicReferenceArray = uivVar2.h;
        int i2 = (int) (andIncrement % ((long) tiv.f));
        while (!atomicReferenceArray.compareAndSet(i2, null, hq20Var)) {
            if (atomicReferenceArray.get(i2) != null) {
                pq8 pq8Var = tiv.b;
                pq8 pq8Var2 = tiv.c;
                while (!atomicReferenceArray.compareAndSet(i2, pq8Var, pq8Var2)) {
                    if (atomicReferenceArray.get(i2) != pq8Var) {
                        return false;
                    }
                }
                ((c74) hq20Var).v(Unit.a, rivVar.c);
                return true;
            }
        }
        hq20Var.b(uivVar2, i2);
        return true;
    }

    public final int g() {
        return Math.max(rp.a.getIntVolatile(this, g), 0);
    }

    public final void h() {
        Unsafe unsafe;
        long j;
        int intVolatile;
        int i2;
        Object objN;
        boolean z;
        Unsafe unsafe2;
        do {
            int andIncrement = f.getAndIncrement(this);
            int i3 = this.b;
            if (andIncrement >= i3) {
                do {
                    unsafe = rp.a;
                    j = g;
                    intVolatile = unsafe.getIntVolatile(this, j);
                    i2 = this.b;
                    if (intVolatile <= i2) {
                        break;
                    }
                } while (!unsafe.compareAndSwapInt(this, j, intVolatile, i2));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i3).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe3 = rp.a;
            long j2 = h;
            uiv uivVar = (uiv) unsafe3.getObjectVolatile(this, j2);
            long andIncrement2 = d.getAndIncrement(this);
            long j3 = andIncrement2 / ((long) tiv.f);
            qiv qivVar = qiv.b;
            while (true) {
                objN = cn1.N(uivVar, j3, qivVar);
                if (!p45.R(objN)) {
                    nbv nbvVarP = p45.P(objN);
                    while (true) {
                        nbv nbvVar = (nbv) rp.a.getObjectVolatile(this, j2);
                        if (nbvVar.e >= nbvVarP.e) {
                            break;
                        }
                        if (!nbvVarP.j()) {
                            break;
                        }
                        do {
                            unsafe2 = rp.a;
                            if (unsafe2.compareAndSwapObject(this, h, nbvVar, nbvVarP)) {
                                if (!nbvVar.f()) {
                                    break;
                                }
                                nbvVar.e();
                                break;
                            }
                        } while (unsafe2.getObjectVolatile(this, j2) == nbvVar);
                        if (nbvVarP.f()) {
                            nbvVarP.e();
                        }
                    }
                } else {
                    break;
                }
            }
            uiv uivVar2 = (uiv) p45.P(objN);
            AtomicReferenceArray atomicReferenceArray = uivVar2.h;
            uivVar2.b();
            z = false;
            if (uivVar2.e <= j3) {
                int i4 = (int) (andIncrement2 % ((long) tiv.f));
                Object andSet = atomicReferenceArray.getAndSet(i4, tiv.b);
                if (andSet == null) {
                    int i5 = tiv.a;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= i5) {
                            pq8 pq8Var = tiv.b;
                            pq8 pq8Var2 = tiv.d;
                            do {
                                if (atomicReferenceArray.compareAndSet(i4, pq8Var, pq8Var2)) {
                                    z = true;
                                    break;
                                }
                            } while (atomicReferenceArray.get(i4) == pq8Var);
                            z = !z;
                            break;
                        }
                        if (atomicReferenceArray.get(i4) == tiv.c) {
                            z = true;
                            break;
                        }
                        i6++;
                    }
                } else if (andSet != tiv.e) {
                    if (andSet instanceof c74) {
                        c74 c74Var = (c74) andSet;
                        pq8 pq8VarR = c74Var.r(Unit.a, this.c);
                        if (pq8VarR != null) {
                            c74Var.x(pq8VarR);
                            z = true;
                            break;
                            break;
                        }
                    } else if (!(andSet instanceof wdv)) {
                        lr6.i(andSet, "unexpected: ");
                        return;
                    } else if (((wdv) andSet).i(this, Unit.a) == 0) {
                        z = true;
                        break;
                        break;
                    }
                }
            }
        } while (!z);
    }

    public final boolean i() {
        riv rivVar;
        while (true) {
            Unsafe unsafe = rp.a;
            long j = g;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > this.b) {
                while (true) {
                    Unsafe unsafe2 = rp.a;
                    long j2 = g;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    int i2 = this.b;
                    if (intVolatile2 <= i2) {
                        rivVar = this;
                        break;
                    }
                    riv rivVar2 = this;
                    rivVar = rivVar2;
                    if (unsafe2.compareAndSwapInt(rivVar2, j2, intVolatile2, i2)) {
                        break;
                    }
                    this = rivVar;
                }
            } else {
                rivVar = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(rivVar, j, intVolatile, intVolatile - 1)) {
                    return true;
                }
            }
            this = rivVar;
        }
    }
}
