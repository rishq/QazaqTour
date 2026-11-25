package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ojn extends AtomicReference implements mzn {
    public final pjn b;
    public final long c;
    public final int d;
    public volatile rcw e;
    public volatile boolean f;

    public ojn(pjn pjnVar, long j, int i) {
        this.b = pjnVar;
        this.c = j;
        this.d = i;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        if (this.c == this.b.j) {
            this.f = true;
            this.b.d();
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        if (jj9.setOnce(this, cj9Var)) {
            if (cj9Var instanceof ztr) {
                ztr ztrVar = (ztr) cj9Var;
                int iRequestFusion = ztrVar.requestFusion(7);
                if (iRequestFusion == 1) {
                    this.e = ztrVar;
                    this.f = true;
                    this.b.d();
                    return;
                } else if (iRequestFusion == 2) {
                    this.e = ztrVar;
                    return;
                }
            }
            this.e = new tzw(this.d);
        }
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        if (this.c == this.b.j) {
            if (obj != null) {
                this.e.offer(obj);
            }
            this.b.d();
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        pjn pjnVar = this.b;
        pjnVar.getClass();
        if (this.c != pjnVar.j || !jza.a(pjnVar.e, th)) {
            eo1.E(th);
            return;
        }
        pjnVar.h.dispose();
        pjnVar.f = true;
        this.f = true;
        pjnVar.d();
    }
}
