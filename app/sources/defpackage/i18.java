package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i18 implements y62 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e08 b;

    public /* synthetic */ i18(e08 e08Var, byte b) {
        this.a = b;
        this.b = e08Var;
    }

    @Override // defpackage.y62
    public final bl20 a(spu spuVar) {
        byte b = this.a;
        e08 e08Var = this.b;
        switch (b) {
            case 0:
                p28 p28Var = e08Var.b;
                pcz pczVarJ1 = p28Var.J1();
                n030 n030VarL = p28Var.L();
                wpq wpqVar = (wpq) p28Var.Q4.get();
                j18 j18Var = (j18) e08Var.d;
                jiu jiuVar = (jiu) j18Var.B.get();
                om9 om9VarF = j18Var.f();
                o220 o220Var = (o220) p28Var.da.get();
                s9 s9Var = (s9) p28Var.V2.get();
                xyb xybVarU0 = p28Var.u0();
                p28 p28Var2 = j18Var.e;
                return new boq(spuVar, pczVarJ1, n030VarL, wpqVar, jiuVar, om9VarF, o220Var, s9Var, xybVarU0, new vi((hz0) p28Var2.T2.get(), (byte) 4), new k3l((s0o) p28Var2.N3.get(), p28Var2.L(), (faj) p28Var2.oa.get()));
            default:
                return new eqh(spuVar, (e89) ((j18) e08Var.d).E1.get(), e08Var.b.c2());
        }
    }
}
