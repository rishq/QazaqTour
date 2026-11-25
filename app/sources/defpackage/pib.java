package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pib implements zhe {
    public static final pib a;
    private static final emv descriptor;

    static {
        pib pibVar = new pib();
        a = pibVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.deeplink.navtypes.ExploreNavigation.Map", pibVar, 7);
        qjqVar.k("iamType", false);
        qjqVar.k("dynamicTooltip", false);
        qjqVar.k("activityUid", false);
        qjqVar.k("featureUid", false);
        qjqVar.k("suitabilityUid", false);
        qjqVar.k("parkSlug", false);
        qjqVar.k("parkId", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(ojj.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        Long l;
        int i;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            String str7 = (String) ut3Var.l(emvVar, 0, gdxVar);
            String str8 = (String) ut3Var.l(emvVar, 1, gdxVar);
            String str9 = (String) ut3Var.l(emvVar, 2, gdxVar);
            String str10 = (String) ut3Var.l(emvVar, 3, gdxVar);
            String str11 = (String) ut3Var.l(emvVar, 4, gdxVar);
            str = (String) ut3Var.l(emvVar, 5, gdxVar);
            l = (Long) ut3Var.l(emvVar, 6, ojj.a);
            i = 127;
            str2 = str10;
            str3 = str11;
            str4 = str9;
            str5 = str8;
            str6 = str7;
        } else {
            Object obj = null;
            String str12 = null;
            Long l2 = null;
            String str13 = null;
            String str14 = null;
            String str15 = null;
            String str16 = null;
            String str17 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        str17 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                        i2 |= 1;
                        break;
                    case 1:
                        str16 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i2 |= 2;
                        break;
                    case 2:
                        str15 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i2 |= 4;
                        continue;
                    case 3:
                        str13 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i2 |= 8;
                        continue;
                    case 4:
                        str14 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i2 |= 16;
                        continue;
                    case 5:
                        str12 = (String) zk5VarB.l(emvVar, 5, gdx.a);
                        i2 |= 32;
                        continue;
                    case 6:
                        l2 = (Long) zk5VarB.l(emvVar, 6, ojj.a);
                        i2 |= 64;
                        continue;
                    default:
                        lr6.g(iY);
                        return obj;
                }
                obj = null;
            }
            str = str12;
            l = l2;
            i = i2;
            str2 = str13;
            str3 = str14;
            str4 = str15;
            str5 = str16;
            str6 = str17;
        }
        zk5VarB.a(emvVar);
        return new rib(i, l, str6, str5, str4, str2, str3, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        rib ribVar = (rib) obj;
        ribVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        gdx gdxVar = gdx.a;
        bl5VarB.q(emvVar, 0, gdxVar, ribVar.b);
        bl5VarB.q(emvVar, 1, gdxVar, ribVar.c);
        bl5VarB.q(emvVar, 2, gdxVar, ribVar.d);
        bl5VarB.q(emvVar, 3, gdxVar, ribVar.e);
        bl5VarB.q(emvVar, 4, gdxVar, ribVar.f);
        bl5VarB.q(emvVar, 5, gdxVar, ribVar.g);
        bl5VarB.q(emvVar, 6, ojj.a, ribVar.h);
        bl5VarB.a(emvVar);
    }
}
