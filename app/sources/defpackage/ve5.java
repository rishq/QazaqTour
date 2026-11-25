package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ve5 extends g83 implements oe5 {
    public final mzn b;
    public cj9 c;

    public ve5(mzn mznVar) {
        this.b = mznVar;
    }

    @Override // defpackage.oe5, defpackage.hnk
    public final void a() {
        this.b.a();
    }

    @Override // defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        if (jj9.validate(this.c, cj9Var)) {
            this.c = cj9Var;
            this.b.c(this);
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        this.c.dispose();
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.c.isDisposed();
    }

    @Override // defpackage.rcw
    public final boolean isEmpty() {
        return true;
    }

    @Override // defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        this.b.onError(th);
    }

    @Override // defpackage.rcw
    public final Object poll() {
        return null;
    }

    @Override // defpackage.hur
    public final int requestFusion(int i) {
        return 2;
    }

    @Override // defpackage.rcw
    public final void clear() {
    }
}
