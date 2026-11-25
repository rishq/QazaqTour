package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vcu implements zhe {
    public static final vcu a;
    private static final emv descriptor;

    static {
        vcu vcuVar = new vcu();
        a = vcuVar;
        qjq qjqVar = new qjq("com.qazaqtour.byot.data.model.response.RoutingTakeMeThereResponseApiModel.Metadata", vcuVar, 6);
        qjqVar.k("elevationGain", false);
        qjqVar.k("elevationLoss", false);
        qjqVar.k("elevationMin", false);
        qjqVar.k("elevationMax", false);
        qjqVar.k("length", false);
        qjqVar.k("averageTimeToComplete", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        egh eghVarV = cn3.V(wcu.a);
        ql9 ql9Var = ql9.a;
        return new egh[]{ql9Var, ql9Var, ql9Var, ql9Var, ql9Var, eghVarV};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        ycu ycuVar;
        int i;
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i2 = 5;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            double dS = ut3Var.s();
            double dS2 = ut3Var.s();
            double dS3 = ut3Var.s();
            double dS4 = ut3Var.s();
            double dS5 = ut3Var.s();
            ycuVar = (ycu) ut3Var.l(emvVar, 5, wcu.a);
            i = 63;
            d = dS;
            d2 = dS2;
            d3 = dS3;
            d4 = dS4;
            d5 = dS5;
        } else {
            boolean z = true;
            double dG = 0.0d;
            double dG2 = 0.0d;
            double dG3 = 0.0d;
            double dG4 = 0.0d;
            double dG5 = 0.0d;
            ycu ycuVar2 = null;
            int i3 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        dG = zk5VarB.G(emvVar, 0);
                        i3 |= 1;
                        break;
                    case 1:
                        dG2 = zk5VarB.G(emvVar, 1);
                        i3 |= 2;
                        break;
                    case 2:
                        dG3 = zk5VarB.G(emvVar, 2);
                        i3 |= 4;
                        break;
                    case 3:
                        dG4 = zk5VarB.G(emvVar, 3);
                        i3 |= 8;
                        break;
                    case 4:
                        dG5 = zk5VarB.G(emvVar, 4);
                        i3 |= 16;
                        break;
                    case 5:
                        ycuVar2 = (ycu) zk5VarB.l(emvVar, i2, wcu.a);
                        i3 |= 32;
                        continue;
                    default:
                        lr6.g(iY);
                        return null;
                }
                i2 = 5;
            }
            ycuVar = ycuVar2;
            i = i3;
            d = dG;
            d2 = dG2;
            d3 = dG3;
            d4 = dG4;
            d5 = dG5;
        }
        zk5VarB.a(emvVar);
        return new adu(i, d, d2, d3, d4, d5, ycuVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        adu aduVar = (adu) obj;
        aduVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        double d = aduVar.a;
        ycu ycuVar = aduVar.f;
        bl5VarB.l(emvVar, 0, d);
        bl5VarB.l(emvVar, 1, aduVar.b);
        bl5VarB.l(emvVar, 2, aduVar.c);
        bl5VarB.l(emvVar, 3, aduVar.d);
        bl5VarB.l(emvVar, 4, aduVar.e);
        if (bl5VarB.e(emvVar) || ycuVar != null) {
            bl5VarB.q(emvVar, 5, wcu.a, ycuVar);
        }
        bl5VarB.a(emvVar);
    }
}
