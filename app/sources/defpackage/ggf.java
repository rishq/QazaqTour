package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ggf implements zhe {
    public static final ggf a;
    private static final emv descriptor;

    static {
        ggf ggfVar = new ggf();
        a = ggfVar;
        qjq qjqVar = new qjq("com.qazaqtour.guides.data.landing.GuidesLocationParkApiModel.ParkGuideApiModel", ggfVar, 6);
        qjqVar.k("ID", false);
        qjqVar.k("name", false);
        qjqVar.k("name_with_formatting", false);
        qjqVar.k("photo_url", false);
        qjqVar.k("trail_count", false);
        qjqVar.k("background_color", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        egh eghVarV = cn3.V(ojj.a);
        gdx gdxVar = gdx.a;
        return new egh[]{eghVarV, cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(sug.a), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Long l;
        String str;
        String str2;
        Integer num;
        String str3;
        String str4;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            Long l2 = (Long) ut3Var.l(emvVar, 0, ojj.a);
            gdx gdxVar = gdx.a;
            String str5 = (String) ut3Var.l(emvVar, 1, gdxVar);
            String str6 = (String) ut3Var.l(emvVar, 2, gdxVar);
            String str7 = (String) ut3Var.l(emvVar, 3, gdxVar);
            Integer num2 = (Integer) ut3Var.l(emvVar, 4, sug.a);
            l = l2;
            str = (String) ut3Var.l(emvVar, 5, gdxVar);
            str2 = str7;
            num = num2;
            str3 = str6;
            str4 = str5;
            i = 63;
        } else {
            Long l3 = null;
            String str8 = null;
            String str9 = null;
            Integer num3 = null;
            String str10 = null;
            String str11 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        l3 = (Long) zk5VarB.l(emvVar, 0, ojj.a);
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
                        num3 = (Integer) zk5VarB.l(emvVar, 4, sug.a);
                        i2 |= 16;
                        break;
                    case 5:
                        str8 = (String) zk5VarB.l(emvVar, 5, gdx.a);
                        i2 |= 32;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            l = l3;
            str = str8;
            str2 = str9;
            num = num3;
            str3 = str10;
            str4 = str11;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new igf(i, l, str4, str3, str2, num, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        igf igfVar = (igf) obj;
        igfVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.q(emvVar, 0, ojj.a, igfVar.a);
        gdx gdxVar = gdx.a;
        bl5VarB.q(emvVar, 1, gdxVar, igfVar.b);
        bl5VarB.q(emvVar, 2, gdxVar, igfVar.c);
        bl5VarB.q(emvVar, 3, gdxVar, igfVar.d);
        bl5VarB.q(emvVar, 4, sug.a, igfVar.e);
        bl5VarB.q(emvVar, 5, gdxVar, igfVar.f);
        bl5VarB.a(emvVar);
    }
}
