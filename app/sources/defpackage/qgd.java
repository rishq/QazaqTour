package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class qgd extends pgd {
    public final xhx n;
    public final boolean o;

    public qgd(xhx xhxVar, x3e x3eVar, boolean z) {
        super(x3eVar);
        this.n = xhxVar;
        this.o = z;
    }

    @Override // defpackage.pgd
    public final void b() {
        Object objCall;
        if (getAndIncrement() == 0) {
            while (!this.j) {
                if (!this.l) {
                    boolean z = this.i;
                    if (z && !this.o && ((Throwable) this.k.get()) != null) {
                        xhx xhxVar = this.n;
                        c92 c92Var = this.k;
                        c92Var.getClass();
                        xhxVar.onError(jza.b(c92Var));
                        return;
                    }
                    try {
                        Object objPoll = this.h.poll();
                        boolean z2 = objPoll == null;
                        if (z && z2) {
                            c92 c92Var2 = this.k;
                            c92Var2.getClass();
                            Throwable thB = jza.b(c92Var2);
                            xhx xhxVar2 = this.n;
                            if (thB != null) {
                                xhxVar2.onError(thB);
                                return;
                            } else {
                                xhxVar2.a();
                                return;
                            }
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
                                        objCall = ((Callable) iprVar).call();
                                    } catch (Throwable th) {
                                        hvo.K(th);
                                        c92 c92Var3 = this.k;
                                        c92Var3.getClass();
                                        jza.a(c92Var3, th);
                                        if (!this.o) {
                                            this.f.cancel();
                                            xhx xhxVar3 = this.n;
                                            c92 c92Var4 = this.k;
                                            c92Var4.getClass();
                                            xhxVar3.onError(jza.b(c92Var4));
                                            return;
                                        }
                                        objCall = null;
                                    }
                                    if (objCall == null) {
                                        continue;
                                    } else if (this.b.i) {
                                        this.n.g(objCall);
                                    } else {
                                        this.l = true;
                                        this.b.f(new tgd(objCall, this.b));
                                    }
                                } else {
                                    this.l = true;
                                    iprVar.b(this.b);
                                }
                            } catch (Throwable th2) {
                                hvo.K(th2);
                                this.f.cancel();
                                c92 c92Var5 = this.k;
                                c92Var5.getClass();
                                jza.a(c92Var5, th2);
                                xhx xhxVar4 = this.n;
                                c92 c92Var6 = this.k;
                                c92Var6.getClass();
                                xhxVar4.onError(jza.b(c92Var6));
                                return;
                            }
                        }
                    } catch (Throwable th3) {
                        hvo.K(th3);
                        this.f.cancel();
                        c92 c92Var7 = this.k;
                        c92Var7.getClass();
                        jza.a(c92Var7, th3);
                        xhx xhxVar5 = this.n;
                        c92 c92Var8 = this.k;
                        c92Var8.getClass();
                        xhxVar5.onError(jza.b(c92Var8));
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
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
        if (!this.o) {
            this.f.cancel();
            this.i = true;
        }
        this.l = false;
        b();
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
        this.n.g(obj);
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
        } else {
            this.i = true;
            b();
        }
    }

    @Override // defpackage.bix
    public final void request(long j) {
        this.b.request(j);
    }
}
