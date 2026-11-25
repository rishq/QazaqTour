package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mia implements zhe {
    public static final mia a;
    private static final emv descriptor;

    static {
        mia miaVar = new mia();
        a = miaVar;
        qjq qjqVar = new qjq("com.qazaqtour.explore.search.data.service.EndpointQuerySuggestions.QuerySuggestionsResponseApiModel", miaVar, 2);
        qjqVar.k("suggestions", false);
        qjqVar.k("meta", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V((egh) oia.c[0].getValue()), cn3.V(jia.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        lia liaVar;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = oia.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            list = (List) ut3Var.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
            liaVar = (lia) ut3Var.l(emvVar, 1, jia.a);
            i = 3;
        } else {
            List list2 = null;
            lia liaVar2 = null;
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
                    liaVar2 = (lia) zk5VarB.l(emvVar, 1, jia.a);
                    i2 |= 2;
                }
            }
            list = list2;
            liaVar = liaVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new oia(i, list, liaVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        oia oiaVar = (oia) obj;
        oiaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.q(emvVar, 0, (egh) oia.c[0].getValue(), oiaVar.a);
        bl5VarB.q(emvVar, 1, jia.a, oiaVar.b);
        bl5VarB.a(emvVar);
    }
}
