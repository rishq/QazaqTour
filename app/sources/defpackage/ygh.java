package defpackage;

import ch.qos.logback.core.joran.action.Action;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ygh implements zhe {
    public static final ygh a;
    private static final emv descriptor;

    static {
        ygh yghVar = new ygh();
        a = yghVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.experiment.override.KeyAndJsonPayload", yghVar, 2);
        qjqVar.k(Action.KEY_ATTRIBUTE, false);
        qjqVar.k("jsonPayload", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{gdx.a, cn3.V(dah.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        bah bahVar;
        int i;
        String strB;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            strB = ut3Var.B();
            bahVar = (bah) ut3Var.l(emvVar, 1, dah.a);
            i = 3;
        } else {
            int i2 = 0;
            boolean z = true;
            bah bahVar2 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    bahVar2 = (bah) zk5VarB.l(emvVar, 1, dah.a);
                    i2 |= 2;
                }
            }
            bahVar = bahVar2;
            i = i2;
            strB = strJ;
        }
        zk5VarB.a(emvVar);
        return new ahh(i, strB, bahVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ahh ahhVar = (ahh) obj;
        ahhVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.p(emvVar, 0, ahhVar.a);
        bl5VarB.q(emvVar, 1, dah.a, ahhVar.b);
        bl5VarB.a(emvVar);
    }
}
