package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fnc implements zhe {
    public static final fnc a;
    private static final emv descriptor;

    static {
        fnc fncVar = new fnc();
        a = fncVar;
        qjq qjqVar = new qjq("com.alltrails.infra.deeplink.navtypes.FeedPostDeepLink.FromNotification", fncVar, 3);
        qjqVar.k("postId", false);
        qjqVar.k("commentIds", false);
        qjqVar.k("notificationIds", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = hnc.e;
        return new egh[]{gdx.a, xvhVarArr[1].getValue(), xvhVarArr[2].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        int i;
        List list2;
        String strB;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = hnc.e;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            strB = ut3Var.B();
            list2 = (List) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            list = (List) ut3Var.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), null);
            i = 7;
        } else {
            int i2 = 0;
            boolean z = true;
            List list3 = null;
            List list4 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    list4 = (List) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), list4);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    list3 = (List) zk5VarB.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), list3);
                    i2 |= 4;
                }
            }
            list = list3;
            i = i2;
            list2 = list4;
            strB = strJ;
        }
        zk5VarB.a(emvVar);
        return new hnc(i, strB, list2, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        hnc hncVar = (hnc) obj;
        hncVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = hnc.e;
        bl5VarB.p(emvVar, 0, hncVar.b);
        bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), hncVar.c);
        bl5VarB.k(emvVar, 2, (egh) xvhVarArr[2].getValue(), hncVar.d);
        bl5VarB.a(emvVar);
    }
}
