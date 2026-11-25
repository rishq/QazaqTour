package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tea implements zhe {
    public static final tea a;
    private static final emv descriptor;

    static {
        tea teaVar = new tea();
        a = teaVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.feature.gating.data.previews.EndpointGetFeaturePreviewToken.Response", teaVar, 3);
        qjqVar.k("feature_entitlements_token", false);
        qjqVar.k("expires_at", false);
        qjqVar.k("preview_feature_entitlements", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = vea.d;
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, cn3.V(gdxVar), xvhVarArr[2].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        int i;
        String str;
        String strB;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = vea.d;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            strB = ut3Var.B();
            str = (String) ut3Var.l(emvVar, 1, gdx.a);
            list = (List) ut3Var.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), null);
            i = 7;
        } else {
            int i2 = 0;
            boolean z = true;
            List list2 = null;
            String str2 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    str2 = (String) zk5VarB.l(emvVar, 1, gdx.a);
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
            str = str2;
            strB = strJ;
        }
        zk5VarB.a(emvVar);
        return new vea(i, strB, str, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        vea veaVar = (vea) obj;
        veaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = vea.d;
        bl5VarB.p(emvVar, 0, veaVar.a);
        bl5VarB.q(emvVar, 1, gdx.a, veaVar.b);
        bl5VarB.k(emvVar, 2, (egh) xvhVarArr[2].getValue(), veaVar.c);
        bl5VarB.a(emvVar);
    }
}
