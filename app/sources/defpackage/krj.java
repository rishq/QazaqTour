package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class krj implements zhe {
    public static final krj a;
    private static final emv descriptor;

    static {
        krj krjVar = new krj();
        a = krjVar;
        qjq qjqVar = new qjq("com.alltrails.alltrails.ui.map.util.preferences.MapCameraStatePreferenceDelegate.CameraStateData", krjVar, 5);
        qjqVar.k("latitude", false);
        qjqVar.k("longitude", false);
        qjqVar.k("zoom", false);
        qjqVar.k("bearing", false);
        qjqVar.k("pitch", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ql9 ql9Var = ql9.a;
        return new egh[]{ql9Var, ql9Var, ql9Var, ql9Var, ql9Var};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int i;
        double d;
        double d2;
        double dS;
        double dS2;
        double dS3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            double dS4 = ut3Var.s();
            double dS5 = ut3Var.s();
            i = 31;
            d = dS4;
            d2 = dS5;
            dS = ut3Var.s();
            dS2 = ut3Var.s();
            dS3 = ut3Var.s();
        } else {
            double dG = 0.0d;
            double dG2 = 0.0d;
            double dG3 = 0.0d;
            double dG4 = 0.0d;
            boolean z = true;
            double dG5 = 0.0d;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    dG5 = zk5VarB.G(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    dG = zk5VarB.G(emvVar, 1);
                    i2 |= 2;
                } else if (iY == 2) {
                    dG2 = zk5VarB.G(emvVar, 2);
                    i2 |= 4;
                } else if (iY == 3) {
                    dG3 = zk5VarB.G(emvVar, 3);
                    i2 |= 8;
                } else {
                    if (iY != 4) {
                        lr6.g(iY);
                        return null;
                    }
                    dG4 = zk5VarB.G(emvVar, 4);
                    i2 |= 16;
                }
            }
            i = i2;
            d = dG5;
            d2 = dG;
            dS = dG2;
            dS2 = dG3;
            dS3 = dG4;
        }
        zk5VarB.a(emvVar);
        return new mrj(i, d, d2, dS, dS2, dS3);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        mrj mrjVar = (mrj) obj;
        mrjVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.l(emvVar, 0, mrjVar.a);
        bl5VarB.l(emvVar, 1, mrjVar.b);
        bl5VarB.l(emvVar, 2, mrjVar.c);
        bl5VarB.l(emvVar, 3, mrjVar.d);
        bl5VarB.l(emvVar, 4, mrjVar.e);
        bl5VarB.a(emvVar);
    }
}
