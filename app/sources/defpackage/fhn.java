package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class fhn extends AtomicReference implements oe5 {
    public final ghn b;

    public fhn(ghn ghnVar) {
        this.b = ghnVar;
    }

    @Override // defpackage.oe5, defpackage.hnk
    public final void a() {
        ghn ghnVar = this.b;
        ghnVar.j = false;
        ghnVar.b();
    }

    @Override // defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        jj9.replace(this, cj9Var);
    }

    @Override // defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        ghn ghnVar = this.b;
        c92 c92Var = ghnVar.e;
        c92Var.getClass();
        if (!jza.a(c92Var, th)) {
            eo1.E(th);
            return;
        }
        if (ghnVar.d != tta.IMMEDIATE) {
            ghnVar.j = false;
            ghnVar.b();
            return;
        }
        ghnVar.l = true;
        ghnVar.i.dispose();
        c92 c92Var2 = ghnVar.e;
        c92Var2.getClass();
        Throwable thB = jza.b(c92Var2);
        if (thB != jza.a) {
            ghnVar.b.onError(thB);
        }
        if (ghnVar.getAndIncrement() == 0) {
            ghnVar.h.clear();
        }
    }
}
