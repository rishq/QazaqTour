package defpackage;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class shd extends c83 implements vid {
    public final xhx b;
    public final int c;
    public final int d;
    public bix f;
    public rcw g;
    public volatile boolean h;
    public volatile boolean i;
    public Iterator k;
    public int l;
    public int m;
    public final AtomicReference j = new AtomicReference();
    public final AtomicLong e = new AtomicLong();

    public shd(xhx xhxVar, int i) {
        this.b = xhxVar;
        this.c = i;
        this.d = i - (i >> 2);
    }

    @Override // defpackage.xhx
    public final void a() {
        if (this.h) {
            return;
        }
        this.h = true;
        d();
    }

    public final boolean b(boolean z, boolean z2, xhx xhxVar, rcw rcwVar) {
        if (this.i) {
            this.k = null;
            rcwVar.clear();
            return true;
        }
        if (!z) {
            return false;
        }
        if (((Throwable) this.j.get()) == null) {
            if (!z2) {
                return false;
            }
            xhxVar.a();
            return true;
        }
        Throwable thB = jza.b(this.j);
        this.k = null;
        rcwVar.clear();
        xhxVar.onError(thB);
        return true;
    }

    @Override // defpackage.bix
    public final void cancel() {
        if (this.i) {
            return;
        }
        this.i = true;
        this.f.cancel();
        if (getAndIncrement() == 0) {
            this.g.clear();
        }
    }

    @Override // defpackage.rcw
    public final void clear() {
        this.k = null;
        this.g.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d() {
        int i;
        if (getAndIncrement() != 0) {
            return;
        }
        xhx xhxVar = this.b;
        rcw rcwVar = this.g;
        boolean z = false;
        int i2 = 1;
        Object[] objArr = this.m != 1;
        Iterator it = this.k;
        int iAddAndGet = 1;
        while (true) {
            if (it == null) {
                boolean z2 = this.h;
                try {
                    Object objPoll = rcwVar.poll();
                    if (b(z2, objPoll == null ? i2 : z ? 1 : 0, xhxVar, rcwVar)) {
                        return;
                    }
                    if (objPoll != null) {
                        try {
                            it = ((Iterable) objPoll).iterator();
                            if (it.hasNext()) {
                                this.k = it;
                            } else {
                                if (objArr != false) {
                                    int i3 = this.l + i2;
                                    if (i3 == this.d) {
                                        this.l = z ? 1 : 0;
                                        this.f.request(i3);
                                    } else {
                                        this.l = i3;
                                    }
                                }
                                it = null;
                            }
                        } catch (Throwable th) {
                            hvo.K(th);
                            this.f.cancel();
                            jza.a(this.j, th);
                            xhxVar.onError(jza.b(this.j));
                            return;
                        }
                    }
                } catch (Throwable th2) {
                    hvo.K(th2);
                    this.f.cancel();
                    jza.a(this.j, th2);
                    Throwable thB = jza.b(this.j);
                    this.k = null;
                    rcwVar.clear();
                    xhxVar.onError(thB);
                    return;
                }
            }
            if (it != null) {
                long j = this.e.get();
                long j2 = 0;
                while (true) {
                    if (j2 == j) {
                        i = i2;
                        break;
                    }
                    if (b(this.h, z, xhxVar, rcwVar)) {
                        return;
                    }
                    try {
                        Object next = it.next();
                        i = i2;
                        cn1.d0(next, "The iterator returned a null value");
                        xhxVar.g(next);
                        if (b(this.h, z, xhxVar, rcwVar)) {
                            return;
                        }
                        j2++;
                        try {
                            if (!it.hasNext()) {
                                if (objArr != false) {
                                    int i4 = this.l + 1;
                                    if (i4 == this.d) {
                                        this.l = z ? 1 : 0;
                                        this.f.request(i4);
                                    } else {
                                        this.l = i4;
                                    }
                                }
                                this.k = null;
                                it = null;
                                break;
                            }
                            i2 = i;
                        } catch (Throwable th3) {
                            hvo.K(th3);
                            this.k = null;
                            this.f.cancel();
                            jza.a(this.j, th3);
                            xhxVar.onError(jza.b(this.j));
                            return;
                        }
                    } catch (Throwable th4) {
                        hvo.K(th4);
                        this.k = null;
                        this.f.cancel();
                        jza.a(this.j, th4);
                        xhxVar.onError(jza.b(this.j));
                        return;
                    }
                }
                if (j2 == j) {
                    if (b(this.h, (rcwVar.isEmpty() && it == null) ? i : 0, xhxVar, rcwVar)) {
                        return;
                    }
                }
                if (j2 != 0 && j != Long.MAX_VALUE) {
                    this.e.addAndGet(-j2);
                }
                if (it != null) {
                }
                i2 = i;
                z = false;
            } else {
                i = i2;
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
            i2 = i;
            z = false;
        }
    }

    @Override // defpackage.xhx
    public final void e(bix bixVar) {
        if (zjx.validate(this.f, bixVar)) {
            this.f = bixVar;
            if (bixVar instanceof iur) {
                iur iurVar = (iur) bixVar;
                int iRequestFusion = iurVar.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.m = iRequestFusion;
                    this.g = iurVar;
                    this.h = true;
                    this.b.e(this);
                    return;
                }
                if (iRequestFusion == 2) {
                    this.m = iRequestFusion;
                    this.g = iurVar;
                    this.b.e(this);
                    bixVar.request(this.c);
                    return;
                }
            }
            this.g = new szw(this.c);
            this.b.e(this);
            bixVar.request(this.c);
        }
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        if (this.h) {
            return;
        }
        if (this.m != 0 || this.g.offer(obj)) {
            d();
        } else {
            onError(new MissingBackpressureException("Queue is full?!"));
        }
    }

    @Override // defpackage.rcw
    public final boolean isEmpty() {
        return this.k == null && this.g.isEmpty();
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        if (this.h || !jza.a(this.j, th)) {
            eo1.E(th);
        } else {
            this.h = true;
            d();
        }
    }

    @Override // defpackage.rcw
    public final Object poll() {
        Iterator it = this.k;
        while (it == null) {
            Object objPoll = this.g.poll();
            if (objPoll != null) {
                it = ((Iterable) objPoll).iterator();
                if (it.hasNext()) {
                    this.k = it;
                    break;
                }
                it = null;
            } else {
                return null;
            }
        }
        Object next = it.next();
        cn1.d0(next, "The iterator returned a null value");
        if (!it.hasNext()) {
            this.k = null;
        }
        return next;
    }

    @Override // defpackage.bix
    public final void request(long j) {
        if (zjx.validate(j)) {
            isg.o(this.e, j);
            d();
        }
    }

    @Override // defpackage.hur
    public final int requestFusion(int i) {
        return this.m == 1 ? 1 : 0;
    }
}
