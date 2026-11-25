package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dgo implements zhe {
    public static final dgo a;
    private static final emv descriptor;

    static {
        dgo dgoVar = new dgo();
        a = dgoVar;
        qjq qjqVar = new qjq("com.alltrails.overlays.data.model.OverlayApiModel.RelatedReview.User", dgoVar, 4);
        qjqVar.k("id", false);
        qjqVar.k("firstName", true);
        qjqVar.k("lastName", true);
        qjqVar.k("profilePhotoHash", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(fgo.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        hgo hgoVar;
        int i;
        String str;
        String str2;
        String str3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            gdx gdxVar = gdx.a;
            String str4 = (String) ut3Var.l(emvVar, 1, gdxVar);
            String str5 = (String) ut3Var.l(emvVar, 2, gdxVar);
            hgoVar = (hgo) ut3Var.l(emvVar, 3, fgo.a);
            i = 15;
            str = str5;
            str2 = str4;
            str3 = strB;
        } else {
            int i2 = 0;
            boolean z = true;
            hgo hgoVar2 = null;
            String str6 = null;
            String str7 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    str7 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                } else if (iY == 2) {
                    str6 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    hgoVar2 = (hgo) zk5VarB.l(emvVar, 3, fgo.a);
                    i2 |= 8;
                }
            }
            hgoVar = hgoVar2;
            i = i2;
            str = str6;
            str2 = str7;
            str3 = strJ;
        }
        zk5VarB.a(emvVar);
        return new igo(i, str3, str2, str, hgoVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        igo igoVar = (igo) obj;
        igoVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        String str = igoVar.a;
        hgo hgoVar = igoVar.d;
        String str2 = igoVar.c;
        String str3 = igoVar.b;
        bl5VarB.p(emvVar, 0, str);
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || hgoVar != null) {
            bl5VarB.q(emvVar, 3, fgo.a, hgoVar);
        }
        bl5VarB.a(emvVar);
    }
}
