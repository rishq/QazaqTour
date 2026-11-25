package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zv6 implements zhe {
    public static final zv6 a;
    private static final emv descriptor;

    static {
        zv6 zv6Var = new zv6();
        a = zv6Var;
        qjq qjqVar = new qjq("com.qazaqtour.report.conditions.data.network.CreatedGroundReportResponse", zv6Var, 7);
        qjqVar.k("id", false);
        qjqVar.k("latitude", false);
        qjqVar.k("longitude", false);
        qjqVar.k("atAttributeUid", false);
        qjqVar.k("reportedAt", false);
        qjqVar.k("atMapId", true);
        qjqVar.k("trailId", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ojj ojjVar = ojj.a;
        egh eghVarV = cn3.V(ojjVar);
        egh eghVarV2 = cn3.V(ojjVar);
        ql9 ql9Var = ql9.a;
        gdx gdxVar = gdx.a;
        return new egh[]{ojjVar, ql9Var, ql9Var, gdxVar, gdxVar, eghVarV, eghVarV2};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Long l;
        int i;
        Long l2;
        String str;
        long j;
        double d;
        double d2;
        String str2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i2 = 6;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            double dS = ut3Var.s();
            double dS2 = ut3Var.s();
            String strB = ut3Var.B();
            String strB2 = ut3Var.B();
            ojj ojjVar = ojj.a;
            Long l3 = (Long) ut3Var.l(emvVar, 5, ojjVar);
            l = (Long) ut3Var.l(emvVar, 6, ojjVar);
            i = 127;
            l2 = l3;
            j = jO;
            d = dS;
            d2 = dS2;
            str = strB;
            str2 = strB2;
        } else {
            boolean z = true;
            long jR = 0;
            double dG = 0.0d;
            double dG2 = 0.0d;
            Long l4 = null;
            Long l5 = null;
            String strJ = null;
            String strJ2 = null;
            int i3 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        jR = zk5VarB.r(emvVar, 0);
                        i3 |= 1;
                        break;
                    case 1:
                        dG = zk5VarB.G(emvVar, 1);
                        i3 |= 2;
                        break;
                    case 2:
                        dG2 = zk5VarB.G(emvVar, 2);
                        i3 |= 4;
                        break;
                    case 3:
                        strJ = zk5VarB.j(emvVar, 3);
                        i3 |= 8;
                        break;
                    case 4:
                        strJ2 = zk5VarB.j(emvVar, 4);
                        i3 |= 16;
                        break;
                    case 5:
                        l5 = (Long) zk5VarB.l(emvVar, 5, ojj.a);
                        i3 |= 32;
                        continue;
                    case 6:
                        l4 = (Long) zk5VarB.l(emvVar, i2, ojj.a);
                        i3 |= 64;
                        continue;
                    default:
                        lr6.g(iY);
                        return null;
                }
                i2 = 6;
            }
            l = l4;
            i = i3;
            l2 = l5;
            str = strJ;
            j = jR;
            d = dG;
            d2 = dG2;
            str2 = strJ2;
        }
        zk5VarB.a(emvVar);
        return new bw6(i, j, d, d2, str, str2, l2, l);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        bw6 bw6Var = (bw6) obj;
        bw6Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        long j = bw6Var.a;
        Long l = bw6Var.g;
        Long l2 = bw6Var.f;
        bl5VarB.g(emvVar, 0, j);
        bl5VarB.l(emvVar, 1, bw6Var.b);
        bl5VarB.l(emvVar, 2, bw6Var.c);
        bl5VarB.p(emvVar, 3, bw6Var.d);
        bl5VarB.p(emvVar, 4, bw6Var.e);
        if (bl5VarB.e(emvVar) || l2 != null) {
            bl5VarB.q(emvVar, 5, ojj.a, l2);
        }
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 6, ojj.a, l);
        }
        bl5VarB.a(emvVar);
    }
}
