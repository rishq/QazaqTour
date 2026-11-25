package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h8u implements zhe {
    public static final h8u a;
    private static final emv descriptor;

    static {
        h8u h8uVar = new h8u();
        a = h8uVar;
        qjq qjqVar = new qjq("com.alltrails.byot.data.model.response.RoutingInfoResponseApiModel.ActivityType", h8uVar, 5);
        qjqVar.k("id", false);
        qjqVar.k("uid", false);
        qjqVar.k("name", false);
        qjqVar.k("routingMode", false);
        qjqVar.k("iconCode", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{sug.a, fov.a, gdx.a, n8u.f[3].getValue(), m8u.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        tov tovVar;
        l8u l8uVar;
        int i;
        eov eovVar;
        int i2;
        String str;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = n8u.f;
        Object obj = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            int iK = ut3Var.k();
            eov eovVar2 = (eov) ut3Var.A(emvVar, 1, fov.a, null);
            String strB = ut3Var.B();
            tovVar = (tov) ut3Var.A(emvVar, 3, (egh) xvhVarArr[3].getValue(), null);
            l8uVar = (l8u) ut3Var.A(emvVar, 4, m8u.a, null);
            i = 31;
            eovVar = eovVar2;
            i2 = iK;
            str = strB;
        } else {
            int i3 = 0;
            int iN = 0;
            boolean z = true;
            tov tovVar2 = null;
            l8u l8uVar2 = null;
            eov eovVar3 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                obj = obj;
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    iN = zk5VarB.n(emvVar, 0);
                    i3 |= 1;
                } else if (iY == 1) {
                    eovVar3 = (eov) zk5VarB.A(emvVar, 1, fov.a, eovVar3);
                    i3 |= 2;
                } else if (iY == 2) {
                    strJ = zk5VarB.j(emvVar, 2);
                    i3 |= 4;
                } else if (iY == 3) {
                    tovVar2 = (tov) zk5VarB.A(emvVar, 3, (egh) xvhVarArr[3].getValue(), tovVar2);
                    i3 |= 8;
                } else {
                    if (iY != 4) {
                        lr6.g(iY);
                        return obj;
                    }
                    l8uVar2 = (l8u) zk5VarB.A(emvVar, 4, m8u.a, l8uVar2);
                    i3 |= 16;
                }
            }
            tovVar = tovVar2;
            l8uVar = l8uVar2;
            i = i3;
            eovVar = eovVar3;
            i2 = iN;
            str = strJ;
        }
        zk5VarB.a(emvVar);
        return new n8u(i, i2, eovVar, str, tovVar, l8uVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        n8u n8uVar = (n8u) obj;
        n8uVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = n8u.f;
        bl5VarB.B(0, n8uVar.a, emvVar);
        bl5VarB.k(emvVar, 1, fov.a, n8uVar.b);
        bl5VarB.p(emvVar, 2, n8uVar.c);
        bl5VarB.k(emvVar, 3, (egh) xvhVarArr[3].getValue(), n8uVar.d);
        bl5VarB.k(emvVar, 4, m8u.a, n8uVar.e);
        bl5VarB.a(emvVar);
    }
}
