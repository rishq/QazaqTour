package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class sgz implements zhe {
    public static final sgz a;
    private static final emv descriptor;

    static {
        sgz sgzVar = new sgz();
        a = sgzVar;
        qjq qjqVar = new qjq("com.qazaqtour.navigator.usecase.TrailBoundingBox", sgzVar, 4);
        qjqVar.k("northLatitude", false);
        qjqVar.k("southLatitude", false);
        qjqVar.k("eastLongitude", false);
        qjqVar.k("westLongitude", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ql9 ql9Var = ql9.a;
        return new egh[]{ql9Var, ql9Var, ql9Var, ql9Var};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int i;
        double d;
        double dS;
        double dS2;
        double dS3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            double dS4 = ut3Var.s();
            i = 15;
            d = dS4;
            dS = ut3Var.s();
            dS2 = ut3Var.s();
            dS3 = ut3Var.s();
        } else {
            boolean z = true;
            double dG = 0.0d;
            double dG2 = 0.0d;
            double dG3 = 0.0d;
            int i2 = 0;
            double dG4 = 0.0d;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    dG4 = zk5VarB.G(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    dG = zk5VarB.G(emvVar, 1);
                    i2 |= 2;
                } else if (iY == 2) {
                    dG2 = zk5VarB.G(emvVar, 2);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    dG3 = zk5VarB.G(emvVar, 3);
                    i2 |= 8;
                }
            }
            i = i2;
            d = dG4;
            dS = dG;
            dS2 = dG2;
            dS3 = dG3;
        }
        zk5VarB.a(emvVar);
        return new ugz(i, d, dS, dS2, dS3);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ugz ugzVar = (ugz) obj;
        ugzVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.l(emvVar, 0, ugzVar.a);
        bl5VarB.l(emvVar, 1, ugzVar.b);
        bl5VarB.l(emvVar, 2, ugzVar.c);
        bl5VarB.l(emvVar, 3, ugzVar.d);
        bl5VarB.a(emvVar);
    }
}
