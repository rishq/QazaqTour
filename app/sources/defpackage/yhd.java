package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yhd implements vid, bix {
    public final xhx b;
    public bix c;

    public yhd(xhx xhxVar) {
        this.b = xhxVar;
    }

    @Override // defpackage.xhx
    public final void a() {
        this.b.a();
    }

    @Override // defpackage.bix
    public final void cancel() {
        this.c.cancel();
    }

    @Override // defpackage.xhx
    public final void e(bix bixVar) {
        if (zjx.validate(this.c, bixVar)) {
            this.c = bixVar;
            this.b.e(this);
        }
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        this.b.g(obj);
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        this.b.onError(th);
    }

    @Override // defpackage.bix
    public final void request(long j) {
        this.c.request(j);
    }
}
