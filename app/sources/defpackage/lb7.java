package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lb7 implements zhe {
    public static final lb7 a;
    private static final emv descriptor;

    static {
        lb7 lb7Var = new lb7();
        a = lb7Var;
        qjq qjqVar = new qjq("com.qazaqtour.infra.deeplink.navtypes.CustomRouteEditorAction.InitWith.MultiDayRoute", lb7Var, 4);
        qjqVar.k("parentTitle", false);
        qjqVar.k("segmentRemoteIds", false);
        qjqVar.k("openRouteAssistantMenu", true);
        qjqVar.k("withRouteAssistantGtmModal", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = nb7.g;
        ig3 ig3Var = ig3.a;
        return new egh[]{gdx.a, xvhVarArr[1].getValue(), ig3Var, ig3Var};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        boolean zV;
        boolean z;
        int i;
        String str;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = nb7.g;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            List list2 = (List) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            boolean zV2 = ut3Var.v();
            list = list2;
            zV = ut3Var.v();
            z = zV2;
            i = 15;
            str = strB;
        } else {
            boolean zE = false;
            boolean zE2 = false;
            int i2 = 0;
            boolean z2 = true;
            List list3 = null;
            String strJ = null;
            while (z2) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z2 = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    list3 = (List) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), list3);
                    i2 |= 2;
                } else if (iY == 2) {
                    zE2 = zk5VarB.E(emvVar, 2);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    zE = zk5VarB.E(emvVar, 3);
                    i2 |= 8;
                }
            }
            list = list3;
            zV = zE;
            z = zE2;
            i = i2;
            str = strJ;
        }
        zk5VarB.a(emvVar);
        return new nb7(i, str, list, z, zV);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        nb7 nb7Var = (nb7) obj;
        nb7Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = nb7.g;
        String str = nb7Var.c;
        boolean z = nb7Var.f;
        boolean z2 = nb7Var.e;
        bl5VarB.p(emvVar, 0, str);
        bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), nb7Var.d);
        if (bl5VarB.e(emvVar) || z2) {
            bl5VarB.j(emvVar, 2, z2);
        }
        if (bl5VarB.e(emvVar) || z) {
            bl5VarB.j(emvVar, 3, z);
        }
        bl5VarB.a(emvVar);
    }
}
