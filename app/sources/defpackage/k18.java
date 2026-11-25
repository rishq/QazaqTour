package defpackage;

import com.alltrails.alltrails.ui.parks.ParkActivity;
import com.alltrails.alltrails.ui.parks.b;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k18 implements y62 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e08 b;

    public /* synthetic */ k18(e08 e08Var, byte b) {
        this.a = b;
        this.b = e08Var;
    }

    @Override // defpackage.y62
    public final bl20 a(spu spuVar) {
        byte b = this.a;
        e08 e08Var = this.b;
        switch (b) {
            case 0:
                m18 m18Var = (m18) e08Var.d;
                iop iopVar = (iop) m18Var.w.get();
                lw2 lw2Var = (lw2) m18Var.x.get();
                mr5 mr5Var = new mr5();
                p28 p28Var = m18Var.g;
                hz0 hz0Var = (hz0) p28Var.T2.get();
                hz0Var.getClass();
                xcj xcjVar = new xcj(hz0Var, 0);
                n030 n030VarL = p28Var.L();
                tfj tfjVar = (tfj) p28Var.D2.get();
                ga6 ga6Var = new ga6();
                sr1 sr1VarQ = p28Var.q();
                ofy ofyVar = (ofy) p28Var.c3.get();
                ofyVar.getClass();
                akp akpVar = new akp(n030VarL, tfjVar, ga6Var, new anc(sr1VarQ, ofyVar, (byte) 10));
                a4y a4yVarE = kzw.e(m18Var.d, (jpi) p28Var.a6.get(), (hm2) p28Var.U2.get());
                ParkActivity parkActivity = m18Var.e;
                hm2 hm2Var = (hm2) p28Var.U2.get();
                sfk sfkVar = (sfk) p28Var.E5.get();
                cgn cgnVar = (cgn) p28Var.Y4.get();
                v1k v1kVar = (v1k) p28Var.s5.get();
                j1k j1kVar = (j1k) p28Var.f5.get();
                xi50 xi50VarF0 = p28Var.f0();
                hm2Var.getClass();
                sfkVar.getClass();
                cgnVar.getClass();
                v1kVar.getClass();
                j1kVar.getClass();
                al5 al5Var = new al5();
                zyj zyjVar = new zyj(hm2Var, sfkVar, cgnVar, v1kVar, j1kVar, al5Var, null, xi50VarF0);
                parkActivity.getLifecycle().a(new gd6(zyjVar, al5Var, (byte) 8));
                jb6 jb6Var = new jb6(zyjVar.l);
                mlw mlwVar = (mlw) p28Var.H5.get();
                mlwVar.getClass();
                om9 om9Var = new om9(jb6Var, mlwVar);
                p28 p28Var2 = e08Var.b;
                return new b(spuVar, iopVar, lw2Var, mr5Var, xcjVar, akpVar, a4yVarE, om9Var, (s0o) p28Var2.N3.get(), new dgn((ybp) p28Var.E7.get(), (ofy) p28Var.c3.get()), new zt9((ybp) p28Var.E7.get(), (ws00) p28Var.h8.get(), (ofy) p28Var.c3.get(), (io6) p28Var.M2.get(), (io6) p28Var.x8.get()), new ykg((ybp) p28Var.E7.get()), (ybp) p28Var2.E7.get(), (yif) p28Var2.y7.get(), (ene) p28Var2.u4.get(), (kpe) p28Var2.kc.get(), new f000((hgc) p28Var.r3.get(), new vi((hz0) p28Var.T2.get(), (byte) 6)), new vi((hz0) p28Var.T2.get(), (byte) 6));
            case 1:
                return new n1g(spuVar, (iop) ((m18) e08Var.d).w.get(), new fv5());
            case 2:
                iop iopVar2 = (iop) ((m18) e08Var.d).w.get();
                p28 p28Var3 = e08Var.b;
                return new ty(spuVar, iopVar2, (s0o) p28Var3.N3.get(), (g4y) p28Var3.I3.get(), new gjk((byte) 23));
            case 3:
                return new b9(spuVar, (iop) ((m18) e08Var.d).w.get(), new ss4((byte) 23));
            case 4:
                return new bqp(spuVar, (iop) ((m18) e08Var.d).w.get(), new vs5());
            case 5:
                m18 m18Var2 = (m18) e08Var.d;
                return new zdp(spuVar, (qbe) m18Var2.l.get(), (jae) m18Var2.K.get(), (lce) m18Var2.k.get(), (lw2) m18Var2.x.get(), (odp) m18Var2.L.get(), (l18) m18Var2.M.get());
            default:
                m18 m18Var3 = (m18) e08Var.d;
                return new skp(spuVar, (qbe) m18Var3.l.get(), (jae) m18Var3.K.get(), (lce) m18Var3.k.get(), (odp) m18Var3.L.get(), (yif) e08Var.b.y7.get(), (l18) m18Var3.M.get());
        }
    }
}
