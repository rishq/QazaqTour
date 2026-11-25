package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zp00 extends up00 {
    public final /* synthetic */ byte a;
    public final lp00 b;

    public /* synthetic */ zp00(lp00 lp00Var, byte b) {
        this.a = b;
        this.b = lp00Var;
    }

    @Override // defpackage.up00, defpackage.jp00
    public void d(lp00 lp00Var) {
        switch (this.a) {
            case 0:
                aq00 aq00Var = (aq00) this.b;
                aq00Var.G.remove(lp00Var);
                if (!aq00Var.u()) {
                    aq00Var.z(aq00Var, vaz.e, false);
                    aq00Var.s = true;
                    aq00Var.z(aq00Var, vaz.d, false);
                }
                break;
        }
    }

    @Override // defpackage.up00, defpackage.jp00
    public void e(lp00 lp00Var) {
        byte b = this.a;
        lp00 lp00Var2 = this.b;
        switch (b) {
            case 1:
                aq00 aq00Var = (aq00) lp00Var2;
                int i = aq00Var.I - 1;
                aq00Var.I = i;
                if (i == 0) {
                    aq00Var.J = false;
                    aq00Var.m();
                }
                lp00Var.C(this);
                break;
            case 2:
                lp00Var2.F();
                lp00Var.C(this);
                break;
        }
    }

    @Override // defpackage.up00, defpackage.jp00
    public void f(lp00 lp00Var) {
        switch (this.a) {
            case 1:
                aq00 aq00Var = (aq00) this.b;
                if (!aq00Var.J) {
                    aq00Var.N();
                    aq00Var.J = true;
                }
                break;
        }
    }
}
