package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xhd implements mzn, bix {
    public final xhx b;
    public cj9 c;

    public xhd(xhx xhxVar) {
        this.b = xhxVar;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        this.b.a();
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        this.c = cj9Var;
        this.b.e(this);
    }

    @Override // defpackage.bix
    public final void cancel() {
        this.c.dispose();
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        this.b.g(obj);
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        this.b.onError(th);
    }

    @Override // defpackage.bix
    public final void request(long j) {
    }
}
