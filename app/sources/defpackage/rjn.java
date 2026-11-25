package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rjn implements mzn, cj9 {
    public final mzn b;
    public boolean c;
    public cj9 d;
    public long e = 1;

    public rjn(mzn mznVar) {
        this.b = mznVar;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.d.dispose();
        this.b.a();
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        if (jj9.validate(this.d, cj9Var)) {
            this.d = cj9Var;
            long j = this.e;
            mzn mznVar = this.b;
            if (j != 0) {
                mznVar.c(this);
                return;
            }
            this.c = true;
            cj9Var.dispose();
            v9a.complete(mznVar);
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        this.d.dispose();
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        if (this.c) {
            return;
        }
        long j = this.e;
        long j2 = j - 1;
        this.e = j2;
        if (j > 0) {
            boolean z = j2 == 0;
            this.b.g(obj);
            if (z) {
                a();
            }
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.d.isDisposed();
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        if (this.c) {
            eo1.E(th);
            return;
        }
        this.c = true;
        this.d.dispose();
        this.b.onError(th);
    }
}
