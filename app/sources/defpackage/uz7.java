package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uz7 implements y62 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kx7 b;

    public /* synthetic */ uz7(kx7 kx7Var, byte b) {
        this.a = b;
        this.b = kx7Var;
    }

    @Override // defpackage.y62
    public final bl20 a(spu spuVar) {
        byte b = this.a;
        kx7 kx7Var = this.b;
        switch (b) {
            case 0:
                cv5 cv5Var = new cv5();
                p28 p28Var = kx7Var.b;
                sb60 sb60VarL0 = p28Var.l0();
                hz0 hz0Var = (hz0) p28Var.T2.get();
                wz7 wz7Var = (wz7) kx7Var.d;
                wz7Var.getClass();
                return new nrt(cv5Var, sb60VarL0, hz0Var, new qq2((ozq) wz7Var.a.u3.get()), (tfj) p28Var.D2.get(), new mr5(), new us5((byte) 29, false), (nxe) p28Var.w9.get(), (roe) wz7Var.I.get(), spuVar);
            case 1:
                p28 p28Var2 = kx7Var.b;
                rle rleVar = (rle) p28Var2.E5.get();
                fn3 fn3VarI2 = p28Var2.i2();
                wz7 wz7Var2 = (wz7) kx7Var.d;
                wz7Var2.getClass();
                p28 p28Var3 = wz7Var2.a;
                return new a8q(spuVar, rleVar, fn3VarI2, new qq2((ozq) p28Var3.u3.get()), new ijc(new anc((rle) p28Var3.E5.get(), (tfj) p28Var3.D2.get()), (ofy) p28Var3.c3.get()), (tfj) p28Var2.D2.get(), new gn3(p28Var3.c.b), new us5((byte) 25, false), (io6) p28Var2.M2.get(), new ihm((ofy) p28Var3.c3.get(), (byte) 1), new gwe(p28Var3.O1(), p28Var3.N1(), (ofy) p28Var3.c3.get()), p28Var2.O1(), p28Var2.N1(), new x66((hgc) p28Var3.r3.get(), (byte) 5), (jo4) wz7Var2.K.get());
            case 2:
                p28 p28Var4 = kx7Var.b;
                return new myr(spuVar, p28Var4.l0(), new ir5(), (nxe) p28Var4.w9.get(), (io6) p28Var4.M2.get());
            case 3:
                p28 p28Var5 = kx7Var.b;
                return new hb30(spuVar, p28Var5.l0(), new kdw((byte) 8), (io6) p28Var5.M2.get());
            default:
                return new s5t(spuVar, kx7Var.b.T1());
        }
    }
}
