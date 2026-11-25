package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ahn extends AtomicReference implements mzn {
    public final mzn b;
    public final bhn c;

    public ahn(mzn mznVar, bhn bhnVar) {
        this.b = mznVar;
        this.c = bhnVar;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        bhn bhnVar = this.c;
        bhnVar.j = false;
        bhnVar.b();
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
        bhn bhnVar = this.c;
        c92 c92Var = bhnVar.e;
        c92Var.getClass();
        if (!jza.a(c92Var, th)) {
            eo1.E(th);
            return;
        }
        if (!bhnVar.g) {
            bhnVar.i.dispose();
        }
        bhnVar.j = false;
        bhnVar.b();
    }
}
