package defpackage;

import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class nn10 implements zhe {
    public static final nn10 a;
    private static final emv descriptor;

    static {
        nn10 nn10Var = new nn10();
        a = nn10Var;
        qjq qjqVar = new qjq("com.alltrails.shared.premium.upsell.ui.UpsellResult.Upgraded", nn10Var, 2);
        qjqVar.k("trigger", false);
        qjqVar.k("newTier", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = pn10.c;
        return new egh[]{xvhVarArr[0].getValue(), xvhVarArr[1].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        nnx nnxVar;
        UpsellTrigger upsellTrigger;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = pn10.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            upsellTrigger = (UpsellTrigger) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            nnxVar = (nnx) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            nnx nnxVar2 = null;
            UpsellTrigger upsellTrigger2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    upsellTrigger2 = (UpsellTrigger) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), upsellTrigger2);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    nnxVar2 = (nnx) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), nnxVar2);
                    i2 |= 2;
                }
            }
            nnxVar = nnxVar2;
            upsellTrigger = upsellTrigger2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new pn10(i, upsellTrigger, nnxVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        pn10 pn10Var = (pn10) obj;
        pn10Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = pn10.c;
        bl5VarB.k(emvVar, 0, (egh) xvhVarArr[0].getValue(), pn10Var.a);
        bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), pn10Var.b);
        bl5VarB.a(emvVar);
    }
}
