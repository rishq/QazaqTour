package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jhn implements mzn, cj9 {
    public final zmv b;
    public final short c;
    public final pvu d;
    public cj9 e;
    public vgd f;
    public volatile long g;
    public boolean h;

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public jhn(zmv zmvVar, long j, pvu pvuVar) {
        this.b = zmvVar;
        this.c = (int) j;
        this.d = pvuVar;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        if (this.h) {
            return;
        }
        this.h = true;
        vgd vgdVar = this.f;
        if (vgdVar != null) {
            jj9.dispose(vgdVar);
        }
        if (vgdVar != null) {
            vgdVar.run();
        }
        this.b.a();
        this.d.dispose();
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        if (jj9.validate(this.e, cj9Var)) {
            this.e = cj9Var;
            this.b.c(this);
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        this.e.dispose();
        this.d.dispose();
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        if (this.h) {
            return;
        }
        long j = this.g + 1;
        this.g = j;
        vgd vgdVar = this.f;
        if (vgdVar != null) {
            jj9.dispose(vgdVar);
        }
        vgd vgdVar2 = new vgd(obj, j, this);
        this.f = vgdVar2;
        jj9.replace(vgdVar2, this.d.b(vgdVar2, this.c, TimeUnit.MILLISECONDS));
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.d.isDisposed();
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        if (this.h) {
            eo1.E(th);
            return;
        }
        vgd vgdVar = this.f;
        if (vgdVar != null) {
            jj9.dispose(vgdVar);
        }
        this.h = true;
        this.b.onError(th);
        this.d.dispose();
    }
}
