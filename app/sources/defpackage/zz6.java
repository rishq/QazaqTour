package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zz6 implements zhe {
    public static final zz6 a;
    private static final emv descriptor;

    static {
        zz6 zz6Var = new zz6();
        a = zz6Var;
        qjq qjqVar = new qjq("com.qazaqtour.route.directions.data.model.CueApiModel", zz6Var, 6);
        qjqVar.k("latitude", false);
        qjqVar.k("longitude", false);
        qjqVar.k("cueType", false);
        qjqVar.k("cueId", true);
        qjqVar.k("directionDescription", true);
        qjqVar.k("distanceFromStartMeters", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        egh eghVarV = cn3.V(ojj.a);
        egh eghVarV2 = cn3.V(gdxVar);
        ql9 ql9Var = ql9.a;
        return new egh[]{ql9Var, ql9Var, gdxVar, eghVarV, eghVarV2, ql9Var};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int i;
        Long l;
        String str;
        double d;
        double d2;
        String str2;
        double dS;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            double dS2 = ut3Var.s();
            double dS3 = ut3Var.s();
            String strB = ut3Var.B();
            i = 63;
            l = (Long) ut3Var.l(emvVar, 3, ojj.a);
            str = (String) ut3Var.l(emvVar, 4, gdx.a);
            d = dS2;
            d2 = dS3;
            str2 = strB;
            dS = ut3Var.s();
        } else {
            boolean z = true;
            double dG = 0.0d;
            double dG2 = 0.0d;
            double dG3 = 0.0d;
            Long l2 = null;
            String str3 = null;
            String strJ = null;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        dG = zk5VarB.G(emvVar, 0);
                        i2 |= 1;
                        break;
                    case 1:
                        dG2 = zk5VarB.G(emvVar, 1);
                        i2 |= 2;
                        break;
                    case 2:
                        strJ = zk5VarB.j(emvVar, 2);
                        i2 |= 4;
                        break;
                    case 3:
                        l2 = (Long) zk5VarB.l(emvVar, 3, ojj.a);
                        i2 |= 8;
                        break;
                    case 4:
                        str3 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i2 |= 16;
                        break;
                    case 5:
                        dG3 = zk5VarB.G(emvVar, 5);
                        i2 |= 32;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            i = i2;
            l = l2;
            str = str3;
            d = dG;
            d2 = dG2;
            str2 = strJ;
            dS = dG3;
        }
        zk5VarB.a(emvVar);
        return new b07(i, d, d2, str2, l, str, dS);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        b07 b07Var = (b07) obj;
        b07Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        double d = b07Var.a;
        String str = b07Var.e;
        Long l = b07Var.d;
        bl5VarB.l(emvVar, 0, d);
        bl5VarB.l(emvVar, 1, b07Var.b);
        bl5VarB.p(emvVar, 2, b07Var.c);
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 3, ojj.a, l);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 4, gdx.a, str);
        }
        bl5VarB.l(emvVar, 5, b07Var.f);
        bl5VarB.a(emvVar);
    }
}
