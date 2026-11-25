package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ny40 implements g150 {
    public final gt40 b;
    public final pa50 c;
    public final fp50 d;

    public ny40(gt40 gt40Var, pa50 pa50Var, fp50 fp50Var) {
        this.b = gt40Var;
        this.c = pa50Var;
        this.d = fp50Var;
    }

    @Override // defpackage.g150
    public final void L() {
        gt40 gt40Var;
        if (!((Boolean) qb40.a().a(xa40.wc)).booleanValue() || (gt40Var = this.b) == null) {
            return;
        }
        String str = true != r2j.Z(gt40Var.K()) ? "0" : "1";
        f000 f000VarA = this.c.a();
        f000VarA.B("action", "hcp");
        f000VarA.B("hcp", str);
        f000VarA.H(this.d);
        f000VarA.Q();
    }
}
