package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class aw20 implements zhe {
    public static final aw20 a;
    private static final emv descriptor;

    static {
        aw20 aw20Var = new aw20();
        a = aw20Var;
        qjq qjqVar = new qjq("com.qazaqtour.infra.wear.schema.WearSchemaElapsedTimeInfo", aw20Var, 2);
        qjqVar.k("accumulatedMs", true);
        qjqVar.k("segmentStartMs", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ojj ojjVar = ojj.a;
        return new egh[]{ojjVar, ojjVar};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int i;
        long jO;
        long jO2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            i = 3;
            jO = ut3Var.o();
            jO2 = ut3Var.o();
        } else {
            boolean z = true;
            long jR = 0;
            int i2 = 0;
            long jR2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    jR2 = zk5VarB.r(emvVar, 0);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    jR = zk5VarB.r(emvVar, 1);
                    i2 |= 2;
                }
            }
            i = i2;
            jO = jR2;
            jO2 = jR;
        }
        zk5VarB.a(emvVar);
        return new cw20(jO, i, jO2);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        cw20 cw20Var = (cw20) obj;
        cw20Var.getClass();
        long j = cw20Var.b;
        long j2 = cw20Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || j2 != 0) {
            bl5VarB.g(emvVar, 0, j2);
        }
        if (bl5VarB.e(emvVar) || j != 0) {
            bl5VarB.g(emvVar, 1, j);
        }
        bl5VarB.a(emvVar);
    }
}
