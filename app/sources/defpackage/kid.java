package defpackage;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class kid extends AtomicInteger implements vid, bix {
    public final xhx b;
    public final wb c;
    public final ez2 d;
    public final AtomicLong e = new AtomicLong();
    public final ArrayDeque f = new ArrayDeque();
    public bix g;
    public volatile boolean h;
    public volatile boolean i;
    public Throwable j;

    public kid(xhx xhxVar, wb wbVar, ez2 ez2Var) {
        this.b = xhxVar;
        this.c = wbVar;
        this.d = ez2Var;
    }

    public static void b(ArrayDeque arrayDeque) {
        synchronized (arrayDeque) {
            arrayDeque.clear();
        }
    }

    @Override // defpackage.xhx
    public final void a() {
        this.i = true;
        c();
    }

    public final void c() {
        boolean zIsEmpty;
        Object objPoll;
        if (getAndIncrement() != 0) {
            return;
        }
        ArrayDeque arrayDeque = this.f;
        xhx xhxVar = this.b;
        int iAddAndGet = 1;
        do {
            long j = this.e.get();
            long j2 = 0;
            while (j2 != j) {
                if (this.h) {
                    b(arrayDeque);
                    return;
                }
                boolean z = this.i;
                synchronized (arrayDeque) {
                    objPoll = arrayDeque.poll();
                }
                boolean z2 = objPoll == null;
                if (z) {
                    Throwable th = this.j;
                    if (th != null) {
                        b(arrayDeque);
                        xhxVar.onError(th);
                        return;
                    } else if (z2) {
                        xhxVar.a();
                        return;
                    }
                }
                if (z2) {
                    break;
                }
                xhxVar.g(objPoll);
                j2++;
            }
            if (j2 == j) {
                if (this.h) {
                    b(arrayDeque);
                    return;
                }
                boolean z3 = this.i;
                synchronized (arrayDeque) {
                    zIsEmpty = arrayDeque.isEmpty();
                }
                if (z3) {
                    Throwable th2 = this.j;
                    if (th2 != null) {
                        b(arrayDeque);
                        xhxVar.onError(th2);
                        return;
                    } else if (zIsEmpty) {
                        xhxVar.a();
                        return;
                    }
                }
            }
            if (j2 != 0) {
                isg.T(this.e, j2);
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // defpackage.bix
    public final void cancel() {
        this.h = true;
        this.g.cancel();
        if (getAndIncrement() == 0) {
            b(this.f);
        }
    }

    @Override // defpackage.xhx
    public final void e(bix bixVar) {
        if (zjx.validate(this.g, bixVar)) {
            this.g = bixVar;
            this.b.e(this);
            bixVar.request(Long.MAX_VALUE);
        }
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        boolean z;
        boolean z2;
        if (this.i) {
            return;
        }
        ArrayDeque arrayDeque = this.f;
        synchronized (arrayDeque) {
            try {
                z = false;
                if (arrayDeque.size() == 1200) {
                    int i = jid.a[this.d.ordinal()];
                    z2 = true;
                    if (i == 1) {
                        arrayDeque.pollLast();
                        arrayDeque.offer(obj);
                    } else if (i == 2) {
                        arrayDeque.poll();
                        arrayDeque.offer(obj);
                    }
                    z2 = false;
                    z = true;
                } else {
                    arrayDeque.offer(obj);
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z) {
            if (!z2) {
                c();
                return;
            } else {
                this.g.cancel();
                onError(new MissingBackpressureException());
                return;
            }
        }
        try {
            this.c.run();
        } catch (Throwable th2) {
            hvo.K(th2);
            this.g.cancel();
            onError(th2);
        }
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        if (this.i) {
            eo1.E(th);
            return;
        }
        this.j = th;
        this.i = true;
        c();
    }

    @Override // defpackage.bix
    public final void request(long j) {
        if (zjx.validate(j)) {
            isg.o(this.e, j);
            c();
        }
    }
}
