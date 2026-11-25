package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class esl implements zhe {
    public static final esl a;
    private static final emv descriptor;

    static {
        esl eslVar = new esl();
        a = eslVar;
        qjq qjqVar = new qjq("com.alltrails.infra.deeplink.NavigationEntry.InspirationalContent", eslVar, 3);
        qjqVar.k("source", false);
        qjqVar.k("slug", false);
        qjqVar.k("location", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = gsl.e;
        return new egh[]{xvhVarArr[0].getValue(), gdx.a, xvhVarArr[2].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        bpg bpgVar;
        bi6 bi6Var;
        int i;
        String strB;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = gsl.e;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            bi6Var = (bi6) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            strB = ut3Var.B();
            bpgVar = (bpg) ut3Var.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), null);
            i = 7;
        } else {
            boolean z = true;
            int i2 = 0;
            bpg bpgVar2 = null;
            bi6 bi6Var2 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    bi6Var2 = (bi6) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), bi6Var2);
                    i2 |= 1;
                } else if (iY == 1) {
                    strJ = zk5VarB.j(emvVar, 1);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    bpgVar2 = (bpg) zk5VarB.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), bpgVar2);
                    i2 |= 4;
                }
            }
            bpgVar = bpgVar2;
            bi6Var = bi6Var2;
            i = i2;
            strB = strJ;
        }
        zk5VarB.a(emvVar);
        return new gsl(i, bi6Var, strB, bpgVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        gsl gslVar = (gsl) obj;
        gslVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = gsl.e;
        bl5VarB.k(emvVar, 0, (egh) xvhVarArr[0].getValue(), gslVar.b);
        bl5VarB.p(emvVar, 1, gslVar.c);
        bl5VarB.k(emvVar, 2, (egh) xvhVarArr[2].getValue(), gslVar.d);
        bl5VarB.a(emvVar);
    }
}
