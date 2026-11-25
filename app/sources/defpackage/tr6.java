package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class tr6 implements zhe {
    public static final tr6 a;
    private static final emv descriptor;

    static {
        tr6 tr6Var = new tr6();
        a = tr6Var;
        qjq qjqVar = new qjq("com.alltrails.report.conditions.data.network.CreateGroundReportRequest", tr6Var, 5);
        qjqVar.k("latitude", false);
        qjqVar.k("longitude", false);
        qjqVar.k("atAttributeUid", false);
        qjqVar.k("reportedAt", true);
        qjqVar.k("atMapId", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        egh eghVarV = cn3.V(gdxVar);
        egh eghVarV2 = cn3.V(ojj.a);
        ql9 ql9Var = ql9.a;
        return new egh[]{ql9Var, ql9Var, gdxVar, eghVarV, eghVarV2};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Long l;
        String str;
        int i;
        double d;
        double d2;
        String str2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            double dS = ut3Var.s();
            double dS2 = ut3Var.s();
            String strB = ut3Var.B();
            String str3 = (String) ut3Var.l(emvVar, 3, gdx.a);
            l = (Long) ut3Var.l(emvVar, 4, ojj.a);
            str = str3;
            i = 31;
            d = dS;
            d2 = dS2;
            str2 = strB;
        } else {
            boolean z = true;
            double dG = 0.0d;
            double dG2 = 0.0d;
            Long l2 = null;
            String str4 = null;
            int i2 = 0;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    dG = zk5VarB.G(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    dG2 = zk5VarB.G(emvVar, 1);
                    i2 |= 2;
                } else if (iY == 2) {
                    strJ = zk5VarB.j(emvVar, 2);
                    i2 |= 4;
                } else if (iY == 3) {
                    str4 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                    i2 |= 8;
                } else {
                    if (iY != 4) {
                        lr6.g(iY);
                        return null;
                    }
                    l2 = (Long) zk5VarB.l(emvVar, 4, ojj.a);
                    i2 |= 16;
                }
            }
            l = l2;
            str = str4;
            i = i2;
            d = dG;
            d2 = dG2;
            str2 = strJ;
        }
        zk5VarB.a(emvVar);
        return new vr6(i, d, d2, str2, str, l);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        vr6 vr6Var = (vr6) obj;
        vr6Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        double d = vr6Var.a;
        Long l = vr6Var.e;
        String str = vr6Var.d;
        bl5VarB.l(emvVar, 0, d);
        bl5VarB.l(emvVar, 1, vr6Var.b);
        bl5VarB.p(emvVar, 2, vr6Var.c);
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 4, ojj.a, l);
        }
        bl5VarB.a(emvVar);
    }
}
