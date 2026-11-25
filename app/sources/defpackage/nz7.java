package defpackage;

import android.content.res.Resources;
import com.alltrails.alltrails.apiclient.IAllTrailsService;
import com.alltrails.alltrails.ui.trail.flyovers.ui.b;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nz7 implements y62 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx7 b;

    public /* synthetic */ nz7(rx7 rx7Var, byte b) {
        this.a = b;
        this.b = rx7Var;
    }

    @Override // defpackage.y62
    public final bl20 a(spu spuVar) {
        byte b = this.a;
        rx7 rx7Var = this.b;
        switch (b) {
            case 0:
                cv5 cv5Var = new cv5();
                p28 p28Var = rx7Var.b;
                sb60 sb60VarL0 = p28Var.l0();
                hz0 hz0Var = (hz0) p28Var.T2.get();
                ey7 ey7Var = (ey7) rx7Var.d;
                ey7Var.getClass();
                return new nrt(cv5Var, sb60VarL0, hz0Var, new qq2((ozq) ((p28) ey7Var.c).u3.get()), (tfj) p28Var.D2.get(), new mr5(), new us5((byte) 29, false), (nxe) p28Var.w9.get(), (roe) ((dor) ey7Var.d).get(), spuVar);
            case 1:
                p28 p28Var2 = rx7Var.b;
                rle rleVar = (rle) p28Var2.E5.get();
                fn3 fn3VarI2 = p28Var2.i2();
                ey7 ey7Var2 = (ey7) rx7Var.d;
                ey7Var2.getClass();
                p28 p28Var3 = (p28) ey7Var2.c;
                return new a8q(spuVar, rleVar, fn3VarI2, new qq2((ozq) p28Var3.u3.get()), new ijc(new anc((rle) p28Var3.E5.get(), (tfj) p28Var3.D2.get()), (ofy) p28Var3.c3.get()), (tfj) p28Var2.D2.get(), new gn3(p28Var3.c.b), new us5((byte) 25, false), (io6) p28Var2.M2.get(), new ihm((ofy) p28Var3.c3.get(), (byte) 1), new gwe(p28Var3.O1(), p28Var3.N1(), (ofy) p28Var3.c3.get()), p28Var2.O1(), p28Var2.N1(), new x66((hgc) p28Var3.r3.get(), (byte) 5), (jo4) ((dor) ey7Var2.f).get());
            case 2:
                p28 p28Var4 = rx7Var.b;
                return new myr(spuVar, p28Var4.l0(), new ir5(), (nxe) p28Var4.w9.get(), (io6) p28Var4.M2.get());
            case 3:
                p28 p28Var5 = rx7Var.b;
                return new hb30(spuVar, p28Var5.l0(), new kdw((byte) 8), (io6) p28Var5.M2.get());
            case 4:
                return new s5t(spuVar, rx7Var.b.T1());
            default:
                p28 p28Var6 = rx7Var.b;
                ti00 ti00Var = (ti00) p28Var6.r5.get();
                sfk sfkVar = (sfk) p28Var6.E5.get();
                ey7 ey7Var3 = (ey7) rx7Var.d;
                tab tabVar = new tab((axt) ((dor) ey7Var3.k).get(), (s0u) ((dor) ey7Var3.l).get());
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                g0r g0rVar = (g0r) p28Var6.A2.get();
                p28 p28Var7 = (p28) ey7Var3.c;
                skd skdVar = new skd((hz0) p28Var7.T2.get(), (to6) p28Var7.L2.get(), (io6) p28Var7.M2.get());
                ijc ijcVar = new ijc((byte) 3);
                io6 io6Var = (io6) p28Var6.l3.get();
                Resources resources = (Resources) p28Var6.J2.get();
                rkd rkdVar = (rkd) ((dor) ey7Var3.m).get();
                g830 g830Var = (g830) ((dor) ey7Var3.q).get();
                io6 io6Var2 = (io6) p28Var7.M2.get();
                IAllTrailsService iAllTrailsService = (IAllTrailsService) p28Var7.T3.get();
                iAllTrailsService.getClass();
                return new b(ti00Var, sfkVar, tabVar, q0bVar, gifVar, spuVar, g0rVar, skdVar, ijcVar, io6Var, resources, rkdVar, g830Var, new p9b(io6Var2, iAllTrailsService));
        }
    }
}
