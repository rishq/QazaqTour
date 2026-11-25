package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import com.alltrails.alltrails.apiclient.IAllTrailsService;
import com.alltrails.alltrails.community.connections.integrations.permission.a;
import com.alltrails.alltrails.ui.guides.GuideActivity;
import com.alltrails.alltrails.ui.trail.flyovers.ui.b;
import com.alltrails.custom.route.details.ui.CustomRouteDetailsActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vx7 implements y62 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vx7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.y62
    public final bl20 a(spu spuVar) {
        byte b = this.a;
        byte b2 = 26;
        Object obj = this.b;
        switch (b) {
            case 0:
                kx7 kx7Var = (kx7) obj;
                wx7 wx7Var = (wx7) kx7Var.e;
                return new jm(new phm(wx7Var.f(), wx7Var.e()), (a5j) kx7Var.b.Ca.get(), spuVar);
            case 1:
                rx7 rx7Var = (rx7) obj;
                p28 p28Var = rx7Var.b;
                vhi vhiVarG = p28Var.g();
                elv elvVar = new elv();
                ey7 ey7Var = (ey7) rx7Var.d;
                p28 p28Var2 = (p28) ey7Var.c;
                n030 n030VarL = p28Var2.L();
                o220 o220Var = (o220) p28Var2.da.get();
                s9 s9Var = (s9) p28Var2.V2.get();
                xyb xybVar = (xyb) p28Var2.ea.get();
                xybVar.getClass();
                xyb xybVar2 = (xyb) p28Var2.ea.get();
                xybVar2.getClass();
                voe voeVar = new voe(xybVar, xybVar2, (slw) p28Var2.K7.get());
                xyb xybVar3 = (xyb) p28Var2.ea.get();
                xybVar3.getClass();
                vxe vxeVar = new vxe(n030VarL, o220Var, s9Var, voeVar, xybVar3, new sx5(), new hw5(), (slw) p28Var2.K7.get(), (tfj) p28Var2.D2.get(), (io6) p28Var2.l3.get());
                p28 p28Var3 = (p28) ey7Var.c;
                return new a42(spuVar, vhiVarG, elvVar, vxeVar, new pl40(p28Var3.g(), new i550((hz0) p28Var3.T2.get(), p28Var3.q0()), new elv(), (byte) 6), new lng(new elv(), (hz0) p28Var3.T2.get()), (yif) p28Var.y7.get(), (tfj) p28Var.D2.get(), (s0o) p28Var.N3.get());
            case 2:
                rx7 rx7Var2 = (rx7) obj;
                p28 p28Var4 = rx7Var2.b;
                aa aaVarW0 = p28Var4.W0();
                yif yifVar = (yif) p28Var4.y7.get();
                anc ancVarM0 = p28Var4.m0();
                hy7 hy7Var = (hy7) rx7Var2.d;
                Object obj2 = hy7Var.v;
                p28 p28Var5 = hy7Var.c;
                m930 m930VarB1 = p28Var5.B1();
                faj fajVar = (faj) p28Var5.oa.get();
                io6 io6Var = (io6) p28Var5.M2.get();
                fajVar.getClass();
                io6Var.getClass();
                jhk jhkVar = new jhk(m930VarB1, fajVar, io6Var);
                g7 g7Var = new g7((l24) hy7Var.u.get(), (Resources) p28Var5.J2.get(), (ofy) p28Var5.c3.get(), p28Var5.m0());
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
                return new uad(spuVar, aaVarW0, yifVar, ancVarM0, jhkVar, g7Var, cikVar, ofyVar, of8VarE, ez6Var, w9dVar, new bad(ofyVar2, i60VarL, jp8VarG, q0bVar), new r9d(), new w9d((byte) 1), new w9d((byte) 3), new jad((xac) p28Var5.n9.get(), (qac) p28Var5.r9.get(), (lhg) p28Var5.pa.get(), (gmf) p28Var5.s9.get()), new w9d((byte) 2), new lbd((hz0) p28Var5.T2.get(), (byte) 0), new gw7((byte) 29));
            case 3:
                rx7 rx7Var3 = (rx7) obj;
                p28 p28Var6 = rx7Var3.b;
                io6 io6Var2 = (io6) p28Var6.M2.get();
                yy7 yy7Var = (yy7) rx7Var3.d;
                Object obj3 = yy7Var.E;
                CustomRouteDetailsActivity customRouteDetailsActivity = (CustomRouteDetailsActivity) yy7Var.F;
                p28 p28Var7 = yy7Var.e;
                hm2 hm2Var = (hm2) p28Var7.U2.get();
                sfk sfkVar = (sfk) p28Var7.E5.get();
                cgn cgnVar = (cgn) p28Var7.Y4.get();
                v1k v1kVar = (v1k) p28Var7.s5.get();
                j1k j1kVar = (j1k) p28Var7.f5.get();
                xi50 xi50VarF0 = p28Var7.f0();
                hm2Var.getClass();
                sfkVar.getClass();
                cgnVar.getClass();
                v1kVar.getClass();
                j1kVar.getClass();
                al5 al5Var = new al5();
                zyj zyjVar = new zyj(hm2Var, sfkVar, cgnVar, v1kVar, j1kVar, al5Var, null, xi50VarF0);
                customRouteDetailsActivity.getLifecycle().a(new gd6(zyjVar, al5Var, (byte) 1));
                om9 om9Var = new om9(new jb6(zyjVar.l));
                yif yifVar2 = (yif) p28Var6.y7.get();
                n640 n640Var = new n640(new ox50((sfk) p28Var7.E5.get()), new tab((sfk) p28Var7.E5.get(), (pyx) p28Var7.g4.get()), new qvy((sfk) p28Var7.E5.get()), (s0o) p28Var7.N3.get());
                xr7 xr7Var = (xr7) yy7Var.f.get();
                g830 g830Var = (g830) yy7Var.i.get();
                g830 g830Var2 = (g830) yy7Var.i.get();
                jiu jiuVar = (jiu) ((rx7) yy7Var.J).get();
                uqe uqeVar = new uqe((k8r) p28Var7.b6.get());
                ofy ofyVar3 = (ofy) p28Var7.c3.get();
                p5w p5wVar = (p5w) p28Var7.O9.get();
                hz0 hz0Var = (hz0) p28Var7.T2.get();
                hz0Var.getClass();
                ozv ozvVar = new ozv(uqeVar, ofyVar3, p5wVar, new d4w(customRouteDetailsActivity, hz0Var, ys0.Unknown));
                i77 i77Var = new i77((hz0) p28Var7.T2.get(), (io6) p28Var7.M2.get(), (byte) 0);
                ofy ofyVar4 = (ofy) p28Var6.c3.get();
                vu vuVarC = yy7Var.c();
                s0o s0oVar = (s0o) p28Var6.N3.get();
                dgn dgnVar = new dgn((sfk) p28Var7.E5.get(), (ofy) p28Var7.c3.get());
                mpd mpdVar = new mpd((s9) p28Var7.V2.get());
                g4c g4cVar = (g4c) yy7Var.j.get();
                kx50 kx50Var = new kx50((Object) p28Var7.h0(), (byte) 26);
                vu vuVarJ0 = p28Var6.j0();
                grf grfVarB0 = p28Var6.B0();
                zct zctVar = (zct) p28Var6.Sa.get();
                aa9 aa9Var = new aa9((hz0) p28Var7.T2.get(), (byte) 1);
                k77 k77Var = new k77((byte) 0);
                ofy ofyVar5 = (ofy) p28Var7.c3.get();
                Context context = p28Var7.c.b;
                xs4 xs4Var = new xs4(new s77(ofyVar5, new mpd((Object) kf60.B(context), (byte) 11), yy7Var.c(), (hs7) yy7Var.k.get(), new mpd((s9) p28Var7.V2.get()), new vua(), new dgn(p28Var7.L(), context), p28Var7.L()), new mr5(), (s0o) p28Var7.N3.get());
                e26 e26Var = new e26((byte) 1);
                wvh wvhVarA = il9.a((rx7) yy7Var.K);
                Context context2 = p28Var7.c.b;
                return new ka7(spuVar, io6Var2, om9Var, yifVar2, n640Var, xr7Var, g830Var, g830Var2, jiuVar, ozvVar, i77Var, ofyVar4, vuVarC, s0oVar, dgnVar, mpdVar, g4cVar, kx50Var, vuVarJ0, grfVarB0, zctVar, aa9Var, k77Var, xs4Var, e26Var, new mq50(wvhVarA, new hn3(context2, (byte) 0), new pn3(context2)), new d6r(new uqe((k8r) p28Var7.b6.get()), new whu((k8r) p28Var7.b6.get(), (pyx) p28Var7.g4.get())), new pl40(new pn3(p28Var7.c.b)), new pl40(new pxm(new gn3(p28Var7.c.b, false))), new t2h(kzw.e(yy7Var.d, (jpi) p28Var7.a6.get(), (hm2) p28Var7.U2.get()), (byte) 0));
            case 4:
                rx7 rx7Var4 = (rx7) obj;
                p28 p28Var8 = rx7Var4.b;
                ti00 ti00Var = (ti00) p28Var8.r5.get();
                sfk sfkVar2 = (sfk) p28Var8.E5.get();
                oz7 oz7Var = (oz7) rx7Var4.d;
                tab tabVar = new tab((axt) oz7Var.d.get(), (s0u) oz7Var.e.get());
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                g0r g0rVar = (g0r) p28Var8.A2.get();
                p28 p28Var9 = oz7Var.b;
                skd skdVar = new skd((hz0) p28Var9.T2.get(), (to6) p28Var9.L2.get(), (io6) p28Var9.M2.get());
                ijc ijcVar = new ijc((byte) 3);
                io6 io6Var3 = (io6) p28Var8.l3.get();
                Resources resources = (Resources) p28Var8.J2.get();
                rkd rkdVar = (rkd) oz7Var.f.get();
                g830 g830Var3 = (g830) oz7Var.i.get();
                io6 io6Var4 = (io6) p28Var9.M2.get();
                IAllTrailsService iAllTrailsService = (IAllTrailsService) p28Var9.T3.get();
                iAllTrailsService.getClass();
                return new b(ti00Var, sfkVar2, tabVar, q0bVar2, gifVar, spuVar, g0rVar, skdVar, ijcVar, io6Var3, resources, rkdVar, g830Var3, new p9b(io6Var4, iAllTrailsService));
            case 5:
                n2e n2eVar = new n2e();
                ir5 ir5Var = new ir5();
                rx7 rx7Var5 = (rx7) obj;
                p28 p28Var10 = rx7Var5.b;
                io6 io6Var5 = (io6) p28Var10.M2.get();
                sb60 sb60Var = (sb60) rx7Var5.d;
                return new r2e(n2eVar, ir5Var, spuVar, io6Var5, e00.g((vo5) sb60Var.c, il9.a((rx7) sb60Var.e), (i710) ((p28) sb60Var.d).k6.get(), (zz5) ((dor) sb60Var.f).get()), (hz0) p28Var10.T2.get());
            case 6:
                ir5 ir5Var2 = new ir5();
                rx7 rx7Var6 = (rx7) obj;
                b350 b350Var = (b350) rx7Var6.d;
                Object obj4 = b350Var.c;
                GuideActivity guideActivity = (GuideActivity) b350Var.d;
                p28 p28Var11 = (p28) b350Var.g;
                hm2 hm2Var2 = (hm2) p28Var11.U2.get();
                sfk sfkVar3 = (sfk) p28Var11.E5.get();
                cgn cgnVar2 = (cgn) p28Var11.Y4.get();
                v1k v1kVar2 = (v1k) p28Var11.s5.get();
                j1k j1kVar2 = (j1k) p28Var11.f5.get();
                xi50 xi50VarF1 = p28Var11.f0();
                hm2Var2.getClass();
                sfkVar3.getClass();
                cgnVar2.getClass();
                v1kVar2.getClass();
                j1kVar2.getClass();
                al5 al5Var2 = new al5();
                zyj zyjVar2 = new zyj(hm2Var2, sfkVar3, cgnVar2, v1kVar2, j1kVar2, al5Var2, null, xi50VarF1);
                guideActivity.getLifecycle().a(new gd6(zyjVar2, al5Var2, (byte) 3));
                jb6 jb6Var = new jb6(zyjVar2.l);
                mlw mlwVar = (mlw) p28Var11.H5.get();
                mlwVar.getClass();
                om9 om9Var2 = new om9(jb6Var, mlwVar);
                Object obj5 = b350Var.c;
                p28 p28Var12 = (p28) b350Var.g;
                pgf pgfVar = (pgf) p28Var12.Q8.get();
                yza yzaVar = (yza) p28Var12.y4.get();
                pdf pdfVar = (pdf) ((dor) b350Var.i).get();
                pgfVar.getClass();
                yzaVar.getClass();
                pdfVar.getClass();
                return new idf(spuVar, ir5Var2, om9Var2, new xme(pgfVar, yzaVar, pdfVar), kzw.e((wku) b350Var.e, (jpi) p28Var12.a6.get(), (hm2) p28Var12.U2.get()), (g0r) rx7Var6.b.A2.get(), new p8b((hz0) p28Var12.T2.get(), (byte) 1));
            case 7:
                rx7 rx7Var7 = (rx7) obj;
                c08 c08Var = (c08) rx7Var7.d;
                opg opgVar = (opg) c08Var.A.get();
                p28 p28Var13 = c08Var.e;
                i550 i550Var = new i550((eha) p28Var13.nd.get(), (yza) p28Var13.y4.get());
                wct wctVar = (wct) c08Var.B.get();
                p28 p28Var14 = c08Var.e;
                vge vgeVar = new vge(p28Var14.L(), p28Var14.c.b);
                dpg dpgVar = (dpg) c08Var.E.get();
                b08 b08Var = (b08) c08Var.F.get();
                ft3 ft3Var = (ft3) c08Var.G.get();
                xi50 xi50Var = new xi50((Object) new zxm(kf60.B(p28Var14.c.b), (io6) p28Var14.M2.get()), (byte) 24);
                Context context3 = p28Var14.c.b;
                zt9 zt9Var = new zt9(ft3Var, xi50Var, new ko40(context3, (ft3) c08Var.G.get(), (io6) p28Var14.M2.get()), (lbg) p28Var14.o7.get(), context3);
                p28 p28Var15 = rx7Var7.b;
                return new uqg(spuVar, opgVar, i550Var, wctVar, vgeVar, dpgVar, b08Var, zt9Var, (tfj) p28Var15.D2.get(), (io6) p28Var15.x8.get(), (ycd) c08Var.H.get());
            case 8:
                kx7 kx7Var2 = (kx7) obj;
                b95 b95Var = (b95) ((qy7) kx7Var2.d).G1.get();
                yy7 yy7Var2 = (yy7) kx7Var2.e;
                knc kncVar = (knc) yy7Var2.f.get();
                t65 t65Var = new t65((imc) yy7Var2.i.get());
                p28 p28Var16 = kx7Var2.b;
                o16 o16Var = (o16) p28Var16.Da.get();
                zz5 zz5Var = (zz5) yy7Var2.j.get();
                tr10 tr10Var = (tr10) p28Var16.Fa.get();
                e26 e26Var2 = new e26((byte) 0);
                cdo cdoVar = (cdo) p28Var16.j6.get();
                p28 p28Var17 = yy7Var2.e;
                return new l85(spuVar, b95Var, kncVar, t65Var, o16Var, zz5Var, tr10Var, e26Var2, cdoVar, new tnt((coc) p28Var17.Ba.get(), new rlc(new slc()), (yza) p28Var17.y4.get()), (i710) p28Var16.k6.get(), e00.g((vo5) yy7Var2.I, il9.a((kx7) yy7Var2.L), (i710) p28Var17.k6.get(), (zz5) yy7Var2.j.get()), il9.a((kx7) yy7Var2.M), (ldj) p28Var16.Ja.get(), (tfj) p28Var16.D2.get(), (ydk) p28Var16.Ka.get());
            case 9:
                e08 e08Var = (e08) obj;
                p28 p28Var18 = e08Var.b;
                ybp ybpVar = (ybp) p28Var18.E7.get();
                ga6 ga6Var = new ga6();
                i51 i51VarP = p28Var18.p();
                xe7 xe7Var = (xe7) e08Var.d;
                p28 p28Var19 = (p28) xe7Var.e;
                n030 n030VarL2 = p28Var19.L();
                o220 o220Var2 = (o220) p28Var19.da.get();
                s9 s9Var2 = (s9) p28Var19.V2.get();
                xyb xybVar4 = (xyb) p28Var19.ea.get();
                xybVar4.getClass();
                xyb xybVar5 = (xyb) p28Var19.ea.get();
                xybVar5.getClass();
                voe voeVar2 = new voe(xybVar4, xybVar5, (slw) p28Var19.K7.get());
                xyb xybVar6 = (xyb) p28Var19.ea.get();
                xybVar6.getClass();
                return new x8p(spuVar, ybpVar, ga6Var, i51VarP, new vxe(n030VarL2, o220Var2, s9Var2, voeVar2, xybVar6, new sx5(), new hw5(), (slw) p28Var19.K7.get(), (tfj) p28Var19.D2.get(), (io6) p28Var19.l3.get()), xe7Var.m(), new vge(xe7Var.n(), new ga6(), (hz0) p28Var19.T2.get()), (yif) p28Var18.y7.get(), (tfj) p28Var18.D2.get(), (s0o) p28Var18.N3.get());
            case 10:
                return new s5t(spuVar, ((vy7) obj).b.T1());
            case 11:
                kx7 kx7Var3 = (kx7) obj;
                p28 p28Var20 = kx7Var3.b;
                io6 io6Var6 = (io6) p28Var20.M2.get();
                q0w q0wVar = (q0w) ((dor) ((pl40) kx7Var3.d).e).get();
                sx7 sx7Var = (sx7) kx7Var3.e;
                x1w x1wVar = (x1w) sx7Var.R.get();
                re1 re1Var = (re1) sx7Var.K.get();
                s9 s9Var3 = (s9) p28Var20.V2.get();
                ed3 ed3Var = (ed3) p28Var20.Dc.get();
                ub20 ub20Var = (ub20) p28Var20.Ec.get();
                ko40 ko40VarI = sx7Var.i();
                ft3 ft3Var2 = (ft3) sx7Var.L.get();
                p28 p28Var21 = sx7Var.d;
                Application applicationB = kf60.B(p28Var21.c.b);
                ub20 ub20Var2 = (ub20) p28Var21.Ec.get();
                ub20Var2.getClass();
                ijc ijcVar2 = new ijc();
                ijcVar2.b = applicationB;
                ijcVar2.c = ub20Var2;
                return new p1w(spuVar, io6Var6, q0wVar, x1wVar, re1Var, s9Var3, ed3Var, ub20Var, ko40VarI, ft3Var2, ijcVar2, new skd(kf60.B(p28Var21.c.b), (s9) p28Var21.V2.get(), new hys((jpv) p28Var21.Fc.get(), (yza) p28Var21.y4.get(), (ofy) p28Var21.c3.get())), (i1t) sx7Var.M.get(), (twk) sx7Var.N.get(), (ofy) p28Var20.c3.get(), new w2h((qle) p28Var21.b6.get()), (qle) p28Var20.b6.get(), new pl40(new xi50((Object) new zxm(kf60.B(p28Var21.c.b), (io6) p28Var21.M2.get()), (byte) 24), new ko40(p28Var21.c.b, (ft3) sx7Var.L.get(), (io6) p28Var21.M2.get()), sx7Var.i(), (byte) 28), new xi50((Object) new zxm(kf60.B(p28Var21.c.b), (io6) p28Var21.M2.get()), (byte) 24), new xi50((Object) p28Var20.I1(), (byte) 22), (n4i) sx7Var.O.get(), new dz2((j6b) p28Var21.r3.get(), (byte) 5));
            case 12:
                kx7 kx7Var4 = (kx7) obj;
                m28 m28Var = (m28) kx7Var4.e;
                knc kncVar2 = (knc) m28Var.n.get();
                p28 p28Var22 = m28Var.h;
                coc cocVar = (coc) p28Var22.Ba.get();
                cdr cdrVar = new cdr((coc) p28Var22.Ba.get(), new rlc(new slc()), (yza) p28Var22.y4.get());
                hm2 hm2VarK = p28Var22.k();
                q0b q0bVar3 = tvu.a;
                cn3.D(q0bVar3);
                ov9 ov9Var = new ov9(cocVar, cdrVar, hm2VarK, q0bVar3, new rlc(new slc()), (to6) p28Var22.L2.get(), new tab((haj) p28Var22.V6.get(), (egd) p28Var22.h9.get()));
                p28 p28Var23 = m28Var.h;
                tnt tntVar = new tnt((coc) p28Var23.Ba.get(), new rlc(new slc()), (yza) p28Var23.y4.get());
                p28 p28Var24 = kx7Var4.b;
                return new oew(kncVar2, ov9Var, tntVar, (hm2) p28Var24.k3.get(), e00.g(m28Var.b, il9.a(m28Var.l), (i710) p28Var23.k6.get(), (zz5) m28Var.m.get()), (u8h) p28Var24.p4.get(), spuVar);
            case 13:
                kx7 kx7Var5 = (kx7) obj;
                b95 b95Var2 = (b95) ((q18) kx7Var5.d).O1.get();
                sx7 sx7Var2 = (sx7) kx7Var5.e;
                knc kncVar3 = (knc) sx7Var2.e.get();
                t65 t65Var2 = new t65((imc) sx7Var2.h.get());
                p28 p28Var25 = kx7Var5.b;
                o16 o16Var2 = (o16) p28Var25.Da.get();
                zz5 zz5Var2 = (zz5) sx7Var2.i.get();
                tr10 tr10Var2 = (tr10) p28Var25.Fa.get();
                e26 e26Var3 = new e26((byte) 0);
                cdo cdoVar2 = (cdo) p28Var25.j6.get();
                p28 p28Var26 = sx7Var2.d;
                return new l85(spuVar, b95Var2, kncVar3, t65Var2, o16Var2, zz5Var2, tr10Var2, e26Var3, cdoVar2, new tnt((coc) p28Var26.Ba.get(), new rlc(new slc()), (yza) p28Var26.y4.get()), (i710) p28Var25.k6.get(), e00.g((vo5) sx7Var2.F, il9.a((kx7) sx7Var2.I), (i710) p28Var26.k6.get(), (zz5) sx7Var2.i.get()), il9.a((kx7) sx7Var2.J), (ldj) p28Var25.Ja.get(), (tfj) p28Var25.D2.get(), (ydk) p28Var25.Ka.get());
            case 14:
                kmu kmuVar = new kmu((byte) 8);
                kx7 kx7Var6 = (kx7) obj;
                d18 d18Var = (d18) kx7Var6.e;
                zye zyeVar = (zye) d18Var.x.get();
                qwe qweVar = (qwe) d18Var.y.get();
                p28 p28Var27 = kx7Var6.b;
                s0o s0oVar2 = (s0o) p28Var27.N3.get();
                n030 n030VarL3 = p28Var27.L();
                pdg pdgVar = (pdg) d18Var.z.get();
                b820 b820Var = (b820) d18Var.A.get();
                p28 p28Var28 = d18Var.d;
                return new v820(spuVar, kmuVar, zyeVar, qweVar, s0oVar2, n030VarL3, pdgVar, b820Var, new kx50(p28Var28.h0(), b2), (j4d) p28Var27.N2.get(), (hz0) p28Var27.T2.get(), (w1h) d18Var.B.get(), new aa9((hz0) p28Var28.T2.get(), (byte) 1));
            case 15:
                return new a(new kw5(), new pw5(), (s0o) ((k28) obj).b.N3.get(), spuVar);
            case 16:
                return new a(new kw5(), new pw5(), (s0o) ((k28) obj).b.N3.get(), spuVar);
            case 17:
                hy5 hy5Var = new hy5();
                k28 k28Var = (k28) obj;
                vx5 vx5Var = new vx5();
                p28 p28Var29 = k28Var.b;
                cdo cdoVar3 = (cdo) p28Var29.j6.get();
                dl dlVar = (dl) k28Var.d;
                zz5 zz5Var3 = (zz5) ((dor) dlVar.i).get();
                p28 p28Var30 = (p28) dlVar.d;
                return new fy5(hy5Var, vx5Var, cdoVar3, zz5Var3, new ko40(p28Var30.c.b, (s9) p28Var30.V2.get(), (io6) p28Var30.M2.get()), (o16) p28Var29.Da.get(), (s0o) p28Var29.N3.get(), spuVar, (hm2) p28Var29.k3.get(), (i710) p28Var29.k6.get());
            case 18:
                hy5 hy5Var2 = new hy5();
                k28 k28Var2 = (k28) obj;
                vx5 vx5Var2 = new vx5();
                p28 p28Var31 = k28Var2.b;
                cdo cdoVar4 = (cdo) p28Var31.j6.get();
                dl dlVar2 = (dl) k28Var2.d;
                zz5 zz5Var4 = (zz5) ((dor) dlVar2.i).get();
                p28 p28Var32 = (p28) dlVar2.d;
                return new fy5(hy5Var2, vx5Var2, cdoVar4, zz5Var4, new ko40(p28Var32.c.b, (s9) p28Var32.V2.get(), (io6) p28Var32.M2.get()), (o16) p28Var31.Da.get(), (s0o) p28Var31.N3.get(), spuVar, (hm2) p28Var31.k3.get(), (i710) p28Var31.k6.get());
            default:
                return (la5) obj;
        }
    }
}
