package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class dix extends AtomicInteger implements bix {
    public bix b;
    public long c;
    public final AtomicReference d = new AtomicReference();
    public final AtomicLong e = new AtomicLong();
    public final AtomicLong f = new AtomicLong();
    public final boolean g;
    public volatile boolean h;
    public boolean i;

    public dix(boolean z) {
        this.g = z;
    }

    public final void b() {
        if (getAndIncrement() != 0) {
            return;
        }
        c();
    }

    public final void c() {
        int iAddAndGet = 1;
        long jP = 0;
        bix bixVar = null;
        do {
            bix bixVar2 = (bix) this.d.get();
            if (bixVar2 != null) {
                bixVar2 = (bix) this.d.getAndSet(null);
            }
            long andSet = this.e.get();
            if (andSet != 0) {
                andSet = this.e.getAndSet(0L);
            }
            long andSet2 = this.f.get();
            if (andSet2 != 0) {
                andSet2 = this.f.getAndSet(0L);
            }
            bix bixVar3 = this.b;
            if (this.h) {
                if (bixVar3 != null) {
                    bixVar3.cancel();
                    this.b = null;
                }
                if (bixVar2 != null) {
                    bixVar2.cancel();
                }
            } else {
                long jP2 = this.c;
                if (jP2 != Long.MAX_VALUE) {
                    jP2 = isg.p(jP2, andSet);
                    if (jP2 != Long.MAX_VALUE) {
                        jP2 -= andSet2;
                        if (jP2 < 0) {
                            zjx.reportMoreProduced(jP2);
                            jP2 = 0;
                        }
                    }
                    this.c = jP2;
                }
                if (bixVar2 != null) {
                    if (bixVar3 != null && this.g) {
                        bixVar3.cancel();
                    }
                    this.b = bixVar2;
                    if (jP2 != 0) {
                        jP = isg.p(jP, jP2);
                        bixVar = bixVar2;
                    }
                } else if (bixVar3 != null && andSet != 0) {
                    jP = isg.p(jP, andSet);
                    bixVar = bixVar3;
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
        if (jP != 0) {
            bixVar.request(jP);
        }
    }

    @Override // defpackage.bix
    public void cancel() {
        if (this.h) {
            return;
        }
        this.h = true;
        b();
    }

    public final void d(long j) {
        if (this.i) {
            return;
        }
        if (get() != 0 || !compareAndSet(0, 1)) {
            isg.o(this.f, j);
            b();
            return;
        }
        long j2 = this.c;
        if (j2 != Long.MAX_VALUE) {
            long j3 = j2 - j;
            if (j3 < 0) {
                zjx.reportMoreProduced(j3);
                j3 = 0;
            }
            this.c = j3;
        }
        if (decrementAndGet() == 0) {
            return;
        }
        c();
    }

    public void e(bix bixVar) {
        f(bixVar);
    }

    public final void f(bix bixVar) {
        if (this.h) {
            bixVar.cancel();
            return;
        }
        cn1.d0(bixVar, "s is null");
        if (get() != 0 || !compareAndSet(0, 1)) {
            bix bixVar2 = (bix) this.d.getAndSet(bixVar);
            if (bixVar2 != null && this.g) {
                bixVar2.cancel();
            }
            b();
            return;
        }
        bix bixVar3 = this.b;
        if (bixVar3 != null && this.g) {
            bixVar3.cancel();
        }
        this.b = bixVar;
        long j = this.c;
        if (decrementAndGet() != 0) {
            c();
        }
        if (j != 0) {
            bixVar.request(j);
        }
    }

    @Override // defpackage.bix
    public final void request(long j) {
        if (!zjx.validate(j) || this.i) {
            return;
        }
        if (get() != 0 || !compareAndSet(0, 1)) {
            isg.o(this.e, j);
            b();
            return;
        }
        long j2 = this.c;
        if (j2 != Long.MAX_VALUE) {
            long jP = isg.p(j2, j);
            this.c = jP;
            if (jP == Long.MAX_VALUE) {
                this.i = true;
            }
        }
        bix bixVar = this.b;
        if (decrementAndGet() != 0) {
            c();
        }
        if (bixVar != null) {
            bixVar.request(j);
        }
    }
}
