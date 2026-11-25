package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class os10 implements zhe {
    public static final os10 a;
    private static final emv descriptor;

    static {
        os10 os10Var = new os10();
        a = os10Var;
        qjq qjqVar = new qjq("com.qazaqtour.infra.deeplink.navtypes.UserContentListNavType.ByLoadConfig", os10Var, 1);
        qjqVar.k("loadConfig", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{qs10.c[0].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        qzi qziVar;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = qs10.c;
        int i = 1;
        if (zk5VarB instanceof q78) {
            qziVar = (qzi) ((ut3) zk5VarB).A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
        } else {
            boolean z = true;
            int i2 = 0;
            qzi qziVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    qziVar2 = (qzi) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), qziVar2);
                    i2 = 1;
                }
            }
            qziVar = qziVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new qs10(i, qziVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        qs10 qs10Var = (qs10) obj;
        qs10Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, (egh) qs10.c[0].getValue(), qs10Var.b);
        bl5VarB.a(emvVar);
    }
}
