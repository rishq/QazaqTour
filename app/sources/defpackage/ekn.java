package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ekn implements zhe {
    public static final ekn a;
    private static final emv descriptor;

    static {
        ekn eknVar = new ekn();
        a = eknVar;
        qjq qjqVar = new qjq("com.qazaqtour.observations.data.models.ObservationApiReportRequest", eknVar, 3);
        qjqVar.k("isCorrect", false);
        qjqVar.k("reasonSelected", false);
        qjqVar.k("comment", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{ig3.a, cn3.V(gdxVar), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        int i;
        String str2;
        boolean zV;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            zV = ut3Var.v();
            gdx gdxVar = gdx.a;
            str2 = (String) ut3Var.l(emvVar, 1, gdxVar);
            str = (String) ut3Var.l(emvVar, 2, gdxVar);
            i = 7;
        } else {
            int i2 = 0;
            boolean zE = false;
            boolean z = true;
            String str3 = null;
            String str4 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    zE = zk5VarB.E(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    str4 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    str3 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                    i2 |= 4;
                }
            }
            str = str3;
            i = i2;
            str2 = str4;
            zV = zE;
        }
        zk5VarB.a(emvVar);
        return new gkn(i, zV, str2, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        gkn gknVar = (gkn) obj;
        gknVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.j(emvVar, 0, gknVar.a);
        gdx gdxVar = gdx.a;
        bl5VarB.q(emvVar, 1, gdxVar, gknVar.b);
        bl5VarB.q(emvVar, 2, gdxVar, gknVar.c);
        bl5VarB.a(emvVar);
    }
}
