package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jg10 implements zhe {
    public static final jg10 a;
    private static final emv descriptor;

    static {
        jg10 jg10Var = new jg10();
        a = jg10Var;
        qjq qjqVar = new qjq("com.alltrails.infra.exports.model.UploadApiResponse.MapsApiResponse", jg10Var, 4);
        qjqVar.k("id", false);
        qjqVar.k("slug", false);
        qjqVar.k("name", false);
        qjqVar.k("presentationType", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{ojj.a, gdxVar, gdxVar, gdxVar};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String strJ;
        String strB;
        long j;
        String str;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            strJ = ut3Var.B();
            String strB2 = ut3Var.B();
            strB = ut3Var.B();
            j = jO;
            str = strB2;
            i = 15;
        } else {
            boolean z = true;
            int i2 = 0;
            long jR = 0;
            String strJ2 = null;
            strJ = null;
            String strJ3 = null;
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
                } else if (iY == 2) {
                    strJ3 = zk5VarB.j(emvVar, 2);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    strJ2 = zk5VarB.j(emvVar, 3);
                    i2 |= 8;
                }
            }
            strB = strJ2;
            j = jR;
            str = strJ3;
            i = i2;
        }
        String str2 = strJ;
        zk5VarB.a(emvVar);
        return new lg10(i, j, str2, str, strB);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        lg10 lg10Var = (lg10) obj;
        lg10Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.g(emvVar, 0, lg10Var.a);
        bl5VarB.p(emvVar, 1, lg10Var.b);
        bl5VarB.p(emvVar, 2, lg10Var.c);
        bl5VarB.p(emvVar, 3, lg10Var.d);
        bl5VarB.a(emvVar);
    }
}
