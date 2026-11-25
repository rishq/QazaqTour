package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class fx20 implements zhe {
    public static final fx20 a;
    private static final emv descriptor;

    static {
        fx20 fx20Var = new fx20();
        a = fx20Var;
        qjq qjqVar = new qjq("com.qazaqtour.infra.wear.schema.WearSchemaTrackRecorderTrail", fx20Var, 3);
        qjqVar.k("trailRemoteId", false);
        qjqVar.k("trailName", false);
        qjqVar.k("trailLength", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{ojj.a, gdx.a, ql9.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String strJ;
        int i;
        long j;
        double dS;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            strJ = ut3Var.B();
            i = 7;
            j = jO;
            dS = ut3Var.s();
        } else {
            boolean z = true;
            double dG = 0.0d;
            long jR = 0;
            strJ = null;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    jR = zk5VarB.r(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    strJ = zk5VarB.j(emvVar, 1);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    dG = zk5VarB.G(emvVar, 2);
                    i2 |= 4;
                }
            }
            i = i2;
            j = jR;
            dS = dG;
        }
        String str = strJ;
        zk5VarB.a(emvVar);
        return new hx20(i, j, str, dS);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        hx20 hx20Var = (hx20) obj;
        hx20Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.g(emvVar, 0, hx20Var.a);
        bl5VarB.p(emvVar, 1, hx20Var.b);
        bl5VarB.l(emvVar, 2, hx20Var.c);
        bl5VarB.a(emvVar);
    }
}
