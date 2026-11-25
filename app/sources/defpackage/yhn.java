package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yhn extends AtomicReference implements mzn {
    public final long b;
    public final zhn c;
    public volatile boolean d;
    public volatile rcw e;
    public int f;

    public yhn(zhn zhnVar, long j) {
        this.b = j;
        this.c = zhnVar;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        this.d = true;
        this.c.e();
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        if (jj9.setOnce(this, cj9Var) && (cj9Var instanceof ztr)) {
            ztr ztrVar = (ztr) cj9Var;
            int iRequestFusion = ztrVar.requestFusion(7);
            if (iRequestFusion == 1) {
                this.f = iRequestFusion;
                this.e = ztrVar;
                this.d = true;
                this.c.e();
                return;
            }
            if (iRequestFusion == 2) {
                this.f = iRequestFusion;
                this.e = ztrVar;
            }
        }
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        int i = this.f;
        zhn zhnVar = this.c;
        if (i != 0) {
            zhnVar.e();
            return;
        }
        if (zhnVar.get() == 0 && zhnVar.compareAndSet(0, 1)) {
            zhnVar.b.g(obj);
            if (zhnVar.decrementAndGet() == 0) {
                return;
            }
        } else {
            rcw tzwVar = this.e;
            if (tzwVar == null) {
                tzwVar = new tzw(zhnVar.e);
                this.e = tzwVar;
            }
            tzwVar.offer(obj);
            if (zhnVar.getAndIncrement() != 0) {
                return;
            }
        }
        zhnVar.f();
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        if (!jza.a(this.c.h, th)) {
            eo1.E(th);
            return;
        }
        this.c.d();
        this.d = true;
        this.c.e();
    }
}
