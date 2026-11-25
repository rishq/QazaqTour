package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zw20 implements zhe {
    public static final zw20 a;
    private static final emv descriptor;

    static {
        zw20 zw20Var = new zw20();
        a = zw20Var;
        qjq qjqVar = new qjq("com.qazaqtour.infra.wear.schema.WearSchemaTrackRecorderGeoStats", zw20Var, 7);
        qjqVar.k("distanceTotal", false);
        qjqVar.k("timeTotal", false);
        qjqVar.k("timeMoving", false);
        qjqVar.k("speedAverage", false);
        qjqVar.k("speedMax", false);
        qjqVar.k("elevationGain", false);
        qjqVar.k("elevationLoss", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ql9 ql9Var = ql9.a;
        return new egh[]{ql9Var, ql9Var, ql9Var, ql9Var, ql9Var, ql9Var, ql9Var};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int i;
        double d;
        double d2;
        double d3;
        double d4;
        double dS;
        double dS2;
        double dS3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            double dS4 = ut3Var.s();
            double dS5 = ut3Var.s();
            double dS6 = ut3Var.s();
            double dS7 = ut3Var.s();
            i = 127;
            d = dS4;
            d2 = dS5;
            d3 = dS6;
            d4 = dS7;
            dS = ut3Var.s();
            dS2 = ut3Var.s();
            dS3 = ut3Var.s();
        } else {
            boolean z = true;
            double dG = 0.0d;
            double dG2 = 0.0d;
            double dG3 = 0.0d;
            double dG4 = 0.0d;
            double dG5 = 0.0d;
            double dG6 = 0.0d;
            double dG7 = 0.0d;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        dG7 = zk5VarB.G(emvVar, 0);
                        i2 |= 1;
                        break;
                    case 1:
                        dG = zk5VarB.G(emvVar, 1);
                        i2 |= 2;
                        break;
                    case 2:
                        dG2 = zk5VarB.G(emvVar, 2);
                        i2 |= 4;
                        break;
                    case 3:
                        dG3 = zk5VarB.G(emvVar, 3);
                        i2 |= 8;
                        break;
                    case 4:
                        dG4 = zk5VarB.G(emvVar, 4);
                        i2 |= 16;
                        break;
                    case 5:
                        dG5 = zk5VarB.G(emvVar, 5);
                        i2 |= 32;
                        break;
                    case 6:
                        dG6 = zk5VarB.G(emvVar, 6);
                        i2 |= 64;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            i = i2;
            d = dG7;
            d2 = dG;
            d3 = dG2;
            d4 = dG3;
            dS = dG4;
            dS2 = dG5;
            dS3 = dG6;
        }
        zk5VarB.a(emvVar);
        return new bx20(i, d, d2, d3, d4, dS, dS2, dS3);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        bx20 bx20Var = (bx20) obj;
        bx20Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.l(emvVar, 0, bx20Var.a);
        bl5VarB.l(emvVar, 1, bx20Var.b);
        bl5VarB.l(emvVar, 2, bx20Var.c);
        bl5VarB.l(emvVar, 3, bx20Var.d);
        bl5VarB.l(emvVar, 4, bx20Var.e);
        bl5VarB.l(emvVar, 5, bx20Var.f);
        bl5VarB.l(emvVar, 6, bx20Var.g);
        bl5VarB.a(emvVar);
    }
}
