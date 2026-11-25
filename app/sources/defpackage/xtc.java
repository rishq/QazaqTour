package defpackage;

import com.appsflyer.AdRevenueScheme;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xtc implements zhe {
    public static final xtc a;
    private static final emv descriptor;

    static {
        xtc xtcVar = new xtc();
        a = xtcVar;
        qjq qjqVar = new qjq("com.qazaqtour.feature.pets.data.retrofit.FetchTaggedPetsResponse.PhotoLocationResponse", xtcVar, 6);
        qjqVar.k("postalCode", true);
        qjqVar.k("city", true);
        qjqVar.k("region", true);
        qjqVar.k(AdRevenueScheme.COUNTRY, true);
        qjqVar.k("latitude", true);
        qjqVar.k("longitude", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        egh eghVarV = cn3.V(gdxVar);
        egh eghVarV2 = cn3.V(gdxVar);
        egh eghVarV3 = cn3.V(gdxVar);
        egh eghVarV4 = cn3.V(gdxVar);
        ql9 ql9Var = ql9.a;
        return new egh[]{eghVarV, eghVarV2, eghVarV3, eghVarV4, cn3.V(ql9Var), cn3.V(ql9Var)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        Double d;
        int i;
        Double d2;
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
            ql9 ql9Var = ql9.a;
            Double d3 = (Double) ut3Var.l(emvVar, 4, ql9Var);
            str = str8;
            d = (Double) ut3Var.l(emvVar, 5, ql9Var);
            i = 63;
            d2 = d3;
            str2 = str7;
            str3 = str6;
            str4 = str5;
        } else {
            String str9 = null;
            Double d4 = null;
            Double d5 = null;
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
                        break;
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
                        break;
                    case 3:
                        str9 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i2 |= 8;
                        break;
                    case 4:
                        d5 = (Double) zk5VarB.l(emvVar, 4, ql9.a);
                        i2 |= 16;
                        break;
                    case 5:
                        d4 = (Double) zk5VarB.l(emvVar, 5, ql9.a);
                        i2 |= 32;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            str = str9;
            d = d4;
            i = i2;
            d2 = d5;
            str2 = str10;
            str3 = str11;
            str4 = str12;
        }
        zk5VarB.a(emvVar);
        return new ztc(i, str4, str3, str2, str, d2, d);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ztc ztcVar = (ztc) obj;
        ztcVar.getClass();
        Double d = ztcVar.f;
        Double d2 = ztcVar.e;
        String str = ztcVar.d;
        String str2 = ztcVar.c;
        String str3 = ztcVar.b;
        String str4 = ztcVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || str4 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str4);
        }
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || d2 != null) {
            bl5VarB.q(emvVar, 4, ql9.a, d2);
        }
        if (bl5VarB.e(emvVar) || d != null) {
            bl5VarB.q(emvVar, 5, ql9.a, d);
        }
        bl5VarB.a(emvVar);
    }
}
