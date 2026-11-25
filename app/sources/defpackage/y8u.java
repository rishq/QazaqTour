package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y8u implements zhe {
    public static final y8u a;
    private static final emv descriptor;

    static {
        y8u y8uVar = new y8u();
        a = y8uVar;
        qjq qjqVar = new qjq("com.qazaqtour.byot.data.model.response.RoutingInfoResponseApiModel.RoutingType", y8uVar, 3);
        qjqVar.k("routingMode", false);
        qjqVar.k("name", false);
        qjqVar.k("defaultActivityUid", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V((egh) a9u.d[0].getValue()), gdx.a, fov.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        tov tovVar;
        eov eovVar;
        int i;
        String strB;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = a9u.d;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            tovVar = (tov) ut3Var.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
            strB = ut3Var.B();
            eovVar = (eov) ut3Var.A(emvVar, 2, fov.a, null);
            i = 7;
        } else {
            boolean z = true;
            int i2 = 0;
            tov tovVar2 = null;
            eov eovVar2 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    tovVar2 = (tov) zk5VarB.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
                    i2 |= 1;
                } else if (iY == 1) {
                    strJ = zk5VarB.j(emvVar, 1);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    eovVar2 = (eov) zk5VarB.A(emvVar, 2, fov.a, eovVar2);
                    i2 |= 4;
                }
            }
            tovVar = tovVar2;
            eovVar = eovVar2;
            i = i2;
            strB = strJ;
        }
        zk5VarB.a(emvVar);
        return new a9u(i, tovVar, strB, eovVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        a9u a9uVar = (a9u) obj;
        a9uVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.q(emvVar, 0, (egh) a9u.d[0].getValue(), a9uVar.a);
        bl5VarB.p(emvVar, 1, a9uVar.b);
        bl5VarB.k(emvVar, 2, fov.a, a9uVar.c);
        bl5VarB.a(emvVar);
    }
}
