package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zhn extends AtomicInteger implements cj9, mzn {
    public static final yhn[] q = new yhn[0];
    public static final yhn[] r = new yhn[0];
    public final mzn b;
    public final x3e c;
    public final int d;
    public final int e;
    public volatile ocw f;
    public volatile boolean g;
    public final c92 h = new c92();
    public volatile boolean i;
    public final AtomicReference j;
    public cj9 k;
    public long l;
    public long m;
    public int n;
    public final ArrayDeque o;
    public int p;

    public zhn(mzn mznVar, x3e x3eVar, int i, int i2) {
        this.b = mznVar;
        this.c = x3eVar;
        this.d = i;
        this.e = i2;
        if (i != Integer.MAX_VALUE) {
            this.o = new ArrayDeque(i);
        }
        this.j = new AtomicReference(q);
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        if (this.g) {
            return;
        }
        this.g = true;
        e();
    }

    public final boolean b() {
        if (!this.i) {
            if (((Throwable) this.h.get()) == null) {
                return false;
            }
            d();
            Throwable thB = jza.b(this.h);
            if (thB != jza.a) {
                this.b.onError(thB);
            }
        }
        return true;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        if (jj9.validate(this.k, cj9Var)) {
            this.k = cj9Var;
            this.b.c(this);
        }
    }

    public final boolean d() {
        yhn[] yhnVarArr;
        this.k.dispose();
        AtomicReference atomicReference = this.j;
        yhn[] yhnVarArr2 = (yhn[]) atomicReference.get();
        yhn[] yhnVarArr3 = r;
        if (yhnVarArr2 == yhnVarArr3 || (yhnVarArr = (yhn[]) atomicReference.getAndSet(yhnVarArr3)) == yhnVarArr3) {
            return false;
        }
        for (yhn yhnVar : yhnVarArr) {
            yhnVar.getClass();
            jj9.dispose(yhnVar);
        }
        return true;
    }

    @Override // defpackage.cj9
    public final void dispose() {
        Throwable thB;
        if (this.i) {
            return;
        }
        this.i = true;
        if (!d() || (thB = jza.b(this.h)) == null || thB == jza.a) {
            return;
        }
        eo1.E(thB);
    }

    public final void e() {
        if (getAndIncrement() == 0) {
            f();
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x011f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:89:0x0101 A[PHI: r4
  0x0101: PHI (r4v6 int) = (r4v4 int), (r4v7 int) binds: [B:76:0x00e0, B:88:0x00ff] A[DONT_GENERATE, DONT_INLINE]] */
    public final void f() {
        int size;
        boolean z;
        mzn mznVar = this.b;
        int iAddAndGet = 1;
        while (!b()) {
            ocw ocwVar = this.f;
            int i = 0;
            if (ocwVar != null) {
                while (!b()) {
                    Object objPoll = ocwVar.poll();
                    if (objPoll != null) {
                        mznVar.g(objPoll);
                        i++;
                    }
                }
                return;
            }
            if (i == 0) {
                boolean z2 = this.g;
                ocw ocwVar2 = this.f;
                yhn[] yhnVarArr = (yhn[]) this.j.get();
                int length = yhnVarArr.length;
                if (this.d != Integer.MAX_VALUE) {
                    synchronized (this) {
                        size = this.o.size();
                    }
                } else {
                    size = 0;
                }
                if (z2 && ((ocwVar2 == null || ocwVar2.isEmpty()) && length == 0 && size == 0)) {
                    Throwable thB = jza.b(this.h);
                    if (thB != jza.a) {
                        if (thB == null) {
                            mznVar.a();
                            return;
                        } else {
                            mznVar.onError(thB);
                            return;
                        }
                    }
                    return;
                }
                if (length != 0) {
                    long j = this.m;
                    int i2 = this.n;
                    if (length <= i2 || yhnVarArr[i2].b != j) {
                        if (length <= i2) {
                            i2 = 0;
                        }
                        for (int i3 = 0; i3 < length && yhnVarArr[i2].b != j; i3++) {
                            i2++;
                            if (i2 == length) {
                                i2 = 0;
                            }
                        }
                        this.n = i2;
                        this.m = yhnVarArr[i2].b;
                    }
                    for (int i4 = 0; i4 < length; i4++) {
                        if (b()) {
                            return;
                        }
                        yhn yhnVar = yhnVarArr[i2];
                        rcw rcwVar = yhnVar.e;
                        if (rcwVar != null) {
                            do {
                                try {
                                    Object objPoll2 = rcwVar.poll();
                                    if (objPoll2 == null) {
                                        z = yhnVar.d;
                                        rcw rcwVar2 = yhnVar.e;
                                        if (z && (rcwVar2 == null || rcwVar2.isEmpty())) {
                                            h(yhnVar);
                                            if (b()) {
                                                return;
                                            } else {
                                                i++;
                                            }
                                        }
                                        i2++;
                                        if (i2 == length) {
                                            i2 = 0;
                                        }
                                    } else {
                                        mznVar.g(objPoll2);
                                    }
                                } catch (Throwable th) {
                                    hvo.K(th);
                                    jj9.dispose(yhnVar);
                                    jza.a(this.h, th);
                                    if (b()) {
                                        return;
                                    }
                                    h(yhnVar);
                                    i++;
                                    i2++;
                                    if (i2 == length) {
                                    }
                                }
                            } while (!b());
                            return;
                        }
                        z = yhnVar.d;
                        rcw rcwVar3 = yhnVar.e;
                        if (z) {
                            h(yhnVar);
                            if (b()) {
                                return;
                            } else {
                                i++;
                            }
                        }
                        i2++;
                        if (i2 == length) {
                            i2 = 0;
                        }
                    }
                    this.n = i2;
                    this.m = yhnVarArr[i2].b;
                }
                if (i == 0) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (this.d != Integer.MAX_VALUE) {
                    j(i);
                }
            } else if (this.d != Integer.MAX_VALUE) {
                j(i);
            }
        }
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        if (this.g) {
            return;
        }
        try {
            Object objApply = this.c.apply(obj);
            cn1.d0(objApply, "The mapper returned a null ObservableSource");
            njn njnVar = (njn) objApply;
            if (this.d != Integer.MAX_VALUE) {
                synchronized (this) {
                    try {
                        int i = this.p;
                        if (i == this.d) {
                            this.o.offer(njnVar);
                            return;
                        }
                        this.p = i + 1;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            i(njnVar);
        } catch (Throwable th2) {
            hvo.K(th2);
            this.k.dispose();
            onError(th2);
        }
    }

    public final void h(yhn yhnVar) {
        AtomicReference atomicReference;
        yhn[] yhnVarArr;
        yhn[] yhnVarArr2;
        do {
            atomicReference = this.j;
            yhnVarArr = (yhn[]) atomicReference.get();
            int length = yhnVarArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (yhnVarArr[i] == yhnVar) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                yhnVarArr2 = q;
            } else {
                yhn[] yhnVarArr3 = new yhn[length - 1];
                System.arraycopy(yhnVarArr, 0, yhnVarArr3, 0, i);
                System.arraycopy(yhnVarArr, i + 1, yhnVarArr3, i, (length - i) - 1);
                yhnVarArr2 = yhnVarArr3;
            }
        } while (!phd.q(atomicReference, yhnVarArr, yhnVarArr2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i(njn njnVar) {
        boolean z;
        do {
            z = false;
            if (njnVar instanceof Callable) {
                try {
                    Object objCall = ((Callable) njnVar).call();
                    if (objCall != null) {
                        if (get() == 0 && compareAndSet(0, 1)) {
                            this.b.g(objCall);
                            if (decrementAndGet() != 0) {
                                f();
                            }
                        } else {
                            ocw tzwVar = this.f;
                            if (tzwVar == null) {
                                tzwVar = this.d == Integer.MAX_VALUE ? new tzw(this.e) : new szw(this.d);
                                this.f = tzwVar;
                            }
                            if (tzwVar.offer(objCall)) {
                                if (getAndIncrement() != 0) {
                                    return;
                                }
                                f();
                            } else {
                                onError(new IllegalStateException("Scalar queue full?!"));
                            }
                        }
                    }
                } catch (Throwable th) {
                    hvo.K(th);
                    jza.a(this.h, th);
                    e();
                }
                if (this.d == Integer.MAX_VALUE) {
                    return;
                }
                synchronized (this) {
                    try {
                        njnVar = (njn) this.o.poll();
                        if (njnVar == null) {
                            this.p--;
                            z = true;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } else {
                long j = this.l;
                this.l = 1 + j;
                yhn yhnVar = new yhn(this, j);
                AtomicReference atomicReference = this.j;
                while (true) {
                    yhn[] yhnVarArr = (yhn[]) atomicReference.get();
                    if (yhnVarArr == r) {
                        jj9.dispose(yhnVar);
                        return;
                    }
                    int length = yhnVarArr.length;
                    yhn[] yhnVarArr2 = new yhn[length + 1];
                    System.arraycopy(yhnVarArr, 0, yhnVarArr2, 0, length);
                    yhnVarArr2[length] = yhnVar;
                    do {
                        if (atomicReference.compareAndSet(yhnVarArr, yhnVarArr2)) {
                            njnVar.b(yhnVar);
                            return;
                        }
                    } while (atomicReference.get() == yhnVarArr);
                }
            }
        } while (!z);
        e();
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.i;
    }

    public final void j(int i) {
        while (true) {
            int i2 = i - 1;
            if (i == 0) {
                return;
            }
            synchronized (this) {
                try {
                    njn njnVar = (njn) this.o.poll();
                    if (njnVar == null) {
                        this.p--;
                    } else {
                        i(njnVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i = i2;
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        if (this.g) {
            eo1.E(th);
        } else if (!jza.a(this.h, th)) {
            eo1.E(th);
        } else {
            this.g = true;
            e();
        }
    }
}
