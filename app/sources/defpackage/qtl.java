package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qtl implements zhe {
    public static final qtl a;
    private static final emv descriptor;

    static {
        qtl qtlVar = new qtl();
        a = qtlVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.deeplink.NavigationEntry.SubscriptionManagement", qtlVar, 1);
        qjqVar.k("screen", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{stl.c[0].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        ulx ulxVar;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = stl.c;
        int i = 1;
        if (zk5VarB instanceof q78) {
            ulxVar = (ulx) ((ut3) zk5VarB).A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
        } else {
            boolean z = true;
            int i2 = 0;
            ulx ulxVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    ulxVar2 = (ulx) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), ulxVar2);
                    i2 = 1;
                }
            }
            ulxVar = ulxVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new stl(i, ulxVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        stl stlVar = (stl) obj;
        stlVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, (egh) stl.c[0].getValue(), stlVar.b);
        bl5VarB.a(emvVar);
    }
}
