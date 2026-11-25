package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Unit;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qo6 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater j = AtomicIntegerFieldUpdater.newUpdater(qo6.class, "workerCtl$volatile");
    public static final /* synthetic */ long k = rp.a.objectFieldOffset(qo6.class.getDeclaredField("workerCtl$volatile"));
    public final o930 b;
    public final els c;
    public ro6 d;
    public long e;
    public long f;
    public int g;
    public boolean h;
    public final /* synthetic */ so6 i;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public qo6(so6 so6Var, int i) {
        this.i = so6Var;
        setDaemon(true);
        setContextClassLoader(so6.class.getClassLoader());
        this.b = new o930();
        this.c = new els();
        this.d = ro6.DORMANT;
        this.nextParkedWorker = so6.l;
        int iNanoTime = (int) System.nanoTime();
        this.g = iNanoTime == 0 ? 42 : iNanoTime;
        f(i);
    }

    public final eey a(boolean z) {
        eey eeyVarE;
        eey eeyVarE2;
        long j2;
        ro6 ro6Var = this.d;
        ro6 ro6Var2 = ro6.CPU_ACQUIRED;
        so6 so6Var = this.i;
        eey eeyVar = null;
        o930 o930Var = this.b;
        if (ro6Var != ro6Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = so6.j;
            do {
                j2 = atomicLongFieldUpdater.get(so6Var);
                if (((int) ((9223367638808264704L & j2) >> 42)) == 0) {
                    o930Var.getClass();
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = o930.b;
                        Unsafe unsafe = rp.a;
                        eey eeyVar2 = (eey) unsafe.getObjectVolatile(o930Var, o930.g);
                        if (eeyVar2 == null || !eeyVar2.c) {
                            int intVolatile = unsafe.getIntVolatile(o930Var, o930.f);
                            int intVolatile2 = unsafe.getIntVolatile(o930Var, o930.h);
                            while (intVolatile != intVolatile2 && rp.a.getIntVolatile(o930Var, o930.e) != 0) {
                                intVolatile2--;
                                eey eeyVarD = o930Var.d(intVolatile2, true);
                                if (eeyVarD != null) {
                                    eeyVar = eeyVarD;
                                    break;
                                }
                            }
                            break;
                        }
                        if (n830.l(o930Var, eeyVar2)) {
                            eeyVar = eeyVar2;
                            break;
                        }
                    }
                    if (eeyVar != null) {
                        return eeyVar;
                    }
                    eey eeyVar3 = (eey) so6Var.g.c();
                    return eeyVar3 == null ? i(1) : eeyVar3;
                }
            } while (!so6.j.compareAndSet(so6Var, j2, j2 - 4398046511104L));
            this.d = ro6.CPU_ACQUIRED;
        }
        if (z) {
            boolean z2 = d(so6Var.b * 2) == 0;
            if (z2 && (eeyVarE2 = e()) != null) {
                return eeyVarE2;
            }
            o930Var.getClass();
            eey eeyVarC = (eey) rp.a.getAndSetObject(o930Var, o930.g, (Object) null);
            if (eeyVarC == null) {
                eeyVarC = o930Var.c();
            }
            if (eeyVarC != null) {
                return eeyVarC;
            }
            if (!z2 && (eeyVarE = e()) != null) {
                return eeyVarE;
            }
        } else {
            eey eeyVarE3 = e();
            if (eeyVarE3 != null) {
                return eeyVarE3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i) {
        int i2 = this.g;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.g = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i6 & i5 : (Integer.MAX_VALUE & i5) % i;
    }

    public final eey e() {
        int iD = d(2);
        so6 so6Var = this.i;
        x0f x0fVar = so6Var.g;
        x0f x0fVar2 = so6Var.f;
        if (iD == 0) {
            eey eeyVar = (eey) x0fVar2.c();
            return eeyVar != null ? eeyVar : (eey) x0fVar.c();
        }
        eey eeyVar2 = (eey) x0fVar.c();
        return eeyVar2 != null ? eeyVar2 : (eey) x0fVar2.c();
    }

    public final void f(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.i.e);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(ro6 ro6Var) {
        ro6 ro6Var2 = this.d;
        boolean z = ro6Var2 == ro6.CPU_ACQUIRED;
        if (z) {
            so6.j.addAndGet(this.i, 4398046511104L);
        }
        if (ro6Var2 != ro6Var) {
            this.d = ro6Var;
        }
        return z;
    }

    public final eey i(int i) {
        int i2;
        long j2;
        eey eeyVarC;
        long j3;
        long j4;
        Unsafe unsafe;
        AtomicLongFieldUpdater atomicLongFieldUpdater = so6.j;
        so6 so6Var = this.i;
        int i3 = (int) (atomicLongFieldUpdater.get(so6Var) & 2097151);
        eey eeyVar = null;
        if (i3 < 2) {
            return null;
        }
        int iD = d(i3);
        int i4 = 0;
        long jMin = Long.MAX_VALUE;
        while (i4 < i3) {
            iD++;
            if (iD > i3) {
                iD = 1;
            }
            qo6 qo6Var = (qo6) so6Var.h.b(iD);
            if (qo6Var == null || qo6Var == this) {
                i2 = i3;
            } else {
                o930 o930Var = qo6Var.b;
                o930Var.getClass();
                if (i != 3) {
                    boolean z = i == 1;
                    Unsafe unsafe2 = rp.a;
                    j2 = 0;
                    int intVolatile = unsafe2.getIntVolatile(o930Var, o930.f);
                    int intVolatile2 = unsafe2.getIntVolatile(o930Var, o930.h);
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i3;
                                if (rp.a.getIntVolatile(o930Var, o930.e) == 0) {
                                }
                            } else {
                                i2 = i3;
                            }
                            int i5 = intVolatile + 1;
                            eey eeyVarD = o930Var.d(intVolatile, z);
                            if (eeyVarD != null) {
                                eeyVarC = eeyVarD;
                                break;
                            }
                            intVolatile = i5;
                            i3 = i2;
                        } else {
                            i2 = i3;
                        }
                        eeyVarC = eeyVar;
                        break;
                    }
                } else {
                    eeyVarC = o930Var.c();
                    i2 = i3;
                    j2 = 0;
                }
                els elsVar = this.c;
                if (eeyVarC == null) {
                    j3 = -1;
                    long j5 = o930.g;
                    while (true) {
                        eey eeyVar2 = (eey) rp.a.getObjectVolatile(o930Var, j5);
                        if (eeyVar2 != null) {
                            if (((eeyVar2.c ? 1 : 2) & i) != 0) {
                                oey.f.getClass();
                                o930 o930Var2 = o930Var;
                                long jNanoTime = System.nanoTime() - eeyVar2.b;
                                long j6 = oey.b;
                                if (jNanoTime < j6) {
                                    j4 = j6 - jNanoTime;
                                    break;
                                }
                                do {
                                    unsafe = rp.a;
                                    if (unsafe.compareAndSwapObject(o930Var2, o930.g, eeyVar2, (Object) null)) {
                                        elsVar.b = eeyVar2;
                                        j4 = -1;
                                        break;
                                    }
                                } while (unsafe.getObjectVolatile(o930Var2, j5) == eeyVar2);
                                o930Var = o930Var2;
                            }
                        }
                        j4 = -2;
                        break;
                    }
                } else {
                    elsVar.b = eeyVarC;
                    j4 = -1;
                    j3 = -1;
                }
                if (j4 == j3) {
                    eey eeyVar3 = (eey) elsVar.b;
                    elsVar.b = null;
                    return eeyVar3;
                }
                if (j4 > j2) {
                    jMin = Math.min(jMin, j4);
                }
            }
            i4++;
            i3 = i2;
            eeyVar = null;
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.f = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        loop0: while (true) {
            boolean z = false;
            while (true) {
                if (so6.k.get(this.i) != 1) {
                    ro6 ro6Var = this.d;
                    ro6 ro6Var2 = ro6.TERMINATED;
                    if (ro6Var == ro6Var2) {
                        break loop0;
                    }
                    eey eeyVarA = a(this.h);
                    if (eeyVarA != null) {
                        this.f = 0L;
                        so6 so6Var = this.i;
                        this.e = 0L;
                        if (this.d == ro6.PARKING) {
                            this.d = ro6.BLOCKING;
                        }
                        if (!eeyVarA.c) {
                            try {
                                eeyVarA.run();
                                break;
                            } catch (Throwable th) {
                                Thread threadCurrentThread = Thread.currentThread();
                                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                                break;
                            }
                        }
                        if (h(ro6.BLOCKING) && !so6Var.g() && !so6Var.f(so6.j.get(so6Var))) {
                            so6Var.g();
                        }
                        try {
                            eeyVarA.run();
                        } catch (Throwable th2) {
                            Thread threadCurrentThread2 = Thread.currentThread();
                            threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                        }
                        so6.j.addAndGet(so6Var, -2097152L);
                        if (this.d == ro6Var2) {
                            break;
                        }
                        this.d = ro6.DORMANT;
                        break;
                    }
                    this.h = false;
                    if (this.f == 0) {
                        Object obj = this.nextParkedWorker;
                        pq8 pq8Var = so6.l;
                        if (obj != pq8Var) {
                            int i = -1;
                            rp.a.putIntVolatile(this, k, -1);
                            while (this.nextParkedWorker != so6.l) {
                                Unsafe unsafe = rp.a;
                                long j2 = k;
                                if (unsafe.getIntVolatile(this, j2) != i) {
                                    break;
                                }
                                so6 so6Var2 = this.i;
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = so6.k;
                                if (atomicIntegerFieldUpdater.get(so6Var2) == 1) {
                                    break;
                                }
                                ro6 ro6Var3 = this.d;
                                ro6 ro6Var4 = ro6.TERMINATED;
                                if (ro6Var3 == ro6Var4) {
                                    break;
                                }
                                h(ro6.PARKING);
                                Thread.interrupted();
                                if (this.e == 0) {
                                    this.e = System.nanoTime() + this.i.d;
                                }
                                LockSupport.parkNanos(this.i.d);
                                if (System.nanoTime() - this.e >= 0) {
                                    this.e = 0L;
                                    so6 so6Var3 = this.i;
                                    synchronized (so6Var3.h) {
                                        try {
                                            if (!(atomicIntegerFieldUpdater.get(so6Var3) == 1)) {
                                                AtomicLongFieldUpdater atomicLongFieldUpdater = so6.j;
                                                if (((int) (atomicLongFieldUpdater.get(so6Var3) & 2097151)) > so6Var3.b && unsafe.compareAndSwapInt(this, j2, -1, 1)) {
                                                    int i2 = this.indexInArray;
                                                    f(0);
                                                    so6Var3.e(this, i2, 0);
                                                    int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(so6Var3) & 2097151);
                                                    if (andDecrement != i2) {
                                                        Object objB = so6Var3.h.b(andDecrement);
                                                        objB.getClass();
                                                        qo6 qo6Var = (qo6) objB;
                                                        so6Var3.h.c(i2, qo6Var);
                                                        qo6Var.f(i2);
                                                        so6Var3.e(qo6Var, andDecrement, i2);
                                                    }
                                                    so6Var3.h.c(andDecrement, null);
                                                    Unit unit = Unit.a;
                                                    this.d = ro6Var4;
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                }
                                i = -1;
                            }
                        } else {
                            so6 so6Var4 = this.i;
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = so6.i;
                            if (this.nextParkedWorker == pq8Var) {
                                while (true) {
                                    long j3 = atomicLongFieldUpdater2.get(so6Var4);
                                    int i3 = this.indexInArray;
                                    this.nextParkedWorker = so6Var4.h.b((int) (j3 & 2097151));
                                    so6 so6Var5 = so6Var4;
                                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                                    if (atomicLongFieldUpdater3.compareAndSet(so6Var5, j3, ((j3 + 2097152) & (-2097152)) | ((long) i3))) {
                                        break;
                                    }
                                    atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                    so6Var4 = so6Var5;
                                }
                            }
                        }
                    } else {
                        if (z) {
                            h(ro6.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f);
                            this.f = 0L;
                            break;
                        }
                        z = true;
                    }
                } else {
                    break loop0;
                }
            }
        }
        h(ro6.TERMINATED);
    }
}
