package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k9u implements zhe {
    public static final k9u a;
    private static final emv descriptor;

    static {
        k9u k9uVar = new k9u();
        a = k9uVar;
        qjq qjqVar = new qjq("com.qazaqtour.byot.data.model.response.RoutingMapMatchResponseApiModel.MapMatchedRoute", k9uVar, 2);
        qjqVar.k("paths", true);
        qjqVar.k("error", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V((egh) m9u.c[0].getValue()), cn3.V(n9u.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        p9u p9uVar;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = m9u.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            list = (List) ut3Var.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
            p9uVar = (p9u) ut3Var.l(emvVar, 1, n9u.a);
            i = 3;
        } else {
            List list2 = null;
            p9u p9uVar2 = null;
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
                    p9uVar2 = (p9u) zk5VarB.l(emvVar, 1, n9u.a);
                    i2 |= 2;
                }
            }
            list = list2;
            p9uVar = p9uVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new m9u(i, list, p9uVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        m9u m9uVar = (m9u) obj;
        m9uVar.getClass();
        p9u p9uVar = m9uVar.b;
        List list = m9uVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = m9u.c;
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 0, (egh) xvhVarArr[0].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || p9uVar != null) {
            bl5VarB.q(emvVar, 1, n9u.a, p9uVar);
        }
        bl5VarB.a(emvVar);
    }
}
