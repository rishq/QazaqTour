package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gca implements zhe {
    public static final gca a;
    private static final emv descriptor;

    static {
        gca gcaVar = new gca();
        a = gcaVar;
        qjq qjqVar = new qjq("com.alltrails.user.lists.data.service.EndpointCompletedTrailsByUuid.PageInfo", gcaVar, 4);
        qjqVar.k("itemCount", true);
        qjqVar.k("hasNextPage", true);
        qjqVar.k("nextCursor", true);
        qjqVar.k("prevCursor", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{sug.a, ig3.a, cn3.V(gdxVar), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        int i;
        String str2;
        int i2;
        boolean z;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            int iK = ut3Var.k();
            boolean zV = ut3Var.v();
            gdx gdxVar = gdx.a;
            String str3 = (String) ut3Var.l(emvVar, 2, gdxVar);
            str = (String) ut3Var.l(emvVar, 3, gdxVar);
            i = 15;
            str2 = str3;
            i2 = iK;
            z = zV;
        } else {
            boolean z2 = true;
            int i3 = 0;
            int iN = 0;
            boolean zE = false;
            String str4 = null;
            String str5 = null;
            while (z2) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z2 = false;
                } else if (iY == 0) {
                    iN = zk5VarB.n(emvVar, 0);
                    i3 |= 1;
                } else if (iY == 1) {
                    zE = zk5VarB.E(emvVar, 1);
                    i3 |= 2;
                } else if (iY == 2) {
                    str5 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                    i3 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    str4 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                    i3 |= 8;
                }
            }
            str = str4;
            i = i3;
            str2 = str5;
            i2 = iN;
            z = zE;
        }
        zk5VarB.a(emvVar);
        return new ica(i, i2, str2, str, z);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ica icaVar = (ica) obj;
        icaVar.getClass();
        String str = icaVar.d;
        String str2 = icaVar.c;
        boolean z = icaVar.b;
        int i = icaVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || i != 0) {
            bl5VarB.B(0, i, emvVar);
        }
        if (bl5VarB.e(emvVar) || z) {
            bl5VarB.j(emvVar, 1, z);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str);
        }
        bl5VarB.a(emvVar);
    }
}
