package defpackage;

import io.ktor.util.date.GMTDateParser;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class so6 implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater i = AtomicLongFieldUpdater.newUpdater(so6.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater j = AtomicLongFieldUpdater.newUpdater(so6.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater k = AtomicIntegerFieldUpdater.newUpdater(so6.class, "_isTerminated$volatile");
    public static final pq8 l = new pq8("NOT_IN_STACK", (byte) 4);
    private volatile /* synthetic */ int _isTerminated$volatile;
    public final int b;
    public final int c;
    private volatile /* synthetic */ long controlState$volatile;
    public final long d;
    public final String e;
    public final x0f f;
    public final x0f g;
    public final h8t h;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public so6(long j2, String str, int i2, int i3) {
        this.b = i2;
        this.c = i3;
        this.d = j2;
        this.e = str;
        if (i2 < 1) {
            wg3.l(d6e.h(i2, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i3 < i2) {
            wg3.l(d6e.l("Max pool size ", i3, i2, " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i3 > 2097150) {
            wg3.l(d6e.h(i3, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j2 <= 0) {
            wg3.l(d6e.j(j2, "Idle worker keep alive time ", " must be positive"));
            throw null;
        }
        this.f = new x0f();
        this.g = new x0f();
        this.h = new h8t((i2 + 1) * 2);
        this.controlState$volatile = ((long) i2) << 42;
    }

    public static /* synthetic */ void c(so6 so6Var, Runnable runnable, int i2) {
        so6Var.b(runnable, false, (i2 & 4) == 0);
    }

    public final int a() {
        synchronized (this.h) {
            try {
                if (k.get(this) == 1) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = j;
                long j2 = atomicLongFieldUpdater.get(this);
                int i2 = (int) (j2 & 2097151);
                int i3 = i2 - ((int) ((j2 & 4398044413952L) >> 21));
                if (i3 < 0) {
                    i3 = 0;
                }
                if (i3 >= this.b) {
                    return 0;
                }
                if (i2 >= this.c) {
                    return 0;
                }
                int i4 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i4 <= 0 || this.h.b(i4) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                qo6 qo6Var = new qo6(this, i4);
                this.h.c(i4, qo6Var);
                if (i4 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i5 = i3 + 1;
                qo6Var.start();
                return i5;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(Runnable runnable, boolean z, boolean z2) {
        eey keyVar;
        ro6 ro6Var;
        oey.f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof eey) {
            keyVar = (eey) runnable;
            keyVar.b = jNanoTime;
            keyVar.c = z;
        } else {
            keyVar = new key(runnable, jNanoTime, z);
        }
        boolean z3 = keyVar.c;
        AtomicLongFieldUpdater atomicLongFieldUpdater = j;
        long jAddAndGet = z3 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        qo6 qo6Var = threadCurrentThread instanceof qo6 ? (qo6) threadCurrentThread : null;
        if (qo6Var == null || qo6Var.i != this) {
            qo6Var = null;
        }
        if (qo6Var != null && (ro6Var = qo6Var.d) != ro6.TERMINATED && (keyVar.c || ro6Var != ro6.BLOCKING)) {
            qo6Var.h = true;
            o930 o930Var = qo6Var.b;
            if (z2) {
                keyVar = o930Var.a(keyVar);
            } else {
                o930Var.getClass();
                eey eeyVar = (eey) rp.a.getAndSetObject(o930Var, o930.g, keyVar);
                keyVar = eeyVar == null ? null : o930Var.a(eeyVar);
            }
        }
        if (keyVar != null) {
            if (!(keyVar.c ? this.g.a(keyVar) : this.f.a(keyVar))) {
                throw new RejectedExecutionException(u.p(new StringBuilder(), this.e, " was terminated"));
            }
        }
        if (z3) {
            if (g() || f(jAddAndGet)) {
                return;
            }
            g();
            return;
        }
        if (g() || f(atomicLongFieldUpdater.get(this))) {
            return;
        }
        g();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00a1  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i2;
        eey eeyVarA;
        if (k.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            qo6 qo6Var = threadCurrentThread instanceof qo6 ? (qo6) threadCurrentThread : null;
            if (qo6Var == null || qo6Var.i != this) {
                qo6Var = null;
            }
            synchronized (this.h) {
                i2 = (int) (j.get(this) & 2097151);
            }
            if (1 <= i2) {
                int i3 = 1;
                while (true) {
                    Object objB = this.h.b(i3);
                    objB.getClass();
                    qo6 qo6Var2 = (qo6) objB;
                    if (qo6Var2 != qo6Var) {
                        while (qo6Var2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(qo6Var2);
                            qo6Var2.join(10000L);
                        }
                        o930 o930Var = qo6Var2.b;
                        x0f x0fVar = this.g;
                        o930Var.getClass();
                        eey eeyVar = (eey) rp.a.getAndSetObject(o930Var, o930.g, (Object) null);
                        if (eeyVar != null) {
                            x0fVar.a(eeyVar);
                        }
                        while (true) {
                            eey eeyVarC = o930Var.c();
                            if (eeyVarC == null) {
                                break;
                            } else {
                                x0fVar.a(eeyVarC);
                            }
                        }
                    }
                    if (i3 == i2) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            x0f x0fVar2 = this.g;
            while (true) {
                jcj jcjVar = (jcj) rp.a.getObjectVolatile(x0fVar2, hcj.b);
                if (jcjVar.b()) {
                    break;
                } else {
                    coi.p(x0fVar2, jcjVar, jcjVar.c());
                }
            }
            x0f x0fVar3 = this.f;
            while (true) {
                jcj jcjVar2 = (jcj) rp.a.getObjectVolatile(x0fVar3, hcj.b);
                if (jcjVar2.b()) {
                    break;
                } else {
                    coi.p(x0fVar3, jcjVar2, jcjVar2.c());
                }
            }
            while (true) {
                if (qo6Var != null) {
                    eeyVarA = qo6Var.a(true);
                    if (eeyVarA == null) {
                        eeyVarA = (eey) this.f.c();
                        if (eeyVarA == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    eeyVarA = (eey) this.f.c();
                    if (eeyVarA == null && (eeyVarA = (eey) this.g.c()) == null) {
                        break;
                    }
                }
                try {
                    eeyVarA.run();
                } catch (Throwable th) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
                }
            }
            if (qo6Var != null) {
                qo6Var.h(ro6.TERMINATED);
            }
            i.set(this, 0L);
            j.set(this, 0L);
        }
    }

    public final void e(qo6 qo6Var, int i2, int i3) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = i;
            long j2 = atomicLongFieldUpdater.get(this);
            int i4 = (int) (2097151 & j2);
            long j3 = (2097152 + j2) & (-2097152);
            if (i4 == i2) {
                if (i3 == 0) {
                    Object objC = qo6Var.c();
                    while (true) {
                        if (objC == l) {
                            i4 = -1;
                            break;
                        }
                        if (objC == null) {
                            i4 = 0;
                            break;
                        }
                        qo6 qo6Var2 = (qo6) objC;
                        int iB = qo6Var2.b();
                        if (iB != 0) {
                            i4 = iB;
                            break;
                        }
                        objC = qo6Var2.c();
                    }
                } else {
                    i4 = i3;
                }
            }
            if (i4 >= 0) {
                long j4 = j3 | ((long) i4);
                so6 so6Var = this;
                if (atomicLongFieldUpdater.compareAndSet(so6Var, j2, j4)) {
                    return;
                } else {
                    this = so6Var;
                }
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(this, runnable, 6);
    }

    public final boolean f(long j2) {
        int i2 = ((int) (2097151 & j2)) - ((int) ((j2 & 4398044413952L) >> 21));
        if (i2 < 0) {
            i2 = 0;
        }
        int i3 = this.b;
        if (i2 < i3) {
            int iA = a();
            if (iA == 1 && i3 > 1) {
                a();
            }
            if (iA > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean g() {
        so6 so6Var;
        pq8 pq8Var;
        int iB;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = i;
            long j2 = atomicLongFieldUpdater.get(this);
            qo6 qo6Var = (qo6) this.h.b((int) (2097151 & j2));
            if (qo6Var == null) {
                qo6Var = null;
                so6Var = this;
            } else {
                long j3 = (2097152 + j2) & (-2097152);
                Object objC = qo6Var.c();
                while (true) {
                    pq8Var = l;
                    if (objC == pq8Var) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    qo6 qo6Var2 = (qo6) objC;
                    iB = qo6Var2.b();
                    if (iB != 0) {
                        break;
                    }
                    objC = qo6Var2.c();
                    atomicLongFieldUpdater = atomicLongFieldUpdater;
                    this = this;
                }
                if (iB >= 0) {
                    so6 so6Var2 = this;
                    boolean zCompareAndSet = atomicLongFieldUpdater.compareAndSet(so6Var2, j2, j3 | ((long) iB));
                    so6Var = so6Var2;
                    if (zCompareAndSet) {
                        qo6Var.g(pq8Var);
                    }
                    this = so6Var;
                } else {
                    continue;
                }
            }
            if (qo6Var == null) {
                return false;
            }
            if (qo6.j.compareAndSet(qo6Var, -1, 0)) {
                LockSupport.unpark(qo6Var);
                return true;
            }
            this = so6Var;
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        h8t h8tVar = this.h;
        int iA = h8tVar.a();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 1; i7 < iA; i7++) {
            qo6 qo6Var = (qo6) h8tVar.b(i7);
            if (qo6Var != null) {
                o930 o930Var = qo6Var.b;
                o930Var.getClass();
                Object objectVolatile = rp.a.getObjectVolatile(o930Var, o930.g);
                int iB = o930Var.b();
                if (objectVolatile != null) {
                    iB++;
                }
                int i8 = po6.a[qo6Var.d.ordinal()];
                if (i8 == 1) {
                    i4++;
                } else if (i8 == 2) {
                    i3++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(iB);
                    sb.append('b');
                    arrayList.add(sb.toString());
                } else if (i8 == 3) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iB);
                    sb2.append('c');
                    arrayList.add(sb2.toString());
                } else if (i8 == 4) {
                    i5++;
                    if (iB > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(iB);
                        sb3.append(GMTDateParser.DAY_OF_MONTH);
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (i8 != 5) {
                        k530.a();
                        return null;
                    }
                    i6++;
                }
            }
        }
        long j2 = j.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.e);
        sb4.append('@');
        sb4.append(yg8.E(this));
        sb4.append("[Pool Size {core = ");
        int i9 = this.b;
        sb4.append(i9);
        sb4.append(", max = ");
        h18.o(this.c, i2, "}, Worker States {CPU = ", ", blocking = ", sb4);
        h18.o(i3, i4, ", parked = ", ", dormant = ", sb4);
        h18.o(i5, i6, ", terminated = ", "}, running workers queues = ", sb4);
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.f.b());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.g.b());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j2));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j2) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i9 - ((int) ((j2 & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
