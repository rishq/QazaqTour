package defpackage;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class yid extends gt8 implements vid, bix {
    public bix d;

    @Override // defpackage.xhx
    public final void a() {
        b(this.c);
    }

    @Override // defpackage.bix
    public final void cancel() {
        set(4);
        this.c = null;
        this.d.cancel();
    }

    @Override // defpackage.xhx
    public final void e(bix bixVar) {
        if (zjx.validate(this.d, bixVar)) {
            this.d = bixVar;
            this.b.e(this);
            bixVar.request(Long.MAX_VALUE);
        }
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        Collection collection = (Collection) this.c;
        if (collection != null) {
            collection.add(obj);
        }
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        this.c = null;
        this.b.onError(th);
    }
}
