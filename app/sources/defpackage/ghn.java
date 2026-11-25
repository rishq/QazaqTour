package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ghn extends AtomicInteger implements mzn, cj9 {
    public final oe5 b;
    public final lgk c;
    public final tta d;
    public rcw h;
    public cj9 i;
    public volatile boolean j;
    public volatile boolean k;
    public volatile boolean l;
    public final byte g = 2;
    public final c92 e = new c92();
    public final fhn f = new fhn(this);

    public ghn(oe5 oe5Var, lgk lgkVar, tta ttaVar) {
        this.b = oe5Var;
        this.c = lgkVar;
        this.d = ttaVar;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        this.k = true;
        b();
    }

    public final void b() {
        xd5 xd5Var;
        boolean z;
        if (getAndIncrement() != 0) {
            return;
        }
        c92 c92Var = this.e;
        tta ttaVar = this.d;
        while (!this.l) {
            if (!this.j) {
                if (ttaVar == tta.BOUNDARY && c92Var.get() != null) {
                    this.l = true;
                    this.h.clear();
                    this.b.onError(jza.b(c92Var));
                    return;
                }
                boolean z2 = this.k;
                try {
                    Object objPoll = this.h.poll();
                    if (objPoll != null) {
                        xd5Var = (xd5) this.c.apply(objPoll);
                        z = false;
                    } else {
                        xd5Var = null;
                        z = true;
                    }
                    if (z2 && z) {
                        this.l = true;
                        c92Var.getClass();
                        Throwable thB = jza.b(c92Var);
                        oe5 oe5Var = this.b;
                        if (thB != null) {
                            oe5Var.onError(thB);
                            return;
                        } else {
                            oe5Var.a();
                            return;
                        }
                    }
                    if (!z) {
                        this.j = true;
                        xd5Var.i(this.f);
                    }
                } catch (Throwable th) {
                    hvo.K(th);
                    this.l = true;
                    this.h.clear();
                    this.i.dispose();
                    c92Var.getClass();
                    jza.a(c92Var, th);
                    this.b.onError(jza.b(c92Var));
                    return;
                }
            }
            if (decrementAndGet() == 0) {
                return;
            }
        }
        this.h.clear();
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        if (jj9.validate(this.i, cj9Var)) {
            this.i = cj9Var;
            if (cj9Var instanceof ztr) {
                ztr ztrVar = (ztr) cj9Var;
                int iRequestFusion = ztrVar.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.h = ztrVar;
                    this.k = true;
                    this.b.c(this);
                    b();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.h = ztrVar;
                    this.b.c(this);
                    return;
                }
            }
            this.h = new tzw(this.g);
            this.b.c(this);
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        this.l = true;
        this.i.dispose();
        fhn fhnVar = this.f;
        fhnVar.getClass();
        jj9.dispose(fhnVar);
        if (getAndIncrement() == 0) {
            this.h.clear();
        }
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        if (obj != null) {
            this.h.offer(obj);
        }
        b();
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.l;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        c92 c92Var = this.e;
        c92Var.getClass();
        if (!jza.a(c92Var, th)) {
            eo1.E(th);
            return;
        }
        if (this.d != tta.IMMEDIATE) {
            this.k = true;
            b();
            return;
        }
        this.l = true;
        fhn fhnVar = this.f;
        fhnVar.getClass();
        jj9.dispose(fhnVar);
        c92 c92Var2 = this.e;
        c92Var2.getClass();
        Throwable thB = jza.b(c92Var2);
        if (thB != jza.a) {
            this.b.onError(thB);
        }
        if (getAndIncrement() == 0) {
            this.h.clear();
        }
    }
}
