package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hul implements zhe {
    public static final hul a;
    private static final emv descriptor;

    static {
        hul hulVar = new hul();
        a = hulVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.deeplink.NavigationEntry.UserContentList", hulVar, 1);
        qjqVar.k("navType", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{jul.c[0].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        ss10 ss10Var;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = jul.c;
        int i = 1;
        if (zk5VarB instanceof q78) {
            ss10Var = (ss10) ((ut3) zk5VarB).A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
        } else {
            boolean z = true;
            int i2 = 0;
            ss10 ss10Var2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    ss10Var2 = (ss10) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), ss10Var2);
                    i2 = 1;
                }
            }
            ss10Var = ss10Var2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new jul(i, ss10Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        jul julVar = (jul) obj;
        julVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, (egh) jul.c[0].getValue(), julVar.b);
        bl5VarB.a(emvVar);
    }
}
