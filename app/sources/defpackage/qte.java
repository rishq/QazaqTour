package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qte implements zhe {
    public static final qte a;
    private static final emv descriptor;

    static {
        qte qteVar = new qte();
        a = qteVar;
        qjq qjqVar = new qjq("com.alltrails.infra.purchases.data.renewal.GetRenewalOffersCache.CachedRenewalOffer", qteVar, 2);
        qjqVar.k("sinceEpoch", false);
        qjqVar.k("renewalOffers", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{bv9.a, ste.c[1].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        wu9 wu9Var;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = ste.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            wu9Var = (wu9) ut3Var.A(emvVar, 0, bv9.a, null);
            list = (List) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            List list2 = null;
            wu9 wu9Var2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    wu9Var2 = (wu9) zk5VarB.A(emvVar, 0, bv9.a, wu9Var2);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    list2 = (List) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), list2);
                    i2 |= 2;
                }
            }
            list = list2;
            wu9Var = wu9Var2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new ste(i, wu9Var, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ste steVar = (ste) obj;
        steVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = ste.c;
        bl5VarB.k(emvVar, 0, bv9.a, new wu9(steVar.a));
        bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), steVar.b);
        bl5VarB.a(emvVar);
    }
}
