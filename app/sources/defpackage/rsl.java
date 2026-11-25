package defpackage;

import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rsl implements zhe {
    public static final rsl a;
    private static final emv descriptor;

    static {
        rsl rslVar = new rsl();
        a = rslVar;
        qjq qjqVar = new qjq("com.alltrails.infra.deeplink.NavigationEntry.PremiumUpsell", rslVar, 1);
        qjqVar.k("upsellTrigger", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{tsl.c[0].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        UpsellTrigger upsellTrigger;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = tsl.c;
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
        return new tsl(i, upsellTrigger);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        tsl tslVar = (tsl) obj;
        tslVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, (egh) tsl.c[0].getValue(), tslVar.b);
        bl5VarB.a(emvVar);
    }
}
