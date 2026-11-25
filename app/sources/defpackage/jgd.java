package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class jgd extends c83 {
    public final xhx b;
    public final un8 c;
    public final kgd[] d;
    public final tzw e;
    public final Object[] f;
    public boolean g;
    public int h;
    public int i;
    public volatile boolean j;
    public final AtomicLong k;
    public volatile boolean l;
    public final AtomicReference m;

    public jgd(xhx xhxVar, un8 un8Var, int i, int i2) {
        this.b = xhxVar;
        this.c = un8Var;
        kgd[] kgdVarArr = new kgd[i];
        for (int i3 = 0; i3 < i; i3++) {
            kgdVarArr[i3] = new kgd(this, i3, i2);
        }
        this.d = kgdVarArr;
        this.f = new Object[i];
        this.e = new tzw(i2);
        this.k = new AtomicLong();
        this.m = new AtomicReference();
    }

    public final void b() {
        for (kgd kgdVar : this.d) {
            kgdVar.getClass();
            zjx.cancel(kgdVar);
        }
    }

    @Override // defpackage.bix
    public final void cancel() {
        this.j = true;
        b();
    }

    @Override // defpackage.rcw
    public final void clear() {
        this.e.clear();
    }

    public final boolean d(boolean z, boolean z2, xhx xhxVar, tzw tzwVar) {
        if (this.j) {
            b();
            tzwVar.clear();
            return true;
        }
        if (!z) {
            return false;
        }
        Throwable thB = jza.b(this.m);
        if (thB != null && thB != jza.a) {
            b();
            tzwVar.clear();
            xhxVar.onError(thB);
            return true;
        }
        if (!z2) {
            return false;
        }
        b();
        xhxVar.a();
        return true;
    }

    public final void f() {
        if (getAndIncrement() != 0) {
            return;
        }
        boolean z = this.g;
        xhx xhxVar = this.b;
        tzw tzwVar = this.e;
        int iAddAndGet = 1;
        if (z) {
            while (!this.j) {
                Throwable th = (Throwable) this.m.get();
                if (th != null) {
                    tzwVar.clear();
                    xhxVar.onError(th);
                    return;
                }
                boolean z2 = this.l;
                boolean zIsEmpty = tzwVar.isEmpty();
                if (!zIsEmpty) {
                    xhxVar.g(null);
                }
                if (z2 && zIsEmpty) {
                    xhxVar.a();
                    return;
                } else {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            tzwVar.clear();
            return;
        }
        int iAddAndGet2 = 1;
        do {
            long j = this.k.get();
            long j2 = 0;
            while (j2 != j) {
                boolean z3 = this.l;
                Object objPoll = tzwVar.poll();
                boolean z4 = objPoll == null;
                if (d(z3, z4, xhxVar, tzwVar)) {
                    return;
                }
                if (z4) {
                    break;
                }
                try {
                    Object objApply = this.c.apply((Object[]) tzwVar.poll());
                    cn1.d0(objApply, "The combiner returned a null value");
                    xhxVar.g(objApply);
                    ((kgd) objPoll).b();
                    j2++;
                } catch (Throwable th2) {
                    hvo.K(th2);
                    b();
                    jza.a(this.m, th2);
                    xhxVar.onError(jza.b(this.m));
                    return;
                }
            }
            if (j2 == j && d(this.l, tzwVar.isEmpty(), xhxVar, tzwVar)) {
                return;
            }
            if (j2 != 0 && j != Long.MAX_VALUE) {
                this.k.addAndGet(-j2);
            }
            iAddAndGet2 = addAndGet(-iAddAndGet2);
        } while (iAddAndGet2 != 0);
    }

    @Override // defpackage.rcw
    public final boolean isEmpty() {
        return this.e.isEmpty();
    }

    @Override // defpackage.rcw
    public final Object poll() {
        tzw tzwVar = this.e;
        Object objPoll = tzwVar.poll();
        if (objPoll == null) {
            return null;
        }
        Object objApply = this.c.apply((Object[]) tzwVar.poll());
        cn1.d0(objApply, "The combiner returned a null value");
        ((kgd) objPoll).b();
        return objApply;
    }

    @Override // defpackage.bix
    public final void request(long j) {
        if (zjx.validate(j)) {
            isg.o(this.k, j);
            f();
        }
    }

    @Override // defpackage.hur
    public final int requestFusion(int i) {
        if ((i & 4) != 0) {
            return 0;
        }
        this.g = true;
        return 2;
    }
}
