package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dhd implements vid, bix {
    public final xhx b;
    public final r96 c;
    public final wb d;
    public bix e;

    public dhd(xhx xhxVar, r96 r96Var, wb wbVar) {
        this.b = xhxVar;
        this.c = r96Var;
        this.d = wbVar;
    }

    @Override // defpackage.xhx
    public final void a() {
        if (this.e != zjx.CANCELLED) {
            this.b.a();
        }
    }

    @Override // defpackage.bix
    public final void cancel() {
        bix bixVar = this.e;
        zjx zjxVar = zjx.CANCELLED;
        if (bixVar != zjxVar) {
            this.e = zjxVar;
            try {
                this.d.run();
            } catch (Throwable th) {
                hvo.K(th);
                eo1.E(th);
            }
            bixVar.cancel();
        }
    }

    @Override // defpackage.xhx
    public final void e(bix bixVar) {
        xhx xhxVar = this.b;
        try {
            this.c.accept(bixVar);
            if (zjx.validate(this.e, bixVar)) {
                this.e = bixVar;
                xhxVar.e(this);
            }
        } catch (Throwable th) {
            hvo.K(th);
            bixVar.cancel();
            this.e = zjx.CANCELLED;
            laa.error(th, xhxVar);
        }
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        this.b.g(obj);
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        if (this.e != zjx.CANCELLED) {
            this.b.onError(th);
        } else {
            eo1.E(th);
        }
    }

    @Override // defpackage.bix
    public final void request(long j) {
        this.e.request(j);
    }
}
