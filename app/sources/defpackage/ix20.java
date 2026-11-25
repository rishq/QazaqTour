package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ix20 implements zhe {
    public static final ix20 a;
    private static final emv descriptor;

    static {
        ix20 ix20Var = new ix20();
        a = ix20Var;
        qjq qjqVar = new qjq("com.qazaqtour.infra.wear.schema.WearSchemaTrailAttribute", ix20Var, 6);
        qjqVar.k("attributeType", false);
        qjqVar.k("trailRowId", true);
        qjqVar.k("uid", true);
        qjqVar.k("name", true);
        qjqVar.k("isActive", true);
        qjqVar.k("sortOrder", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, ojj.a, cn3.V(gdxVar), cn3.V(gdxVar), ig3.a, sug.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int iK;
        String str;
        String str2;
        String str3;
        long j;
        boolean z;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            long jO = ut3Var.o();
            gdx gdxVar = gdx.a;
            String str4 = (String) ut3Var.l(emvVar, 2, gdxVar);
            String str5 = (String) ut3Var.l(emvVar, 3, gdxVar);
            boolean zV = ut3Var.v();
            iK = ut3Var.k();
            str = str5;
            str2 = str4;
            str3 = strB;
            j = jO;
            z = zV;
            i = 63;
        } else {
            boolean z2 = true;
            boolean zE = false;
            int i2 = 0;
            String str6 = null;
            String strJ = null;
            long jR = 0;
            int iN = 0;
            String str7 = null;
            while (z2) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z2 = false;
                        break;
                    case 0:
                        strJ = zk5VarB.j(emvVar, 0);
                        i2 |= 1;
                        break;
                    case 1:
                        jR = zk5VarB.r(emvVar, 1);
                        i2 |= 2;
                        break;
                    case 2:
                        str6 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i2 |= 4;
                        break;
                    case 3:
                        str7 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i2 |= 8;
                        break;
                    case 4:
                        zE = zk5VarB.E(emvVar, 4);
                        i2 |= 16;
                        break;
                    case 5:
                        iN = zk5VarB.n(emvVar, 5);
                        i2 |= 32;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            iK = iN;
            str = str7;
            str2 = str6;
            str3 = strJ;
            j = jR;
            z = zE;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new kx20(i, str3, j, str2, str, z, iK);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        kx20 kx20Var = (kx20) obj;
        kx20Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        String str = kx20Var.a;
        int i = kx20Var.f;
        boolean z = kx20Var.e;
        String str2 = kx20Var.d;
        String str3 = kx20Var.c;
        long j = kx20Var.b;
        bl5VarB.p(emvVar, 0, str);
        if (bl5VarB.e(emvVar) || j != 0) {
            bl5VarB.g(emvVar, 1, j);
        }
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || z) {
            bl5VarB.j(emvVar, 4, z);
        }
        if (bl5VarB.e(emvVar) || i != 0) {
            bl5VarB.B(5, i, emvVar);
        }
        bl5VarB.a(emvVar);
    }
}
