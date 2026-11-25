package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l2u implements zhe {
    public static final l2u a;
    private static final emv descriptor;

    static {
        l2u l2uVar = new l2u();
        a = l2uVar;
        qjq qjqVar = new qjq("com.alltrails.byot.data.model.response.RoutePhotoTourResponseApiModel.UserResponseApiModel", l2uVar, 3);
        qjqVar.k("id", false);
        qjqVar.k("firstName", false);
        qjqVar.k("lastName", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{ojj.a, cn3.V(gdxVar), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        int i;
        String str2;
        long j;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            gdx gdxVar = gdx.a;
            String str3 = (String) ut3Var.l(emvVar, 1, gdxVar);
            str = (String) ut3Var.l(emvVar, 2, gdxVar);
            i = 7;
            str2 = str3;
            j = jO;
        } else {
            boolean z = true;
            long jR = 0;
            String str4 = null;
            String str5 = null;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    jR = zk5VarB.r(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    str5 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    str4 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                    i2 |= 4;
                }
            }
            str = str4;
            i = i2;
            str2 = str5;
            j = jR;
        }
        zk5VarB.a(emvVar);
        return new n2u(j, str2, str, i);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        n2u n2uVar = (n2u) obj;
        n2uVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.g(emvVar, 0, n2uVar.a);
        gdx gdxVar = gdx.a;
        bl5VarB.q(emvVar, 1, gdxVar, n2uVar.b);
        bl5VarB.q(emvVar, 2, gdxVar, n2uVar.c);
        bl5VarB.a(emvVar);
    }
}
