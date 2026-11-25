package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class in00 implements zhe {
    public static final in00 a;
    private static final emv descriptor;

    static {
        in00 in00Var = new in00();
        a = in00Var;
        qjq qjqVar = new qjq("com.alltrails.trails.advanced.conditions.data.service.TrailsWeatherOverviewApiModel.DailySummary", in00Var, 4);
        qjqVar.k("dayOfTheWeek", false);
        qjqVar.k("iconCode", false);
        qjqVar.k("lowTemperature", false);
        qjqVar.k("highTemperature", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        sug sugVar = sug.a;
        return new egh[]{ln00.e[0].getValue(), sugVar, sugVar, sugVar};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        kn00 kn00Var;
        int iK;
        int i;
        int i2;
        int i3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = ln00.e;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            kn00 kn00Var2 = (kn00) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            int iK2 = ut3Var.k();
            int iK3 = ut3Var.k();
            kn00Var = kn00Var2;
            iK = ut3Var.k();
            i = iK2;
            i2 = iK3;
            i3 = 15;
        } else {
            boolean z = true;
            int iN = 0;
            int iN2 = 0;
            int iN3 = 0;
            int i4 = 0;
            kn00 kn00Var3 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    kn00Var3 = (kn00) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), kn00Var3);
                    i4 |= 1;
                } else if (iY == 1) {
                    iN2 = zk5VarB.n(emvVar, 1);
                    i4 |= 2;
                } else if (iY == 2) {
                    iN3 = zk5VarB.n(emvVar, 2);
                    i4 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    iN = zk5VarB.n(emvVar, 3);
                    i4 |= 8;
                }
            }
            kn00Var = kn00Var3;
            iK = iN;
            i = iN2;
            i2 = iN3;
            i3 = i4;
        }
        zk5VarB.a(emvVar);
        return new ln00(i3, kn00Var, i, i2, iK);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ln00 ln00Var = (ln00) obj;
        ln00Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, (egh) ln00.e[0].getValue(), ln00Var.a);
        bl5VarB.B(1, ln00Var.b, emvVar);
        bl5VarB.B(2, ln00Var.c, emvVar);
        bl5VarB.B(3, ln00Var.d, emvVar);
        bl5VarB.a(emvVar);
    }
}
