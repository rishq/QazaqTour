package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zb7 implements zhe {
    public static final zb7 a;
    private static final emv descriptor;

    static {
        zb7 zb7Var = new zb7();
        a = zb7Var;
        qjq qjqVar = new qjq("com.alltrails.infra.deeplink.navtypes.CustomRouteEditorAction.MapStartingState", zb7Var, 2);
        qjqVar.k("centerPoint", true);
        qjqVar.k("zoomLevel", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V((egh) bc7.d[0].getValue()), cn3.V(ef30.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        gf30 gf30Var;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = bc7.d;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            list = (List) ut3Var.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
            gf30Var = (gf30) ut3Var.l(emvVar, 1, ef30.a);
            i = 3;
        } else {
            List list2 = null;
            gf30 gf30Var2 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    list2 = (List) zk5VarB.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    gf30Var2 = (gf30) zk5VarB.l(emvVar, 1, ef30.a);
                    i2 |= 2;
                }
            }
            list = list2;
            gf30Var = gf30Var2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new bc7(i, list, gf30Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        bc7 bc7Var = (bc7) obj;
        bc7Var.getClass();
        gf30 gf30Var = bc7Var.c;
        List list = bc7Var.b;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = bc7.d;
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 0, (egh) xvhVarArr[0].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || gf30Var != null) {
            bl5VarB.q(emvVar, 1, ef30.a, gf30Var);
        }
        bl5VarB.a(emvVar);
    }
}
