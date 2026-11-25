package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bhn extends AtomicInteger implements mzn, cj9 {
    public final mzn b;
    public final c66 c;
    public final int d;
    public final c92 e;
    public final ahn f;
    public final boolean g;
    public rcw h;
    public cj9 i;
    public volatile boolean j;
    public volatile boolean k;
    public volatile boolean l;
    public int m;

    public bhn(mzn mznVar, int i, boolean z) {
        c66 c66Var = cn1.c;
        this.b = mznVar;
        this.c = c66Var;
        this.d = i;
        this.g = z;
        this.e = new c92();
        this.f = new ahn(mznVar, this);
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        this.k = true;
        b();
    }

    public final void b() {
        if (getAndIncrement() != 0) {
            return;
        }
        mzn mznVar = this.b;
        rcw rcwVar = this.h;
        c92 c92Var = this.e;
        while (true) {
            if (!this.j) {
                if (this.l) {
                    rcwVar.clear();
                    return;
                }
                if (!this.g && ((Throwable) c92Var.get()) != null) {
                    rcwVar.clear();
                    this.l = true;
                    mznVar.onError(jza.b(c92Var));
                    return;
                }
                boolean z = this.k;
                try {
                    Object objPoll = rcwVar.poll();
                    boolean z2 = objPoll == null;
                    if (z && z2) {
                        this.l = true;
                        c92Var.getClass();
                        Throwable thB = jza.b(c92Var);
                        if (thB != null) {
                            mznVar.onError(thB);
                            return;
                        } else {
                            mznVar.a();
                            return;
                        }
                    }
                    if (!z2) {
                        try {
                            this.c.getClass();
                            cn1.d0(objPoll, "The mapper returned a null ObservableSource");
                            njn njnVar = (njn) objPoll;
                            if (njnVar instanceof Callable) {
                                try {
                                    Object objCall = ((Callable) njnVar).call();
                                    if (objCall != null && !this.l) {
                                        mznVar.g(objCall);
                                    }
                                } catch (Throwable th) {
                                    hvo.K(th);
                                    c92Var.getClass();
                                    jza.a(c92Var, th);
                                }
                            } else {
                                this.j = true;
                                njnVar.b(this.f);
                            }
                        } catch (Throwable th2) {
                            hvo.K(th2);
                            this.l = true;
                            this.i.dispose();
                            rcwVar.clear();
                            c92Var.getClass();
                            jza.a(c92Var, th2);
                            mznVar.onError(jza.b(c92Var));
                            return;
                        }
                    }
                } catch (Throwable th3) {
                    hvo.K(th3);
                    this.l = true;
                    this.i.dispose();
                    c92Var.getClass();
                    jza.a(c92Var, th3);
                    mznVar.onError(jza.b(c92Var));
                    return;
                }
            }
            if (decrementAndGet() == 0) {
                return;
            }
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        if (jj9.validate(this.i, cj9Var)) {
            this.i = cj9Var;
            if (cj9Var instanceof ztr) {
                ztr ztrVar = (ztr) cj9Var;
                int iRequestFusion = ztrVar.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.m = iRequestFusion;
                    this.h = ztrVar;
                    this.k = true;
                    this.b.c(this);
                    b();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.m = iRequestFusion;
                    this.h = ztrVar;
                    this.b.c(this);
                    return;
                }
            }
            this.h = new tzw(this.d);
            this.b.c(this);
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        this.l = true;
        this.i.dispose();
        ahn ahnVar = this.f;
        ahnVar.getClass();
        jj9.dispose(ahnVar);
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        if (this.m == 0) {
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
        } else {
            this.k = true;
            b();
        }
    }
}
