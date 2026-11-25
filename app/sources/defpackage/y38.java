package defpackage;

import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y38 implements y62 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z38 b;

    public /* synthetic */ y38(z38 z38Var, byte b) {
        this.a = b;
        this.b = z38Var;
    }

    @Override // defpackage.y62
    public final bl20 a(spu spuVar) {
        byte b = this.a;
        z38 z38Var = this.b;
        switch (b) {
            case 0:
                p28 p28Var = z38Var.b;
                n030 n030VarL = p28Var.L();
                o220 o220Var = (o220) p28Var.da.get();
                s9 s9Var = (s9) p28Var.V2.get();
                skd skdVarT0 = p28Var.t0();
                hw5 hw5Var = new hw5();
                sx5 sx5Var = new sx5();
                ey7 ey7Var = (ey7) z38Var.e;
                p28 p28Var2 = (p28) ey7Var.c;
                rgg rggVar = new rgg(p28Var2.m1(), (s9) p28Var2.V2.get(), (tfj) p28Var2.D2.get(), new lng(p28Var2.L(), p28Var2.c.b), (jiu) ((z38) ey7Var.p).get(), (o220) p28Var2.da.get(), ey7Var.h(), new xim((hgc) p28Var2.r3.get(), (byte) 3), (io6) p28Var2.l3.get());
                vo5 vo5Var = (vo5) ey7Var.n;
                p28 p28Var3 = (p28) ey7Var.c;
                return new tki(spuVar, n030VarL, o220Var, s9Var, skdVarT0, hw5Var, sx5Var, rggVar, hki.u(vo5Var, (s9) p28Var3.V2.get(), (io6) p28Var3.M2.get(), (o220) p28Var3.da.get(), p28Var3.k0(), (sfk) p28Var3.E5.get(), (ofy) p28Var3.c3.get()), (ti00) p28Var.r5.get(), (ybp) p28Var.E7.get(), ey7Var.c(), (io6) p28Var.M2.get());
            default:
                p28 p28Var4 = z38Var.b;
                aa aaVarW0 = p28Var4.W0();
                yif yifVar = (yif) p28Var4.y7.get();
                anc ancVarM0 = p28Var4.m0();
                ey7 ey7Var2 = (ey7) z38Var.e;
                vo5 vo5Var2 = (vo5) ey7Var2.n;
                p28 p28Var5 = (p28) ey7Var2.c;
                jhk jhkVarN = t58.n(vo5Var2, p28Var5.B1(), (faj) p28Var5.oa.get(), (io6) p28Var5.M2.get());
                g7 g7Var = new g7((l24) ((dor) ey7Var2.i).get(), (Resources) p28Var5.J2.get(), (ofy) p28Var5.c3.get(), p28Var5.m0());
                cik cikVar = new cik();
                ofy ofyVar = (ofy) p28Var4.c3.get();
                of8 of8VarE = p28Var4.E();
                ez6 ez6Var = new ez6((hgc) p28Var5.r3.get(), (byte) 3);
                w9d w9dVar = new w9d(p28Var5.L(), p28Var5.k1());
                ofy ofyVar2 = (ofy) p28Var5.c3.get();
                i60 i60VarL = p28Var5.l();
                jp8 jp8VarG = p28Var5.G();
                q0b q0bVar = tvu.b;
                cn3.D(q0bVar);
                return new uad(spuVar, aaVarW0, yifVar, ancVarM0, jhkVarN, g7Var, cikVar, ofyVar, of8VarE, ez6Var, w9dVar, new bad(ofyVar2, i60VarL, jp8VarG, q0bVar), new r9d(), new w9d((byte) 1), new w9d((byte) 3), new jad((xac) p28Var5.n9.get(), (qac) p28Var5.r9.get(), (lhg) p28Var5.pa.get(), (gmf) p28Var5.s9.get()), new w9d((byte) 2), new lbd((hz0) p28Var5.T2.get(), (byte) 0), new gw7((byte) 29));
        }
    }
}
