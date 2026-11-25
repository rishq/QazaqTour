package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class w28 implements y62 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kx7 b;

    public /* synthetic */ w28(kx7 kx7Var, byte b) {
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
                xz7 xz7Var = (xz7) kx7Var.e;
                xz7Var.getClass();
                return new nrt(cv5Var, sb60VarL0, hz0Var, new qq2((ozq) xz7Var.c.u3.get()), (tfj) p28Var.D2.get(), new mr5(), new us5((byte) 29, false), (nxe) p28Var.w9.get(), (roe) xz7Var.k.get(), spuVar);
            case 1:
                p28 p28Var2 = kx7Var.b;
                rle rleVar = (rle) p28Var2.E5.get();
                fn3 fn3VarI2 = p28Var2.i2();
                xz7 xz7Var2 = (xz7) kx7Var.e;
                xz7Var2.getClass();
                p28 p28Var3 = xz7Var2.c;
                return new a8q(spuVar, rleVar, fn3VarI2, new qq2((ozq) p28Var3.u3.get()), new ijc(new anc((rle) p28Var3.E5.get(), (tfj) p28Var3.D2.get()), (ofy) p28Var3.c3.get()), (tfj) p28Var2.D2.get(), new gn3(p28Var3.c.b), new us5((byte) 25, false), (io6) p28Var2.M2.get(), new ihm((ofy) p28Var3.c3.get(), (byte) 1), new gwe(p28Var3.O1(), p28Var3.N1(), (ofy) p28Var3.c3.get()), p28Var2.O1(), p28Var2.N1(), new x66((hgc) p28Var3.r3.get(), (byte) 5), (jo4) xz7Var2.m.get());
            case 2:
                p28 p28Var4 = kx7Var.b;
                return new myr(spuVar, p28Var4.l0(), new ir5(), (nxe) p28Var4.w9.get(), (io6) p28Var4.M2.get());
            case 3:
                p28 p28Var5 = kx7Var.b;
                return new hb30(spuVar, p28Var5.l0(), new kdw((byte) 8), (io6) p28Var5.M2.get());
            case 4:
                return new s5t(spuVar, kx7Var.b.T1());
            case 5:
                xz7 xz7Var3 = (xz7) kx7Var.e;
                qbe qbeVar = (qbe) xz7Var3.i.get();
                Object obj = xz7Var3.w;
                g8e g8eVar = (g8e) xz7Var3.r.get();
                kae kaeVar = (kae) xz7Var3.s.get();
                l9e l9eVar = (l9e) ((tx7) xz7Var3.x).j.get();
                sqf sqfVar = (sqf) xz7Var3.u.get();
                p28 p28Var6 = xz7Var3.c;
                ofy ofyVar = (ofy) p28Var6.c3.get();
                l9eVar.getClass();
                sqfVar.getClass();
                ofyVar.getClass();
                tuc tucVar = new tuc(l9eVar, sqfVar, ofyVar);
                xme xmeVarD = xz7Var3.d();
                g8eVar.getClass();
                kaeVar.getClass();
                jae jaeVar = new jae(g8eVar, kaeVar, tucVar, xmeVarD);
                tx7 tx7Var = (tx7) kx7Var.d;
                lce lceVar = (lce) tx7Var.g.get();
                nbe nbeVar = (nbe) tx7Var.k.get();
                p28 p28Var7 = kx7Var.b;
                return new b900(spuVar, qbeVar, jaeVar, lceVar, nbeVar, (ofy) p28Var7.c3.get(), new xs4((ebe) p28Var6.g3.get(), (io6) p28Var6.M2.get(), (c800) xz7Var3.B.get(), (z8w) xz7Var3.C.get(), (ofy) p28Var6.c3.get()), (r700) xz7Var3.E.get(), (yif) p28Var7.y7.get(), (io6) p28Var7.l3.get(), (l18) xz7Var3.F.get());
            default:
                xz7 xz7Var4 = (xz7) kx7Var.e;
                qbe qbeVar2 = (qbe) xz7Var4.i.get();
                x8z x8zVar = (x8z) xz7Var4.h.get();
                a8z a8zVar = (a8z) xz7Var4.g.get();
                m8z m8zVar = (m8z) xz7Var4.j.get();
                p28 p28Var8 = kx7Var.b;
                return new j9z(qbeVar2, x8zVar, a8zVar, m8zVar, (ofy) p28Var8.c3.get(), (yif) p28Var8.y7.get(), (lce) ((tx7) kx7Var.d).g.get(), spuVar, (kpe) p28Var8.kc.get());
        }
    }
}
