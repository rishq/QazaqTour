package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class v93 extends rid {
    public static final Object[] i = new Object[0];
    public static final u93[] j = new u93[0];
    public static final u93[] k = new u93[0];
    public final AtomicReference c;
    public final Lock d;
    public final Lock e;
    public final AtomicReference f = new AtomicReference();
    public final AtomicReference g;
    public long h;

    public v93() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.d = reentrantReadWriteLock.readLock();
        this.e = reentrantReadWriteLock.writeLock();
        this.c = new AtomicReference(j);
        this.g = new AtomicReference();
    }

    public static v93 r(Object obj) {
        cn1.d0(obj, "defaultValue is null");
        v93 v93Var = new v93();
        v93Var.f.lazySet(obj);
        return v93Var;
    }

    @Override // defpackage.xhx
    public final void a() {
        if (cy3.t(this.g, jza.a)) {
            Object objComplete = o9n.complete();
            AtomicReference atomicReference = this.c;
            u93[] u93VarArr = (u93[]) atomicReference.get();
            u93[] u93VarArr2 = k;
            if (u93VarArr != u93VarArr2 && (u93VarArr = (u93[]) atomicReference.getAndSet(u93VarArr2)) != u93VarArr2) {
                Lock lock = this.e;
                lock.lock();
                this.h++;
                this.f.lazySet(objComplete);
                lock.unlock();
            }
            for (u93 u93Var : u93VarArr) {
                u93Var.a(this.h, objComplete);
            }
        }
    }

    @Override // defpackage.xhx
    public final void e(bix bixVar) {
        if (this.g.get() != null) {
            bixVar.cancel();
        } else {
            bixVar.request(Long.MAX_VALUE);
        }
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        cn1.d0(obj, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.g.get() != null) {
            return;
        }
        Object next = o9n.next(obj);
        Lock lock = this.e;
        lock.lock();
        this.h++;
        this.f.lazySet(next);
        lock.unlock();
        for (u93 u93Var : (u93[]) this.c.get()) {
            u93Var.a(this.h, next);
        }
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        cn1.d0(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!cy3.v(this.g, th)) {
            eo1.E(th);
            return;
        }
        Object objError = o9n.error(th);
        AtomicReference atomicReference = this.c;
        u93[] u93VarArr = (u93[]) atomicReference.get();
        u93[] u93VarArr2 = k;
        if (u93VarArr != u93VarArr2 && (u93VarArr = (u93[]) atomicReference.getAndSet(u93VarArr2)) != u93VarArr2) {
            Lock lock = this.e;
            lock.lock();
            this.h++;
            this.f.lazySet(objError);
            lock.unlock();
        }
        for (u93 u93Var : u93VarArr) {
            u93Var.a(this.h, objError);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.egd
    public final void p(xhx xhxVar) {
        t040 t040Var;
        u93 u93Var = new u93(xhxVar, this);
        xhxVar.e(u93Var);
        AtomicReference atomicReference = this.c;
        while (true) {
            u93[] u93VarArr = (u93[]) atomicReference.get();
            if (u93VarArr == k) {
                Throwable th = (Throwable) this.g.get();
                if (th == jza.a) {
                    xhxVar.a();
                    return;
                } else {
                    xhxVar.onError(th);
                    return;
                }
            }
            int length = u93VarArr.length;
            u93[] u93VarArr2 = new u93[length + 1];
            System.arraycopy(u93VarArr, 0, u93VarArr2, 0, length);
            u93VarArr2[length] = u93Var;
            do {
                if (atomicReference.compareAndSet(u93VarArr, u93VarArr2)) {
                    if (u93Var.h) {
                        t(u93Var);
                        return;
                    }
                    if (u93Var.h) {
                        return;
                    }
                    synchronized (u93Var) {
                        try {
                            if (u93Var.h) {
                                return;
                            }
                            if (u93Var.d) {
                                return;
                            }
                            v93 v93Var = u93Var.c;
                            Lock lock = v93Var.d;
                            lock.lock();
                            u93Var.i = v93Var.h;
                            Object obj = v93Var.f.get();
                            lock.unlock();
                            u93Var.e = obj != null;
                            u93Var.d = true;
                            if (obj == null || u93Var.test(obj)) {
                                return;
                            }
                            while (!u93Var.h) {
                                synchronized (u93Var) {
                                    try {
                                        t040Var = u93Var.f;
                                        if (t040Var == null) {
                                            u93Var.e = false;
                                            return;
                                        }
                                        u93Var.f = null;
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                t040Var.k(u93Var);
                            }
                            return;
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            } while (atomicReference.get() == u93VarArr);
        }
    }

    public final Object s() {
        Object obj = this.f.get();
        if (o9n.isComplete(obj) || o9n.isError(obj)) {
            return null;
        }
        return o9n.getValue(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t(u93 u93Var) {
        u93[] u93VarArr;
        while (true) {
            AtomicReference atomicReference = this.c;
            u93[] u93VarArr2 = (u93[]) atomicReference.get();
            int length = u93VarArr2.length;
            if (length == 0) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                } else if (u93VarArr2[i2] == u93Var) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 < 0) {
                return;
            }
            if (length == 1) {
                u93VarArr = j;
            } else {
                u93[] u93VarArr3 = new u93[length - 1];
                System.arraycopy(u93VarArr2, 0, u93VarArr3, 0, i2);
                System.arraycopy(u93VarArr2, i2 + 1, u93VarArr3, i2, (length - i2) - 1);
                u93VarArr = u93VarArr3;
            }
            while (!atomicReference.compareAndSet(u93VarArr2, u93VarArr)) {
                if (atomicReference.get() != u93VarArr2) {
                }
            }
            return;
        }
    }
}
