package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ej9 implements txs {
    public final Function1 b;
    public fj9 c;

    public ej9(Function1 function1) {
        this.b = function1;
    }

    @Override // defpackage.txs
    public final void d() {
        this.c = (fj9) this.b.invoke(isg.d);
    }

    @Override // defpackage.txs
    public final void k() {
        fj9 fj9Var = this.c;
        if (fj9Var != null) {
            fj9Var.dispose();
        }
        this.c = null;
    }

    @Override // defpackage.txs
    public final void i() {
    }
}
