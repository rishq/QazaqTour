package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h8j implements zhe {
    public static final h8j a;
    private static final emv descriptor;

    static {
        h8j h8jVar = new h8j();
        a = h8jVar;
        qjq qjqVar = new qjq("qazaqtour.kmp.model.location.Location", h8jVar, 3);
        qjqVar.k("latitude", false);
        qjqVar.k("longitude", false);
        qjqVar.k("elevation", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ql9 ql9Var = ql9.a;
        return new egh[]{ql9Var, ql9Var, ql9Var};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int i;
        double dS;
        double dS2;
        double dS3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            i = 7;
            dS = ut3Var.s();
            dS2 = ut3Var.s();
            dS3 = ut3Var.s();
        } else {
            boolean z = true;
            double dG = 0.0d;
            double dG2 = 0.0d;
            int i2 = 0;
            double dG3 = 0.0d;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    dG3 = zk5VarB.G(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    dG = zk5VarB.G(emvVar, 1);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    dG2 = zk5VarB.G(emvVar, 2);
                    i2 |= 4;
                }
            }
            i = i2;
            dS = dG3;
            dS2 = dG;
            dS3 = dG2;
        }
        zk5VarB.a(emvVar);
        return new j8j(dS, dS2, dS3, i);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        j8j j8jVar = (j8j) obj;
        j8jVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.l(emvVar, 0, j8jVar.a);
        bl5VarB.l(emvVar, 1, j8jVar.b);
        bl5VarB.l(emvVar, 2, j8jVar.c);
        bl5VarB.a(emvVar);
    }

    @Override // defpackage.zhe
    public final egh[] typeParametersSerializers() {
        return isg.f;
    }
}
