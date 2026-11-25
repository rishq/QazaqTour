package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sin extends b83 implements mzn, Runnable {
    public final mzn b;
    public final pvu c;
    public final int d;
    public rcw e;
    public cj9 f;
    public Throwable g;
    public volatile boolean h;
    public volatile boolean i;
    public int j;
    public boolean k;

    public sin(mzn mznVar, pvu pvuVar, int i) {
        this.b = mznVar;
        this.c = pvuVar;
        this.d = i;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        if (this.h) {
            return;
        }
        this.h = true;
        d();
    }

    public final boolean b(boolean z, boolean z2, mzn mznVar) {
        if (this.i) {
            this.e.clear();
            return true;
        }
        if (!z) {
            return false;
        }
        Throwable th = this.g;
        if (th != null) {
            this.i = true;
            this.e.clear();
            mznVar.onError(th);
            this.c.dispose();
            return true;
        }
        if (!z2) {
            return false;
        }
        this.i = true;
        mznVar.a();
        this.c.dispose();
        return true;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        if (jj9.validate(this.f, cj9Var)) {
            this.f = cj9Var;
            if (cj9Var instanceof ztr) {
                ztr ztrVar = (ztr) cj9Var;
                int iRequestFusion = ztrVar.requestFusion(7);
                if (iRequestFusion == 1) {
                    this.j = iRequestFusion;
                    this.e = ztrVar;
                    this.h = true;
                    this.b.c(this);
                    d();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.j = iRequestFusion;
                    this.e = ztrVar;
                    this.b.c(this);
                    return;
                }
            }
            this.e = new tzw(this.d);
            this.b.c(this);
        }
    }

    @Override // defpackage.rcw
    public final void clear() {
        this.e.clear();
    }

    public final void d() {
        if (getAndIncrement() == 0) {
            this.c.a(this);
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        if (this.i) {
            return;
        }
        this.i = true;
        this.f.dispose();
        this.c.dispose();
        if (this.k || getAndIncrement() != 0) {
            return;
        }
        this.e.clear();
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        if (this.h) {
            return;
        }
        if (this.j != 2) {
            this.e.offer(obj);
        }
        d();
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.i;
    }

    @Override // defpackage.rcw
    public final boolean isEmpty() {
        return this.e.isEmpty();
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        if (this.h) {
            eo1.E(th);
            return;
        }
        this.g = th;
        this.h = true;
        d();
    }

    @Override // defpackage.rcw
    public final Object poll() {
        return this.e.poll();
    }

    @Override // defpackage.hur
    public final int requestFusion(int i) {
        this.k = true;
        return 2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.k) {
            int iAddAndGet = 1;
            while (!this.i) {
                boolean z = this.h;
                Throwable th = this.g;
                if (z && th != null) {
                    this.i = true;
                    this.b.onError(this.g);
                    this.c.dispose();
                    return;
                }
                this.b.g(null);
                if (z) {
                    this.i = true;
                    Throwable th2 = this.g;
                    mzn mznVar = this.b;
                    if (th2 != null) {
                        mznVar.onError(th2);
                    } else {
                        mznVar.a();
                    }
                    this.c.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            return;
        }
        rcw rcwVar = this.e;
        mzn mznVar2 = this.b;
        int iAddAndGet2 = 1;
        while (!b(this.h, rcwVar.isEmpty(), mznVar2)) {
            while (true) {
                boolean z2 = this.h;
                try {
                    Object objPoll = rcwVar.poll();
                    boolean z3 = objPoll == null;
                    if (b(z2, z3, mznVar2)) {
                        return;
                    }
                    if (z3) {
                        break;
                    } else {
                        mznVar2.g(objPoll);
                    }
                } catch (Throwable th3) {
                    hvo.K(th3);
                    this.i = true;
                    this.f.dispose();
                    rcwVar.clear();
                    mznVar2.onError(th3);
                    this.c.dispose();
                    return;
                }
            }
            iAddAndGet2 = addAndGet(-iAddAndGet2);
            if (iAddAndGet2 == 0) {
                return;
            }
        }
    }
}
