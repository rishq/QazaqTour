package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class xin extends AtomicInteger implements mzn {
    public final mzn b;
    public final e74 c;
    public final njn d;
    public long e;

    public xin(mzn mznVar, long j, e74 e74Var, njn njnVar) {
        this.b = mznVar;
        this.c = e74Var;
        this.d = njnVar;
        this.e = j;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        long j = this.e;
        if (j != Long.MAX_VALUE) {
            this.e = j - 1;
        }
        if (j != 0) {
            b();
        } else {
            this.b.a();
        }
    }

    public final void b() {
        if (getAndIncrement() == 0) {
            int iAddAndGet = 1;
            while (!this.c.isDisposed()) {
                this.d.b(this);
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        jj9.replace(this.c, cj9Var);
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        this.b.g(obj);
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        this.b.onError(th);
    }
}
