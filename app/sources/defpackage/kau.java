package defpackage;

import com.appsflyer.AdRevenueScheme;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kau implements zhe {
    public static final kau a;
    private static final emv descriptor;

    static {
        kau kauVar = new kau();
        a = kauVar;
        qjq qjqVar = new qjq("com.qazaqtour.byot.data.model.response.RoutingMetadataResponseApiModel.RouteMetadataResponseApiModel.Location", kauVar, 7);
        qjqVar.k("postalCode", false);
        qjqVar.k("city", false);
        qjqVar.k("region", false);
        qjqVar.k(AdRevenueScheme.COUNTRY, false);
        qjqVar.k("country_id", false);
        qjqVar.k("latitude", false);
        qjqVar.k("longitude", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        egh eghVarV = cn3.V(gdxVar);
        egh eghVarV2 = cn3.V(gdxVar);
        egh eghVarV3 = cn3.V(gdxVar);
        egh eghVarV4 = cn3.V(gdxVar);
        egh eghVarV5 = cn3.V(ojj.a);
        ql9 ql9Var = ql9.a;
        return new egh[]{eghVarV, eghVarV2, eghVarV3, eghVarV4, eghVarV5, cn3.V(ql9Var), cn3.V(ql9Var)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        Double d;
        Double d2;
        Long l;
        int i;
        String str2;
        String str3;
        String str4;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            String str5 = (String) ut3Var.l(emvVar, 0, gdxVar);
            String str6 = (String) ut3Var.l(emvVar, 1, gdxVar);
            String str7 = (String) ut3Var.l(emvVar, 2, gdxVar);
            String str8 = (String) ut3Var.l(emvVar, 3, gdxVar);
            Long l2 = (Long) ut3Var.l(emvVar, 4, ojj.a);
            ql9 ql9Var = ql9.a;
            Double d3 = (Double) ut3Var.l(emvVar, 5, ql9Var);
            str = str8;
            d = (Double) ut3Var.l(emvVar, 6, ql9Var);
            d2 = d3;
            l = l2;
            i = 127;
            str2 = str7;
            str3 = str6;
            str4 = str5;
        } else {
            Object obj = null;
            String str9 = null;
            Double d4 = null;
            Double d5 = null;
            Long l3 = null;
            String str10 = null;
            String str11 = null;
            String str12 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        str12 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                        i2 |= 1;
                        break;
                    case 1:
                        str11 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i2 |= 2;
                        break;
                    case 2:
                        str10 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i2 |= 4;
                        continue;
                    case 3:
                        str9 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i2 |= 8;
                        continue;
                    case 4:
                        l3 = (Long) zk5VarB.l(emvVar, 4, ojj.a);
                        i2 |= 16;
                        continue;
                    case 5:
                        d5 = (Double) zk5VarB.l(emvVar, 5, ql9.a);
                        i2 |= 32;
                        continue;
                    case 6:
                        d4 = (Double) zk5VarB.l(emvVar, 6, ql9.a);
                        i2 |= 64;
                        continue;
                    default:
                        lr6.g(iY);
                        return obj;
                }
                obj = null;
            }
            str = str9;
            d = d4;
            d2 = d5;
            l = l3;
            i = i2;
            str2 = str10;
            str3 = str11;
            str4 = str12;
        }
        zk5VarB.a(emvVar);
        return new mau(i, str4, str3, str2, str, l, d2, d);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        mau mauVar = (mau) obj;
        mauVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        gdx gdxVar = gdx.a;
        bl5VarB.q(emvVar, 0, gdxVar, mauVar.a);
        bl5VarB.q(emvVar, 1, gdxVar, mauVar.b);
        bl5VarB.q(emvVar, 2, gdxVar, mauVar.c);
        bl5VarB.q(emvVar, 3, gdxVar, mauVar.d);
        bl5VarB.q(emvVar, 4, ojj.a, mauVar.e);
        ql9 ql9Var = ql9.a;
        bl5VarB.q(emvVar, 5, ql9Var, mauVar.f);
        bl5VarB.q(emvVar, 6, ql9Var, mauVar.g);
        bl5VarB.a(emvVar);
    }
}
