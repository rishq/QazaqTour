package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kin implements vid, cj9 {
    public final mzn b;
    public bix c;

    public kin(mzn mznVar) {
        this.b = mznVar;
    }

    @Override // defpackage.xhx
    public final void a() {
        this.b.a();
    }

    @Override // defpackage.cj9
    public final void dispose() {
        this.c.cancel();
        this.c = zjx.CANCELLED;
    }

    @Override // defpackage.xhx
    public final void e(bix bixVar) {
        if (zjx.validate(this.c, bixVar)) {
            this.c = bixVar;
            this.b.c(this);
            bixVar.request(Long.MAX_VALUE);
        }
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        this.b.g(obj);
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.c == zjx.CANCELLED;
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        this.b.onError(th);
    }
}
