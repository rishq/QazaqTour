package defpackage;

import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class jn10 implements zhe {
    public static final jn10 a;
    private static final emv descriptor;

    static {
        jn10 jn10Var = new jn10();
        a = jn10Var;
        qjq qjqVar = new qjq("com.qazaqtour.shared.premium.upsell.ui.UpsellResult.Dismissed", jn10Var, 1);
        qjqVar.k("trigger", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{ln10.b[0].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        UpsellTrigger upsellTrigger;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = ln10.b;
        int i = 1;
        if (zk5VarB instanceof q78) {
            upsellTrigger = (UpsellTrigger) ((ut3) zk5VarB).A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
        } else {
            boolean z = true;
            int i2 = 0;
            UpsellTrigger upsellTrigger2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    upsellTrigger2 = (UpsellTrigger) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), upsellTrigger2);
                    i2 = 1;
                }
            }
            upsellTrigger = upsellTrigger2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new ln10(i, upsellTrigger);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ln10 ln10Var = (ln10) obj;
        ln10Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, (egh) ln10.b[0].getValue(), ln10Var.a);
        bl5VarB.a(emvVar);
    }
}
