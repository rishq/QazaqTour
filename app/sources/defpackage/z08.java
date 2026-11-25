package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z08 implements y62 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kx7 b;

    public /* synthetic */ z08(kx7 kx7Var, byte b) {
        this.a = b;
        this.b = kx7Var;
    }

    @Override // defpackage.y62
    public final bl20 a(spu spuVar) {
        byte b = this.a;
        kx7 kx7Var = this.b;
        switch (b) {
            case 0:
                p28 p28Var = kx7Var.b;
                n030 n030VarL = p28Var.L();
                yre yreVar = (yre) p28Var.bc.get();
                d18 d18Var = (d18) kx7Var.e;
                wre wreVar = (wre) d18Var.e.get();
                wpq wpqVar = (wpq) p28Var.Q4.get();
                rom romVar = (rom) ((y08) kx7Var.d).c3.get();
                p28 p28Var2 = d18Var.d;
                return new erq(spuVar, n030VarL, yreVar, wreVar, wpqVar, romVar, new mlq((hz0) p28Var2.T2.get()), (rmq) d18Var.f.get(), new hpk((ozq) p28Var.u3.get()), new euw((io6) p28Var2.l3.get(), (x7s) p28Var2.hc.get(), p28Var2.J1(), (wpq) p28Var2.Q4.get()));
            default:
                p28 p28Var3 = kx7Var.b;
                pcz pczVarJ1 = p28Var3.J1();
                n030 n030VarL2 = p28Var3.L();
                wpq wpqVar2 = (wpq) p28Var3.Q4.get();
                d18 d18Var2 = (d18) kx7Var.e;
                jiu jiuVar = (jiu) ((kx7) d18Var2.M).get();
                om9 om9Var = (om9) ((y08) kx7Var.d).x2.get();
                o220 o220Var = (o220) p28Var3.da.get();
                s9 s9Var = (s9) p28Var3.V2.get();
                p28 p28Var4 = d18Var2.d;
                vo5 vo5Var = p28Var4.k0;
                xyb xybVar = (xyb) p28Var4.ea.get();
                xybVar.getClass();
                return new boq(spuVar, pczVarJ1, n030VarL2, wpqVar2, jiuVar, om9Var, o220Var, s9Var, xybVar, new vi((hz0) p28Var4.T2.get(), (byte) 4), new k3l((s0o) p28Var4.N3.get(), p28Var4.L(), (faj) p28Var4.oa.get()));
        }
    }
}
