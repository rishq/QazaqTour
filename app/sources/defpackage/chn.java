package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class chn extends AtomicReference implements mzn {
    public final zmv b;
    public final dhn c;

    public chn(zmv zmvVar, dhn dhnVar) {
        this.b = zmvVar;
        this.c = dhnVar;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        dhn dhnVar = this.c;
        dhnVar.h = false;
        dhnVar.b();
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        jj9.replace(this, cj9Var);
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        this.b.g(obj);
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        this.c.dispose();
        this.b.onError(th);
    }
}
