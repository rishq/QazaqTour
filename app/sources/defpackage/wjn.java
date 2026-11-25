package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wjn extends AtomicReference implements mzn, cj9 {
    public final zmv b;
    public final ga3 c;
    public final AtomicReference d = new AtomicReference();
    public final AtomicReference e = new AtomicReference();

    public wjn(zmv zmvVar, ga3 ga3Var) {
        this.b = zmvVar;
        this.c = ga3Var;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        jj9.dispose(this.e);
        this.b.a();
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        jj9.setOnce(this.d, cj9Var);
    }

    @Override // defpackage.cj9
    public final void dispose() {
        jj9.dispose(this.d);
        jj9.dispose(this.e);
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        zmv zmvVar = this.b;
        Object obj2 = get();
        if (obj2 != null) {
            try {
                Object objApply = this.c.apply(obj, obj2);
                cn1.d0(objApply, "The combiner returned a null value");
                zmvVar.g(objApply);
            } catch (Throwable th) {
                hvo.K(th);
                dispose();
                zmvVar.onError(th);
            }
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return jj9.isDisposed((cj9) this.d.get());
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        jj9.dispose(this.e);
        this.b.onError(th);
    }
}
