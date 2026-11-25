package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class x93 extends lhx {
    public static final Object[] h = new Object[0];
    public static final w93[] i = new w93[0];
    public static final w93[] j = new w93[0];
    public final AtomicReference b;
    public final AtomicReference c;
    public final Lock d;
    public final Lock e;
    public final AtomicReference f;
    public long g;

    public x93() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.d = reentrantReadWriteLock.readLock();
        this.e = reentrantReadWriteLock.writeLock();
        this.c = new AtomicReference(i);
        this.b = new AtomicReference();
        this.f = new AtomicReference();
    }

    public static x93 J(Object obj) {
        x93 x93Var = new x93();
        cn1.d0(obj, "defaultValue is null");
        x93Var.b.lazySet(obj);
        return x93Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.qgn
    public final void D(mzn mznVar) {
        t040 t040Var;
        w93 w93Var = new w93(mznVar, this);
        mznVar.c(w93Var);
        AtomicReference atomicReference = this.c;
        while (true) {
            w93[] w93VarArr = (w93[]) atomicReference.get();
            if (w93VarArr == j) {
                Throwable th = (Throwable) this.f.get();
                if (th == jza.a) {
                    mznVar.a();
                    return;
                } else {
                    mznVar.onError(th);
                    return;
                }
            }
            int length = w93VarArr.length;
            w93[] w93VarArr2 = new w93[length + 1];
            System.arraycopy(w93VarArr, 0, w93VarArr2, 0, length);
            w93VarArr2[length] = w93Var;
            do {
                if (atomicReference.compareAndSet(w93VarArr, w93VarArr2)) {
                    if (w93Var.h) {
                        L(w93Var);
                        return;
                    }
                    if (w93Var.h) {
                        return;
                    }
                    synchronized (w93Var) {
                        try {
                            if (w93Var.h) {
                                return;
                            }
                            if (w93Var.d) {
                                return;
                            }
                            x93 x93Var = w93Var.c;
                            Lock lock = x93Var.d;
                            lock.lock();
                            w93Var.i = x93Var.g;
                            Object obj = x93Var.b.get();
                            lock.unlock();
                            w93Var.e = obj != null;
                            w93Var.d = true;
                            if (obj == null || w93Var.test(obj)) {
                                return;
                            }
                            while (!w93Var.h) {
                                synchronized (w93Var) {
                                    try {
                                        t040Var = w93Var.f;
                                        if (t040Var == null) {
                                            w93Var.e = false;
                                            return;
                                        }
                                        w93Var.f = null;
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                t040Var.k(w93Var);
                            }
                            return;
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            } while (atomicReference.get() == w93VarArr);
        }
    }

    public final Object K() {
        Object obj = this.b.get();
        if (o9n.isComplete(obj) || o9n.isError(obj)) {
            return null;
        }
        return o9n.getValue(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L(w93 w93Var) {
        w93[] w93VarArr;
        while (true) {
            AtomicReference atomicReference = this.c;
            w93[] w93VarArr2 = (w93[]) atomicReference.get();
            int length = w93VarArr2.length;
            if (length == 0) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                } else if (w93VarArr2[i2] == w93Var) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 < 0) {
                return;
            }
            if (length == 1) {
                w93VarArr = i;
            } else {
                w93[] w93VarArr3 = new w93[length - 1];
                System.arraycopy(w93VarArr2, 0, w93VarArr3, 0, i2);
                System.arraycopy(w93VarArr2, i2 + 1, w93VarArr3, i2, (length - i2) - 1);
                w93VarArr = w93VarArr3;
            }
            while (!atomicReference.compareAndSet(w93VarArr2, w93VarArr)) {
                if (atomicReference.get() != w93VarArr2) {
                }
            }
            return;
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        if (cy3.t(this.f, jza.a)) {
            Object objComplete = o9n.complete();
            AtomicReference atomicReference = this.c;
            w93[] w93VarArr = j;
            w93[] w93VarArr2 = (w93[]) atomicReference.getAndSet(w93VarArr);
            if (w93VarArr2 != w93VarArr) {
                Lock lock = this.e;
                lock.lock();
                this.g++;
                this.b.lazySet(objComplete);
                lock.unlock();
            }
            for (w93 w93Var : w93VarArr2) {
                w93Var.a(this.g, objComplete);
            }
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        if (this.f.get() != null) {
            cj9Var.dispose();
        }
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        cn1.d0(obj, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f.get() != null) {
            return;
        }
        Object next = o9n.next(obj);
        Lock lock = this.e;
        lock.lock();
        this.g++;
        this.b.lazySet(next);
        lock.unlock();
        for (w93 w93Var : (w93[]) this.c.get()) {
            w93Var.a(this.g, next);
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        cn1.d0(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!cy3.v(this.f, th)) {
            eo1.E(th);
            return;
        }
        Object objError = o9n.error(th);
        AtomicReference atomicReference = this.c;
        w93[] w93VarArr = j;
        w93[] w93VarArr2 = (w93[]) atomicReference.getAndSet(w93VarArr);
        if (w93VarArr2 != w93VarArr) {
            Lock lock = this.e;
            lock.lock();
            this.g++;
            this.b.lazySet(objError);
            lock.unlock();
        }
        for (w93 w93Var : w93VarArr2) {
            w93Var.a(this.g, objError);
        }
    }
}
