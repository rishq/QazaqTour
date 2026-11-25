package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class cx20 implements zhe {
    public static final cx20 a;
    private static final emv descriptor;

    static {
        cx20 cx20Var = new cx20();
        a = cx20Var;
        qjq qjqVar = new qjq("com.qazaqtour.infra.wear.schema.WearSchemaTrackRecorderLocation", cx20Var, 2);
        qjqVar.k("start", true);
        qjqVar.k("last", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        dw20 dw20Var = dw20.a;
        return new egh[]{cn3.V(dw20Var), cn3.V(dw20Var)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        fw20 fw20Var;
        int i;
        fw20 fw20Var2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            dw20 dw20Var = dw20.a;
            ut3 ut3Var = (ut3) zk5VarB;
            fw20Var2 = (fw20) ut3Var.l(emvVar, 0, dw20Var);
            fw20Var = (fw20) ut3Var.l(emvVar, 1, dw20Var);
            i = 3;
        } else {
            fw20 fw20Var3 = null;
            fw20 fw20Var4 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    fw20Var4 = (fw20) zk5VarB.l(emvVar, 0, dw20.a);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    fw20Var3 = (fw20) zk5VarB.l(emvVar, 1, dw20.a);
                    i2 |= 2;
                }
            }
            fw20Var = fw20Var3;
            i = i2;
            fw20Var2 = fw20Var4;
        }
        zk5VarB.a(emvVar);
        return new ex20(i, fw20Var2, fw20Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ex20 ex20Var = (ex20) obj;
        ex20Var.getClass();
        fw20 fw20Var = ex20Var.b;
        fw20 fw20Var2 = ex20Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || fw20Var2 != null) {
            bl5VarB.q(emvVar, 0, dw20.a, fw20Var2);
        }
        if (bl5VarB.e(emvVar) || fw20Var != null) {
            bl5VarB.q(emvVar, 1, dw20.a, fw20Var);
        }
        bl5VarB.a(emvVar);
    }
}
