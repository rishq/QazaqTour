package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xia implements zhe {
    public static final xia a;
    private static final emv descriptor;

    static {
        xia xiaVar = new xia();
        a = xiaVar;
        qjq qjqVar = new qjq("com.alltrails.explore.search.data.service.EndpointRecommendedSuggestions.RecommendedSuggestionsResponseApiModel", xiaVar, 2);
        qjqVar.k("results", true);
        qjqVar.k("meta", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V((egh) zia.c[0].getValue()), cn3.V(uia.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        wia wiaVar;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = zia.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            list = (List) ut3Var.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
            wiaVar = (wia) ut3Var.l(emvVar, 1, uia.a);
            i = 3;
        } else {
            List list2 = null;
            wia wiaVar2 = null;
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
                    wiaVar2 = (wia) zk5VarB.l(emvVar, 1, uia.a);
                    i2 |= 2;
                }
            }
            list = list2;
            wiaVar = wiaVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new zia(i, list, wiaVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        zia ziaVar = (zia) obj;
        ziaVar.getClass();
        wia wiaVar = ziaVar.b;
        List list = ziaVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = zia.c;
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 0, (egh) xvhVarArr[0].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || wiaVar != null) {
            bl5VarB.q(emvVar, 1, uia.a, wiaVar);
        }
        bl5VarB.a(emvVar);
    }
}
