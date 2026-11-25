package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j4s implements zhe {
    public static final j4s a;
    private static final emv descriptor;

    static {
        j4s j4sVar = new j4s();
        a = j4sVar;
        qjq qjqVar = new qjq("com.qazaqtour.explore.search.data.model.response.RecentTrailsResponseApiModel", j4sVar, 2);
        qjqVar.k("meta", true);
        qjqVar.k("recentViews", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(l4s.a), cn3.V((egh) o4s.c[1].getValue())};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        n4s n4sVar;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = o4s.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            n4sVar = (n4s) ut3Var.l(emvVar, 0, l4s.a);
            list = (List) ut3Var.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
            i = 3;
        } else {
            List list2 = null;
            n4s n4sVar2 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    n4sVar2 = (n4s) zk5VarB.l(emvVar, 0, l4s.a);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    list2 = (List) zk5VarB.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
                    i2 |= 2;
                }
            }
            list = list2;
            n4sVar = n4sVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new o4s(i, n4sVar, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        o4s o4sVar = (o4s) obj;
        o4sVar.getClass();
        List list = o4sVar.b;
        n4s n4sVar = o4sVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = o4s.c;
        if (bl5VarB.e(emvVar) || n4sVar != null) {
            bl5VarB.q(emvVar, 0, l4s.a, n4sVar);
        }
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 1, (egh) xvhVarArr[1].getValue(), list);
        }
        bl5VarB.a(emvVar);
    }
}
