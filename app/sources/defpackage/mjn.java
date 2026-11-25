package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mjn implements mzn, cj9 {
    public final mzn b;
    public long c = 1;
    public cj9 d;

    public mjn(mzn mznVar) {
        this.b = mznVar;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        this.b.a();
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        if (jj9.validate(this.d, cj9Var)) {
            this.d = cj9Var;
            this.b.c(this);
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        this.d.dispose();
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        long j = this.c;
        if (j != 0) {
            this.c = j - 1;
        } else {
            this.b.g(obj);
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.d.isDisposed();
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        this.b.onError(th);
    }
}
