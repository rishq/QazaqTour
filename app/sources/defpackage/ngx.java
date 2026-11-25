package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ngx implements zhe {
    public static final ngx a;
    private static final emv descriptor;

    static {
        ngx ngxVar = new ngx();
        a = ngxVar;
        qjq qjqVar = new qjq("com.alltrails.feature.subscription.mgmt.ui.SubManagementRoute.ReiManagement", ngxVar, 1);
        qjqVar.k("initialRoute", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{pgx.b[0].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        dss dssVar;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = pgx.b;
        int i = 1;
        if (zk5VarB instanceof q78) {
            dssVar = (dss) ((ut3) zk5VarB).A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
        } else {
            boolean z = true;
            int i2 = 0;
            dss dssVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    dssVar2 = (dss) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), dssVar2);
                    i2 = 1;
                }
            }
            dssVar = dssVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new pgx(i, dssVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        pgx pgxVar = (pgx) obj;
        pgxVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, (egh) pgx.b[0].getValue(), pgxVar.a);
        bl5VarB.a(emvVar);
    }
}
