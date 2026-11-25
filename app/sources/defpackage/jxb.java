package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jxb implements zhe {
    public static final jxb a;
    private static final emv descriptor;

    static {
        jxb jxbVar = new jxb();
        a = jxbVar;
        qjq qjqVar = new qjq("com.qazaqtour.explore.search.data.model.response.ExploreSuggestionsResponseApiModel", jxbVar, 2);
        qjqVar.k("searchResults", true);
        qjqVar.k("filters", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = oyb.c;
        return new egh[]{cn3.V((egh) xvhVarArr[0].getValue()), cn3.V((egh) xvhVarArr[1].getValue())};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        List list2;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = oyb.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            list2 = (List) ut3Var.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
            list = (List) ut3Var.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
            i = 3;
        } else {
            List list3 = null;
            List list4 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    list4 = (List) zk5VarB.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    list3 = (List) zk5VarB.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
                    i2 |= 2;
                }
            }
            list = list3;
            list2 = list4;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new oyb(list2, list, i);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        oyb oybVar = (oyb) obj;
        oybVar.getClass();
        List list = oybVar.b;
        List list2 = oybVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = oyb.c;
        if (bl5VarB.e(emvVar) || list2 != null) {
            bl5VarB.q(emvVar, 0, (egh) xvhVarArr[0].getValue(), list2);
        }
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 1, (egh) xvhVarArr[1].getValue(), list);
        }
        bl5VarB.a(emvVar);
    }
}
