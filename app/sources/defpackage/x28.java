package defpackage;

import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x28 implements y62 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k28 b;

    public /* synthetic */ x28(k28 k28Var, byte b) {
        this.a = b;
        this.b = k28Var;
    }

    @Override // defpackage.y62
    public final bl20 a(spu spuVar) {
        byte b = this.a;
        k28 k28Var = this.b;
        switch (b) {
            case 0:
                d18 d18Var = (d18) k28Var.d;
                by00 by00Var = (by00) d18Var.f.get();
                hys hysVar = new hys((s9) d18Var.d.V2.get());
                by00 by00Var2 = (by00) d18Var.f.get();
                p28 p28Var = d18Var.d;
                euw euwVar = new euw(by00Var2, (ofy) p28Var.c3.get());
                yuf yufVar = new yuf(p28Var.L(), (byte) 27);
                unm unmVar = new unm((o220) p28Var.da.get(), d18Var.g());
                zv00 zv00Var = new zv00((o220) p28Var.da.get(), (s9) p28Var.V2.get(), (ofy) p28Var.c3.get());
                x46 x46Var = new x46((o220) p28Var.da.get(), (s9) p28Var.V2.get(), new sx5(), new hw5(), (ofy) p28Var.c3.get());
                k77 k77Var = new k77((byte) 1);
                kt00 kt00Var = (kt00) d18Var.g.get();
                kt00Var.getClass();
                mxt mxtVar = new mxt();
                mxtVar.d = kt00Var;
                e6x e6xVarO = al6.O(Boolean.FALSE);
                mxtVar.b = e6xVarO;
                mxtVar.c = oo3.s(e6xVarO);
                dl dlVar = new dl(new x66((hgc) p28Var.r3.get(), (byte) 6), p28Var.m1(), (ofy) p28Var.c3.get());
                g830 g830Var = (g830) d18Var.j.get();
                p28 p28Var2 = k28Var.b;
                return new uw00(spuVar, by00Var, hysVar, euwVar, yufVar, unmVar, zv00Var, x46Var, k77Var, mxtVar, dlVar, g830Var, (s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get(), (y28) d18Var.k.get());
            default:
                p28 p28Var3 = k28Var.b;
                aa aaVarW0 = p28Var3.W0();
                yif yifVar = (yif) p28Var3.y7.get();
                anc ancVarM0 = p28Var3.m0();
                d18 d18Var2 = (d18) k28Var.d;
                Object obj = d18Var2.E;
                p28 p28Var4 = d18Var2.d;
                m930 m930VarB1 = p28Var4.B1();
                faj fajVar = (faj) p28Var4.oa.get();
                io6 io6Var = (io6) p28Var4.M2.get();
                fajVar.getClass();
                io6Var.getClass();
                jhk jhkVar = new jhk(m930VarB1, fajVar, io6Var);
                g7 g7Var = new g7((l24) d18Var2.m.get(), (Resources) p28Var4.J2.get(), (ofy) p28Var4.c3.get(), p28Var4.m0());
                cik cikVar = new cik();
                ofy ofyVar = (ofy) p28Var3.c3.get();
                of8 of8VarE = p28Var3.E();
                ez6 ez6Var = new ez6((hgc) p28Var4.r3.get(), (byte) 3);
                w9d w9dVar = new w9d(p28Var4.L(), p28Var4.k1());
                ofy ofyVar2 = (ofy) p28Var4.c3.get();
                i60 i60VarL = p28Var4.l();
                jp8 jp8VarG = p28Var4.G();
                q0b q0bVar = tvu.b;
                cn3.D(q0bVar);
                return new uad(spuVar, aaVarW0, yifVar, ancVarM0, jhkVar, g7Var, cikVar, ofyVar, of8VarE, ez6Var, w9dVar, new bad(ofyVar2, i60VarL, jp8VarG, q0bVar), new r9d(), new w9d((byte) 1), new w9d((byte) 3), new jad((xac) p28Var4.n9.get(), (qac) p28Var4.r9.get(), (lhg) p28Var4.pa.get(), (gmf) p28Var4.s9.get()), new w9d((byte) 2), new lbd((hz0) p28Var4.T2.get(), (byte) 0), new gw7((byte) 29));
        }
    }
}
