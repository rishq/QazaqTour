package defpackage;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class df3 extends CountDownLatch implements vid {
    public Object b;
    public Throwable c;
    public bix d;

    @Override // defpackage.xhx
    public final void a() {
        countDown();
    }

    @Override // defpackage.xhx
    public final void e(bix bixVar) {
        if (zjx.validate(this.d, bixVar)) {
            this.d = bixVar;
            bixVar.request(Long.MAX_VALUE);
        }
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        if (this.b == null) {
            this.b = obj;
            this.d.cancel();
            countDown();
        }
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        if (this.b == null) {
            this.c = th;
        } else {
            eo1.E(th);
        }
        countDown();
    }
}
