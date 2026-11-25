package defpackage;

import com.qazaqtour.qazaqtour.ui.homepage.c;
import com.google.gson.Gson;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a08 implements y62 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kx7 b;

    public /* synthetic */ a08(kx7 kx7Var, byte b) {
        this.a = b;
        this.b = kx7Var;
    }

    @Override // defpackage.y62
    public final bl20 a(spu spuVar) {
        byte b = this.a;
        kx7 kx7Var = this.b;
        switch (b) {
            case 0:
                sx5 sx5Var = new sx5();
                p28 p28Var = kx7Var.b;
                return new hvb(spuVar, sx5Var, (v7b) p28Var.wb.get(), (ptb) p28Var.Bb.get(), (zoe) ((xy7) kx7Var.e).w.get());
            case 1:
                ga6 ga6Var = new ga6();
                p28 p28Var2 = kx7Var.b;
                wvh wvhVarA = il9.a(p28Var2.Lb);
                tbb tbbVar = (tbb) p28Var2.aa.get();
                xy7 xy7Var = (xy7) kx7Var.e;
                xy7Var.getClass();
                p28 p28Var3 = xy7Var.c;
                orc orcVar = new orc(p28Var3.S(), new rwb((Gson) p28Var3.M0.get()), new w17((hgc) p28Var3.r3.get(), (byte) 0), ((zz7) xy7Var.u).d(), new w17((hgc) p28Var3.r3.get(), (byte) 1));
                z3s z3sVar = (z3s) p28Var2.za.get();
                zz7 zz7Var = (zz7) kx7Var.d;
                return new c(spuVar, ga6Var, wvhVarA, tbbVar, orcVar, z3sVar, zz7Var.j(), p28Var2.m0(), (s0o) p28Var2.N3.get(), (qsb) zz7Var.E1.get(), (v7b) p28Var2.wb.get(), (g4i) xy7Var.y.get(), p28Var2.L(), (tfj) p28Var2.D2.get(), p28Var2.L1(), zz7Var.d(), new tq1((hgc) p28Var3.r3.get(), (byte) 0), new grf((hgc) p28Var3.r3.get(), (byte) 4), (k1d) p28Var2.Gb.get(), new x1v((ofy) zz7Var.e.c3.get()), p28Var2.W(), new rwb((Gson) p28Var3.M0.get()), zz7Var.D());
            default:
                p28 p28Var4 = kx7Var.b;
                aa aaVarW0 = p28Var4.W0();
                yif yifVar = (yif) p28Var4.y7.get();
                anc ancVarM0 = p28Var4.m0();
                zz7 zz7Var2 = (zz7) kx7Var.d;
                jhk jhkVar = (jhk) zz7Var2.i2.get();
                g7 g7VarU = zz7Var2.u();
                cik cikVar = new cik();
                ofy ofyVar = (ofy) p28Var4.c3.get();
                of8 of8VarE = p28Var4.E();
                p28 p28Var5 = zz7Var2.e;
                ez6 ez6Var = new ez6((hgc) p28Var5.r3.get(), (byte) 3);
                w9d w9dVar = new w9d(p28Var5.L(), p28Var5.k1());
                ofy ofyVar2 = (ofy) p28Var5.c3.get();
                i60 i60VarL = p28Var5.l();
                jp8 jp8VarG = p28Var5.G();
                q0b q0bVar = tvu.b;
                cn3.D(q0bVar);
                return new uad(spuVar, aaVarW0, yifVar, ancVarM0, jhkVar, g7VarU, cikVar, ofyVar, of8VarE, ez6Var, w9dVar, new bad(ofyVar2, i60VarL, jp8VarG, q0bVar), new r9d(), new w9d((byte) 1), new w9d((byte) 3), zz7Var2.p(), new w9d((byte) 2), new lbd((hz0) ((xy7) kx7Var.e).c.T2.get(), (byte) 0), new gw7((byte) 29));
        }
    }
}
