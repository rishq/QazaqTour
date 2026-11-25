package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cau implements zhe {
    public static final cau a;
    private static final emv descriptor;

    static {
        cau cauVar = new cau();
        a = cauVar;
        qjq qjqVar = new qjq("com.qazaqtour.byot.data.model.response.RoutingMetadataResponseApiModel.Metadata", cauVar, 6);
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
        egh eghVarV = cn3.V(dau.a);
        ql9 ql9Var = ql9.a;
        return new egh[]{ql9Var, ql9Var, ql9Var, ql9Var, ql9Var, eghVarV};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        fau fauVar;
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
            fauVar = (fau) ut3Var.l(emvVar, 5, dau.a);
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
            fau fauVar2 = null;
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
                        fauVar2 = (fau) zk5VarB.l(emvVar, i2, dau.a);
                        i3 |= 32;
                        continue;
                    default:
                        lr6.g(iY);
                        return null;
                }
                i2 = 5;
            }
            fauVar = fauVar2;
            i = i3;
            d = dG;
            d2 = dG2;
            d3 = dG3;
            d4 = dG4;
            d5 = dG5;
        }
        zk5VarB.a(emvVar);
        return new hau(i, d, d2, d3, d4, d5, fauVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        hau hauVar = (hau) obj;
        hauVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        double d = hauVar.a;
        fau fauVar = hauVar.f;
        bl5VarB.l(emvVar, 0, d);
        bl5VarB.l(emvVar, 1, hauVar.b);
        bl5VarB.l(emvVar, 2, hauVar.c);
        bl5VarB.l(emvVar, 3, hauVar.d);
        bl5VarB.l(emvVar, 4, hauVar.e);
        if (bl5VarB.e(emvVar) || fauVar != null) {
            bl5VarB.q(emvVar, 5, dau.a, fauVar);
        }
        bl5VarB.a(emvVar);
    }
}
