package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class rgd extends pgd {
    public final xhx n;
    public final AtomicInteger o;

    public rgd(xhx xhxVar, x3e x3eVar) {
        super(x3eVar);
        this.n = xhxVar;
        this.o = new AtomicInteger();
    }

    @Override // defpackage.pgd
    public final void b() {
        if (this.o.getAndIncrement() == 0) {
            while (!this.j) {
                if (!this.l) {
                    boolean z = this.i;
                    try {
                        Object objPoll = this.h.poll();
                        boolean z2 = objPoll == null;
                        if (z && z2) {
                            this.n.a();
                            return;
                        }
                        if (!z2) {
                            try {
                                Object objApply = this.c.apply(objPoll);
                                cn1.d0(objApply, "The mapper returned a null Publisher");
                                ipr iprVar = (ipr) objApply;
                                if (this.m != 1) {
                                    int i = this.g + 1;
                                    if (i == this.e) {
                                        this.g = 0;
                                        this.f.request(i);
                                    } else {
                                        this.g = i;
                                    }
                                }
                                if (iprVar instanceof Callable) {
                                    try {
                                        Object objCall = ((Callable) iprVar).call();
                                        if (objCall == null) {
                                            continue;
                                        } else if (!this.b.i) {
                                            this.l = true;
                                            this.b.f(new tgd(objCall, this.b));
                                        } else if (get() == 0 && compareAndSet(0, 1)) {
                                            this.n.g(objCall);
                                            if (!compareAndSet(1, 0)) {
                                                xhx xhxVar = this.n;
                                                c92 c92Var = this.k;
                                                c92Var.getClass();
                                                xhxVar.onError(jza.b(c92Var));
                                                return;
                                            }
                                        }
                                    } catch (Throwable th) {
                                        hvo.K(th);
                                        this.f.cancel();
                                        c92 c92Var2 = this.k;
                                        c92Var2.getClass();
                                        jza.a(c92Var2, th);
                                        xhx xhxVar2 = this.n;
                                        c92 c92Var3 = this.k;
                                        c92Var3.getClass();
                                        xhxVar2.onError(jza.b(c92Var3));
                                        return;
                                    }
                                } else {
                                    this.l = true;
                                    iprVar.b(this.b);
                                }
                            } catch (Throwable th2) {
                                hvo.K(th2);
                                this.f.cancel();
                                c92 c92Var4 = this.k;
                                c92Var4.getClass();
                                jza.a(c92Var4, th2);
                                xhx xhxVar3 = this.n;
                                c92 c92Var5 = this.k;
                                c92Var5.getClass();
                                xhxVar3.onError(jza.b(c92Var5));
                                return;
                            }
                        }
                    } catch (Throwable th3) {
                        hvo.K(th3);
                        this.f.cancel();
                        c92 c92Var6 = this.k;
                        c92Var6.getClass();
                        jza.a(c92Var6, th3);
                        xhx xhxVar4 = this.n;
                        c92 c92Var7 = this.k;
                        c92Var7.getClass();
                        xhxVar4.onError(jza.b(c92Var7));
                        return;
                    }
                }
                if (this.o.decrementAndGet() == 0) {
                    return;
                }
            }
        }
    }

    @Override // defpackage.pgd
    public final void c(Throwable th) {
        c92 c92Var = this.k;
        c92Var.getClass();
        if (!jza.a(c92Var, th)) {
            eo1.E(th);
            return;
        }
        this.f.cancel();
        if (getAndIncrement() == 0) {
            this.n.onError(jza.b(c92Var));
        }
    }

    @Override // defpackage.bix
    public final void cancel() {
        if (this.j) {
            return;
        }
        this.j = true;
        this.b.cancel();
        this.f.cancel();
    }

    @Override // defpackage.pgd
    public final void d(Object obj) {
        if (get() == 0 && compareAndSet(0, 1)) {
            xhx xhxVar = this.n;
            xhxVar.g(obj);
            if (compareAndSet(1, 0)) {
                return;
            }
            c92 c92Var = this.k;
            c92Var.getClass();
            xhxVar.onError(jza.b(c92Var));
        }
    }

    @Override // defpackage.pgd
    public final void f() {
        this.n.e(this);
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        c92 c92Var = this.k;
        c92Var.getClass();
        if (!jza.a(c92Var, th)) {
            eo1.E(th);
            return;
        }
        this.b.cancel();
        if (getAndIncrement() == 0) {
            this.n.onError(jza.b(c92Var));
        }
    }

    @Override // defpackage.bix
    public final void request(long j) {
        this.b.request(j);
    }
}
