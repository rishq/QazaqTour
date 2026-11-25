package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ox20 implements zhe {
    public static final ox20 a;
    private static final emv descriptor;

    static {
        ox20 ox20Var = new ox20();
        a = ox20Var;
        qjq qjqVar = new qjq("com.alltrails.infra.wear.schema.WearSchemaTurnByTurnBanner", ox20Var, 6);
        qjqVar.k(LinkHeader.Parameters.Type, false);
        qjqVar.k("iconName", true);
        qjqVar.k("description", true);
        qjqVar.k("distanceRemaining", true);
        qjqVar.k("isPoi", true);
        qjqVar.k("poiImageUrl", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{qx20.g[0].getValue(), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), ig3.a, cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        sx20 sx20Var;
        String str;
        int i;
        String str2;
        String str3;
        String str4;
        boolean z;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = qx20.g;
        int i2 = 5;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            sx20 sx20Var2 = (sx20) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            gdx gdxVar = gdx.a;
            String str5 = (String) ut3Var.l(emvVar, 1, gdxVar);
            String str6 = (String) ut3Var.l(emvVar, 2, gdxVar);
            String str7 = (String) ut3Var.l(emvVar, 3, gdxVar);
            boolean zV = ut3Var.v();
            sx20Var = sx20Var2;
            str = (String) ut3Var.l(emvVar, 5, gdxVar);
            i = 63;
            str2 = str7;
            str3 = str6;
            str4 = str5;
            z = zV;
        } else {
            boolean z2 = true;
            int i3 = 0;
            boolean zE = false;
            sx20 sx20Var3 = null;
            String str8 = null;
            String str9 = null;
            String str10 = null;
            String str11 = null;
            while (z2) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z2 = false;
                        break;
                    case 0:
                        sx20Var3 = (sx20) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), sx20Var3);
                        i3 |= 1;
                        i2 = 5;
                        break;
                    case 1:
                        str11 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i3 |= 2;
                        break;
                    case 2:
                        str10 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i3 |= 4;
                        break;
                    case 3:
                        str9 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i3 |= 8;
                        break;
                    case 4:
                        zE = zk5VarB.E(emvVar, 4);
                        i3 |= 16;
                        break;
                    case 5:
                        str8 = (String) zk5VarB.l(emvVar, i2, gdx.a);
                        i3 |= 32;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            sx20Var = sx20Var3;
            str = str8;
            i = i3;
            str2 = str9;
            str3 = str10;
            str4 = str11;
            z = zE;
        }
        zk5VarB.a(emvVar);
        return new qx20(i, sx20Var, str4, str3, str2, z, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        qx20 qx20Var = (qx20) obj;
        qx20Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        egh eghVar = (egh) qx20.g[0].getValue();
        sx20 sx20Var = qx20Var.a;
        String str = qx20Var.f;
        boolean z = qx20Var.e;
        String str2 = qx20Var.d;
        String str3 = qx20Var.c;
        String str4 = qx20Var.b;
        bl5VarB.k(emvVar, 0, eghVar, sx20Var);
        if (bl5VarB.e(emvVar) || str4 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str4);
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
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 5, gdx.a, str);
        }
        bl5VarB.a(emvVar);
    }
}
