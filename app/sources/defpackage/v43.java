package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v43 implements zhe {
    public static final v43 a;
    private static final emv descriptor;

    static {
        v43 v43Var = new v43();
        a = v43Var;
        qjq qjqVar = new qjq("com.alltrails.infra.experiment.experiments.payload.BaseMapStylesPayload", v43Var, 2);
        qjqVar.k("alpha", false);
        qjqVar.k("prod", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        r43 r43Var = r43.a;
        return new egh[]{r43Var, r43Var};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        t43 t43Var;
        int i;
        t43 t43Var2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            r43 r43Var = r43.a;
            ut3 ut3Var = (ut3) zk5VarB;
            t43Var2 = (t43) ut3Var.A(emvVar, 0, r43Var, null);
            t43Var = (t43) ut3Var.A(emvVar, 1, r43Var, null);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            t43Var = null;
            t43 t43Var3 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    t43Var3 = (t43) zk5VarB.A(emvVar, 0, r43.a, t43Var3);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    t43Var = (t43) zk5VarB.A(emvVar, 1, r43.a, t43Var);
                    i2 |= 2;
                }
            }
            i = i2;
            t43Var2 = t43Var3;
        }
        zk5VarB.a(emvVar);
        return new x43(i, t43Var2, t43Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        x43 x43Var = (x43) obj;
        x43Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        r43 r43Var = r43.a;
        bl5VarB.k(emvVar, 0, r43Var, x43Var.a);
        bl5VarB.k(emvVar, 1, r43Var, x43Var.b);
        bl5VarB.a(emvVar);
    }
}
