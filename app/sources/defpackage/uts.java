package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class uts implements zhe {
    public static final uts a;
    private static final emv descriptor;

    static {
        uts utsVar = new uts();
        a = utsVar;
        qjq qjqVar = new qjq("com.alltrails.infra.purchases.domain.rei.ReiMembershipState.PremiumUser.DiscountInactive.ClaimEligible", utsVar, 3);
        qjqVar.k("memberId", false);
        qjqVar.k("currentSub", false);
        qjqVar.k("offers", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{gdx.a, akx.a, wts.d[2].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        int i;
        rkx rkxVar;
        String strB;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = wts.d;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            strB = ut3Var.B();
            rkxVar = (rkx) ut3Var.A(emvVar, 1, akx.a, null);
            list = (List) ut3Var.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), null);
            i = 7;
        } else {
            int i2 = 0;
            boolean z = true;
            List list2 = null;
            rkx rkxVar2 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    rkxVar2 = (rkx) zk5VarB.A(emvVar, 1, akx.a, rkxVar2);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    list2 = (List) zk5VarB.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), list2);
                    i2 |= 4;
                }
            }
            list = list2;
            i = i2;
            rkxVar = rkxVar2;
            strB = strJ;
        }
        zk5VarB.a(emvVar);
        return new wts(i, strB, rkxVar, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        wts wtsVar = (wts) obj;
        wtsVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = wts.d;
        bl5VarB.p(emvVar, 0, wtsVar.a);
        bl5VarB.k(emvVar, 1, akx.a, wtsVar.b);
        bl5VarB.k(emvVar, 2, (egh) xvhVarArr[2].getValue(), wtsVar.c);
        bl5VarB.a(emvVar);
    }
}
