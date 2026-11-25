package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class nu1 implements zhe {
    public static final nu1 a;
    private static final emv descriptor;

    static {
        nu1 nu1Var = new nu1();
        a = nu1Var;
        qjq qjqVar = new qjq("com.qazaqtour.landmark.lens.data.model.ArFinderLandmarkResponseApiModel.Poi", nu1Var, 9);
        qjqVar.k("id", false);
        qjqVar.k("name", false);
        qjqVar.k("elevation", false);
        qjqVar.k("latitude", false);
        qjqVar.k("longitude", false);
        qjqVar.k("poiType", false);
        qjqVar.k("poiTypeLabel", false);
        qjqVar.k("popularity", false);
        qjqVar.k("parent", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        egh eghVarV = cn3.V(ojj.a);
        gdx gdxVar = gdx.a;
        egh eghVarV2 = cn3.V(gdxVar);
        ql9 ql9Var = ql9.a;
        return new egh[]{eghVarV, eghVarV2, cn3.V(ql9Var), cn3.V(ql9Var), cn3.V(ql9Var), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(ql9Var), cn3.V(pu1.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int i;
        Long l;
        Double d;
        String str;
        String str2;
        Double d2;
        ru1 ru1Var;
        Double d3;
        Double d4;
        String str3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        boolean z = false;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            Long l2 = (Long) ut3Var.l(emvVar, 0, ojj.a);
            gdx gdxVar = gdx.a;
            String str4 = (String) ut3Var.l(emvVar, 1, gdxVar);
            ql9 ql9Var = ql9.a;
            Double d5 = (Double) ut3Var.l(emvVar, 2, ql9Var);
            Double d6 = (Double) ut3Var.l(emvVar, 3, ql9Var);
            Double d7 = (Double) ut3Var.l(emvVar, 4, ql9Var);
            String str5 = (String) ut3Var.l(emvVar, 5, gdxVar);
            String str6 = (String) ut3Var.l(emvVar, 6, gdxVar);
            l = l2;
            d = (Double) ut3Var.l(emvVar, 7, ql9Var);
            str = str6;
            str2 = str5;
            d2 = d6;
            ru1Var = (ru1) ut3Var.l(emvVar, 8, pu1.a);
            d3 = d7;
            d4 = d5;
            str3 = str4;
            i = 511;
        } else {
            boolean z2 = true;
            int i2 = 0;
            Long l3 = null;
            Double d8 = null;
            String str7 = null;
            String str8 = null;
            Double d9 = null;
            ru1 ru1Var2 = null;
            Double d10 = null;
            Double d11 = null;
            String str9 = null;
            while (z2) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z2 = z;
                        continue;
                    case 0:
                        i2 |= 1;
                        l3 = (Long) zk5VarB.l(emvVar, 0, ojj.a);
                        z = false;
                        continue;
                    case 1:
                        str9 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i2 |= 2;
                        break;
                    case 2:
                        d11 = (Double) zk5VarB.l(emvVar, 2, ql9.a);
                        i2 |= 4;
                        break;
                    case 3:
                        d9 = (Double) zk5VarB.l(emvVar, 3, ql9.a);
                        i2 |= 8;
                        break;
                    case 4:
                        d10 = (Double) zk5VarB.l(emvVar, 4, ql9.a);
                        i2 |= 16;
                        break;
                    case 5:
                        str8 = (String) zk5VarB.l(emvVar, 5, gdx.a);
                        i2 |= 32;
                        break;
                    case 6:
                        str7 = (String) zk5VarB.l(emvVar, 6, gdx.a);
                        i2 |= 64;
                        break;
                    case 7:
                        d8 = (Double) zk5VarB.l(emvVar, 7, ql9.a);
                        i2 |= 128;
                        break;
                    case 8:
                        ru1Var2 = (ru1) zk5VarB.l(emvVar, 8, pu1.a);
                        i2 |= 256;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
                z = false;
            }
            i = i2;
            l = l3;
            d = d8;
            str = str7;
            str2 = str8;
            d2 = d9;
            ru1Var = ru1Var2;
            d3 = d10;
            d4 = d11;
            str3 = str9;
        }
        zk5VarB.a(emvVar);
        return new su1(i, l, str3, d4, d2, d3, str2, str, d, ru1Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        su1 su1Var = (su1) obj;
        su1Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.q(emvVar, 0, ojj.a, su1Var.a);
        gdx gdxVar = gdx.a;
        bl5VarB.q(emvVar, 1, gdxVar, su1Var.b);
        ql9 ql9Var = ql9.a;
        bl5VarB.q(emvVar, 2, ql9Var, su1Var.c);
        bl5VarB.q(emvVar, 3, ql9Var, su1Var.d);
        bl5VarB.q(emvVar, 4, ql9Var, su1Var.e);
        bl5VarB.q(emvVar, 5, gdxVar, su1Var.f);
        bl5VarB.q(emvVar, 6, gdxVar, su1Var.g);
        bl5VarB.q(emvVar, 7, ql9Var, su1Var.h);
        bl5VarB.q(emvVar, 8, pu1.a, su1Var.i);
        bl5VarB.a(emvVar);
    }
}
