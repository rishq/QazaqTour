package defpackage;

import com.qazaqtour.infra.deeplink.navtypes.ResultEntryPoint;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vwn implements zhe {
    public static final vwn a;
    private static final emv descriptor;

    static {
        vwn vwnVar = new vwn();
        a = vwnVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.deeplink.navtypes.ObservationsDestination.Result", vwnVar, 5);
        qjqVar.k("observationLocalId", false);
        qjqVar.k("entryPoint", false);
        qjqVar.k("preRenderImageFile", true);
        qjqVar.k("isLocalOnly", true);
        qjqVar.k("uri", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = xwn.g;
        gdx gdxVar = gdx.a;
        return new egh[]{cn3.V(ojj.a), xvhVarArr[1].getValue(), cn3.V(gdxVar), ig3.a, cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        ResultEntryPoint resultEntryPoint;
        Long l;
        String str;
        String str2;
        int i;
        boolean z;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = xwn.g;
        Object obj = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            Long l2 = (Long) ut3Var.l(emvVar, 0, ojj.a);
            ResultEntryPoint resultEntryPoint2 = (ResultEntryPoint) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            gdx gdxVar = gdx.a;
            String str3 = (String) ut3Var.l(emvVar, 2, gdxVar);
            boolean zV = ut3Var.v();
            resultEntryPoint = resultEntryPoint2;
            l = l2;
            str = (String) ut3Var.l(emvVar, 4, gdxVar);
            str2 = str3;
            i = 31;
            z = zV;
        } else {
            boolean z2 = true;
            int i2 = 0;
            boolean zE = false;
            ResultEntryPoint resultEntryPoint3 = null;
            Long l3 = null;
            String str4 = null;
            String str5 = null;
            while (z2) {
                int iY = zk5VarB.y(emvVar);
                obj = obj;
                if (iY == -1) {
                    z2 = false;
                } else if (iY == 0) {
                    l3 = (Long) zk5VarB.l(emvVar, 0, ojj.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    resultEntryPoint3 = (ResultEntryPoint) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), resultEntryPoint3);
                    i2 |= 2;
                } else if (iY == 2) {
                    str5 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                    i2 |= 4;
                } else if (iY == 3) {
                    zE = zk5VarB.E(emvVar, 3);
                    i2 |= 8;
                } else {
                    if (iY != 4) {
                        lr6.g(iY);
                        return obj;
                    }
                    str4 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                    i2 |= 16;
                }
            }
            resultEntryPoint = resultEntryPoint3;
            l = l3;
            str = str4;
            str2 = str5;
            i = i2;
            z = zE;
        }
        zk5VarB.a(emvVar);
        return new xwn(i, l, resultEntryPoint, str2, z, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        xwn xwnVar = (xwn) obj;
        xwnVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = xwn.g;
        ojj ojjVar = ojj.a;
        Long l = xwnVar.b;
        String str = xwnVar.f;
        boolean z = xwnVar.e;
        String str2 = xwnVar.d;
        bl5VarB.q(emvVar, 0, ojjVar, l);
        bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), xwnVar.c);
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || z) {
            bl5VarB.j(emvVar, 3, z);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 4, gdx.a, str);
        }
        bl5VarB.a(emvVar);
    }
}
