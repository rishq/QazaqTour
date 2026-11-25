package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lrl implements zhe {
    public static final lrl a;
    private static final emv descriptor;

    static {
        lrl lrlVar = new lrl();
        a = lrlVar;
        qjq qjqVar = new qjq("com.alltrails.infra.deeplink.NavigationEntry.CustomRouteEditor", lrlVar, 2);
        qjqVar.k("entryPoint", false);
        qjqVar.k("action", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = nrl.d;
        return new egh[]{xvhVarArr[0].getValue(), cn3.V((egh) xvhVarArr[1].getValue())};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        cc7 cc7Var;
        mg0 mg0Var;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = nrl.d;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            mg0Var = (mg0) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            cc7Var = (cc7) ut3Var.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            cc7 cc7Var2 = null;
            mg0 mg0Var2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    mg0Var2 = (mg0) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), mg0Var2);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    cc7Var2 = (cc7) zk5VarB.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
                    i2 |= 2;
                }
            }
            cc7Var = cc7Var2;
            mg0Var = mg0Var2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new nrl(i, mg0Var, cc7Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        nrl nrlVar = (nrl) obj;
        nrlVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = nrl.d;
        bl5VarB.k(emvVar, 0, (egh) xvhVarArr[0].getValue(), nrlVar.b);
        bl5VarB.q(emvVar, 1, (egh) xvhVarArr[1].getValue(), nrlVar.c);
        bl5VarB.a(emvVar);
    }
}
