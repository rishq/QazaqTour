package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class d750 implements g150 {
    public final b650 b;
    public final c650 c;
    public final Executor d;
    public final pp40 e;

    public d750(b650 b650Var, c650 c650Var, Executor executor, pp40 pp40Var) {
        this.b = b650Var;
        this.c = c650Var;
        this.d = executor;
        this.e = pp40Var;
    }

    @Override // defpackage.g150
    public final void L() {
        lpi lpiVar;
        lpi lpiVar2;
        sp40 sp40Var;
        b650 b650Var = this.b;
        if (this.c.e) {
            lg50 lg50VarO = b650Var.o();
            if (lg50VarO == null) {
                synchronized (b650Var) {
                    lpiVar = b650Var.m;
                }
                if (lpiVar != null && ((Boolean) qb40.d.c.a(xa40.b5)).booleanValue()) {
                    synchronized (b650Var) {
                        lpiVar2 = b650Var.m;
                    }
                    synchronized (b650Var) {
                        sp40Var = b650Var.n;
                    }
                    if (lpiVar2 == null || sp40Var == null) {
                        return;
                    }
                    h560 h560Var = new h560(o160.u(new lpi[]{lpiVar2, sp40Var}), false);
                    h560Var.k(new d660(h560Var, new sk40(this), (byte) 0), this.e);
                    return;
                }
            }
            if (lg50VarO != null) {
                gt40 gt40VarL = b650Var.l();
                gt40 gt40VarM = b650Var.m();
                if (gt40VarL == null) {
                    gt40VarL = gt40VarM != null ? gt40VarM : null;
                }
                if (gt40VarL != null) {
                    this.d.execute(new ot40(gt40VarL, (byte) 4));
                }
            }
        }
    }
}
