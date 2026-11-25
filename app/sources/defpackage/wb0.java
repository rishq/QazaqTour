package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wb0 implements zhe {
    public static final wb0 a;
    private static final emv descriptor;

    static {
        wb0 wb0Var = new wb0();
        a = wb0Var;
        qjq qjqVar = new qjq("com.alltrails.infra.experiment.experiments.payload.upsell.AmplitudeUpsellPayload.Footer", wb0Var, 3);
        qjqVar.k("full_price", true);
        qjqVar.k("trial_eligible", true);
        qjqVar.k("promo", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        yb0 yb0Var = yb0.a;
        return new egh[]{cn3.V(yb0Var), cn3.V(yb0Var), cn3.V(yb0Var)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        ac0 ac0Var;
        int i;
        ac0 ac0Var2;
        ac0 ac0Var3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            yb0 yb0Var = yb0.a;
            ut3 ut3Var = (ut3) zk5VarB;
            ac0Var3 = (ac0) ut3Var.l(emvVar, 0, yb0Var);
            ac0Var2 = (ac0) ut3Var.l(emvVar, 1, yb0Var);
            ac0Var = (ac0) ut3Var.l(emvVar, 2, yb0Var);
            i = 7;
        } else {
            ac0 ac0Var4 = null;
            ac0 ac0Var5 = null;
            ac0 ac0Var6 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    ac0Var6 = (ac0) zk5VarB.l(emvVar, 0, yb0.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    ac0Var5 = (ac0) zk5VarB.l(emvVar, 1, yb0.a);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    ac0Var4 = (ac0) zk5VarB.l(emvVar, 2, yb0.a);
                    i2 |= 4;
                }
            }
            ac0Var = ac0Var4;
            i = i2;
            ac0Var2 = ac0Var5;
            ac0Var3 = ac0Var6;
        }
        zk5VarB.a(emvVar);
        return new bc0(i, ac0Var3, ac0Var2, ac0Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        bc0 bc0Var = (bc0) obj;
        bc0Var.getClass();
        ac0 ac0Var = bc0Var.c;
        ac0 ac0Var2 = bc0Var.b;
        ac0 ac0Var3 = bc0Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || ac0Var3 != null) {
            bl5VarB.q(emvVar, 0, yb0.a, ac0Var3);
        }
        if (bl5VarB.e(emvVar) || ac0Var2 != null) {
            bl5VarB.q(emvVar, 1, yb0.a, ac0Var2);
        }
        if (bl5VarB.e(emvVar) || ac0Var != null) {
            bl5VarB.q(emvVar, 2, yb0.a, ac0Var);
        }
        bl5VarB.a(emvVar);
    }
}
