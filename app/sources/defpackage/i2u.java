package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i2u implements zhe {
    public static final i2u a;
    private static final emv descriptor;

    static {
        i2u i2uVar = new i2u();
        a = i2uVar;
        qjq qjqVar = new qjq("com.alltrails.byot.data.model.response.RoutePhotoTourResponseApiModel.PhotoResponseApiModel", i2uVar, 3);
        qjqVar.k("id", false);
        qjqVar.k("photoHash", false);
        qjqVar.k("user", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{ojj.a, gdx.a, l2u.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        n2u n2uVar;
        int i;
        long j;
        String str;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            String strB = ut3Var.B();
            n2uVar = (n2u) ut3Var.A(emvVar, 2, l2u.a, null);
            i = 7;
            j = jO;
            str = strB;
        } else {
            boolean z = true;
            String strJ = null;
            long jR = 0;
            n2u n2uVar2 = null;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    jR = zk5VarB.r(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    strJ = zk5VarB.j(emvVar, 1);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    n2uVar2 = (n2u) zk5VarB.A(emvVar, 2, l2u.a, n2uVar2);
                    i2 |= 4;
                }
            }
            n2uVar = n2uVar2;
            i = i2;
            j = jR;
            str = strJ;
        }
        zk5VarB.a(emvVar);
        return new k2u(i, j, str, n2uVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        k2u k2uVar = (k2u) obj;
        k2uVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.g(emvVar, 0, k2uVar.a);
        bl5VarB.p(emvVar, 1, k2uVar.b);
        bl5VarB.k(emvVar, 2, l2u.a, k2uVar.c);
        bl5VarB.a(emvVar);
    }
}
