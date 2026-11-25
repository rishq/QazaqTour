package defpackage;

import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class x560 extends b560 {
    public w560 q;

    @Override // defpackage.x460
    public final void h() {
        w560 w560Var = this.q;
        if (w560Var != null) {
            w560Var.g();
        }
    }

    @Override // defpackage.b560
    public final void v() {
        w560 w560Var = this.q;
        if (w560Var != null) {
            try {
                w560Var.d.execute(w560Var);
            } catch (RejectedExecutionException e) {
                w560Var.e.e(e);
            }
        }
    }

    @Override // defpackage.b560
    public final void x(int i) {
        this.m = null;
        if (i == 1) {
            this.q = null;
        }
    }
}
