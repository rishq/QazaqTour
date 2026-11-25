package defpackage;

import android.content.res.Resources;
import android.hardware.SensorManager;
import android.view.WindowManager;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class c48 implements y62 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z38 b;

    public /* synthetic */ c48(z38 z38Var, byte b) {
        this.a = b;
        this.b = z38Var;
    }

    @Override // defpackage.y62
    public final bl20 a(spu spuVar) {
        byte b = this.a;
        z38 z38Var = this.b;
        switch (b) {
            case 0:
                p38 p38Var = (p38) z38Var.e;
                vhi vhiVarC = p38Var.c();
                elv elvVar = new elv();
                p28 p28Var = p38Var.c;
                n030 n030VarL = p28Var.L();
                o220 o220Var = (o220) p28Var.da.get();
                s9 s9Var = (s9) p28Var.V2.get();
                voe voeVarG = p38Var.g();
                xyb xybVar = (xyb) p28Var.ea.get();
                xybVar.getClass();
                vxe vxeVar = new vxe(n030VarL, o220Var, s9Var, voeVarG, xybVar, new sx5(), new hw5(), (slw) p28Var.K7.get(), (tfj) p28Var.D2.get(), (io6) p28Var.l3.get());
                vhi vhiVarC2 = p38Var.c();
                p28 p28Var2 = (p28) ((ey7) p38Var.m).c;
                pl40 pl40Var = new pl40(vhiVarC2, new i550((hz0) p28Var2.T2.get(), p28Var2.q0()), new elv(), (byte) 6);
                lng lngVar = new lng(new elv(), (hz0) ((p28) ((ey7) z38Var.d).c).T2.get());
                p28 p28Var3 = z38Var.b;
                return new a42(spuVar, vhiVarC, elvVar, vxeVar, pl40Var, lngVar, (yif) p28Var3.y7.get(), (tfj) p28Var3.D2.get(), (s0o) p28Var3.N3.get());
            case 1:
                p28 p28Var4 = z38Var.b;
                n030 n030VarL2 = p28Var4.L();
                o220 o220Var2 = (o220) p28Var4.da.get();
                s9 s9Var2 = (s9) p28Var4.V2.get();
                skd skdVarT0 = p28Var4.t0();
                hw5 hw5Var = new hw5();
                sx5 sx5Var = new sx5();
                p38 p38Var2 = (p38) z38Var.e;
                p28 p28Var5 = p38Var2.c;
                rgg rggVar = new rgg(p28Var5.m1(), (s9) p28Var5.V2.get(), (tfj) p28Var5.D2.get(), new lng(p28Var5.L(), p28Var5.c.b), (jiu) ((z38) p38Var2.K).get(), (o220) p28Var5.da.get(), p38Var2.g(), new xim((hgc) p28Var5.r3.get(), (byte) 3), (io6) p28Var5.l3.get());
                vo5 vo5Var = (vo5) p38Var2.l;
                p28 p28Var6 = p38Var2.c;
                s9 s9Var3 = (s9) p28Var6.V2.get();
                io6 io6Var = (io6) p28Var6.M2.get();
                o220 o220Var3 = (o220) p28Var6.da.get();
                ya30 ya30Var = (ya30) p28Var6.Z4.get();
                zfk zfkVarM1 = p28Var6.m1();
                ti00 ti00Var = (ti00) p28Var6.r5.get();
                slw slwVar = (slw) p28Var6.K7.get();
                io6 io6Var2 = (io6) p28Var6.M2.get();
                io6 io6Var3 = (io6) p28Var6.l3.get();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                return new tki(spuVar, n030VarL2, o220Var2, s9Var2, skdVarT0, hw5Var, sx5Var, rggVar, hki.u(vo5Var, s9Var3, io6Var, o220Var3, new k3l(ya30Var, zfkVarM1, ti00Var, slwVar, io6Var2, io6Var3, q0bVar), (sfk) p28Var6.E5.get(), (ofy) p28Var6.c3.get()), (ti00) p28Var4.r5.get(), (ybp) p28Var4.E7.get(), p38Var2.c(), (io6) p28Var4.M2.get());
            default:
                p28 p28Var7 = z38Var.b;
                aa aaVarW0 = p28Var7.W0();
                yif yifVar = (yif) p28Var7.y7.get();
                anc ancVarM0 = p28Var7.m0();
                p38 p38Var3 = (p38) z38Var.e;
                vo5 vo5Var2 = (vo5) p38Var3.l;
                p28 p28Var8 = p38Var3.c;
                jhk jhkVarN = t58.n(vo5Var2, new m930((SensorManager) p28Var8.ma.get(), (WindowManager) p28Var8.na.get(), (ofy) p28Var8.c3.get()), (faj) p28Var8.oa.get(), (io6) p28Var8.M2.get());
                g7 g7Var = new g7((l24) p38Var3.M.get(), (Resources) p28Var8.J2.get(), (ofy) p28Var8.c3.get(), p28Var8.m0());
                cik cikVar = new cik();
                ofy ofyVar = (ofy) p28Var7.c3.get();
                of8 of8VarE = p28Var7.E();
                ez6 ez6Var = new ez6((hgc) p28Var8.r3.get(), (byte) 3);
                w9d w9dVar = new w9d(p28Var8.L(), p28Var8.k1());
                ofy ofyVar2 = (ofy) p28Var8.c3.get();
                i60 i60VarL = p28Var8.l();
                jp8 jp8VarG = p28Var8.G();
                q0b q0bVar2 = tvu.b;
                cn3.D(q0bVar2);
                return new uad(spuVar, aaVarW0, yifVar, ancVarM0, jhkVarN, g7Var, cikVar, ofyVar, of8VarE, ez6Var, w9dVar, new bad(ofyVar2, i60VarL, jp8VarG, q0bVar2), new r9d(), new w9d((byte) 1), new w9d((byte) 3), new jad((xac) p28Var8.n9.get(), (qac) p28Var8.r9.get(), (lhg) p28Var8.pa.get(), (gmf) p28Var8.s9.get()), new w9d((byte) 2), new lbd((hz0) p28Var8.T2.get(), (byte) 0), new gw7((byte) 29));
        }
    }
}
