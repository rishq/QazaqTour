package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class wkp implements zhe {
    public static final wkp a;
    private static final emv descriptor;

    static {
        wkp wkpVar = new wkp();
        a = wkpVar;
        qjq qjqVar = new qjq("com.qazaqtour.parks.passport.data.model.ParkStampItemApiResponse", wkpVar, 6);
        qjqVar.k("parkId", true);
        qjqVar.k("parkName", true);
        qjqVar.k("assetName", true);
        qjqVar.k("atMapIds", true);
        qjqVar.k("visited", true);
        qjqVar.k("shareAssetOrder", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = ykp.g;
        egh eghVarV = cn3.V(ojj.a);
        gdx gdxVar = gdx.a;
        return new egh[]{eghVarV, cn3.V(gdxVar), cn3.V(gdxVar), cn3.V((egh) xvhVarArr[3].getValue()), cn3.V(ig3.a), cn3.V(sug.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        Long l;
        Integer num;
        Boolean bool;
        String str;
        int i;
        String str2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = ykp.g;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            Long l2 = (Long) ut3Var.l(emvVar, 0, ojj.a);
            gdx gdxVar = gdx.a;
            String str3 = (String) ut3Var.l(emvVar, 1, gdxVar);
            String str4 = (String) ut3Var.l(emvVar, 2, gdxVar);
            List list2 = (List) ut3Var.l(emvVar, 3, (egh) xvhVarArr[3].getValue());
            Boolean bool2 = (Boolean) ut3Var.l(emvVar, 4, ig3.a);
            list = list2;
            l = l2;
            num = (Integer) ut3Var.l(emvVar, 5, sug.a);
            bool = bool2;
            str = str4;
            i = 63;
            str2 = str3;
        } else {
            Object obj = null;
            List list3 = null;
            Long l3 = null;
            Integer num2 = null;
            Boolean bool3 = null;
            String str5 = null;
            String str6 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        l3 = (Long) zk5VarB.l(emvVar, 0, ojj.a);
                        i2 |= 1;
                        break;
                    case 1:
                        str6 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i2 |= 2;
                        break;
                    case 2:
                        str5 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i2 |= 4;
                        continue;
                    case 3:
                        list3 = (List) zk5VarB.l(emvVar, 3, (egh) xvhVarArr[3].getValue());
                        i2 |= 8;
                        continue;
                    case 4:
                        bool3 = (Boolean) zk5VarB.l(emvVar, 4, ig3.a);
                        i2 |= 16;
                        continue;
                    case 5:
                        num2 = (Integer) zk5VarB.l(emvVar, 5, sug.a);
                        i2 |= 32;
                        continue;
                    default:
                        lr6.g(iY);
                        return obj;
                }
                obj = null;
            }
            list = list3;
            l = l3;
            num = num2;
            bool = bool3;
            str = str5;
            i = i2;
            str2 = str6;
        }
        zk5VarB.a(emvVar);
        return new ykp(i, l, str2, str, list, bool, num);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ykp ykpVar = (ykp) obj;
        ykpVar.getClass();
        Integer num = ykpVar.f;
        Boolean bool = ykpVar.e;
        List list = ykpVar.d;
        String str = ykpVar.c;
        String str2 = ykpVar.b;
        Long l = ykpVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = ykp.g;
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 0, ojj.a, l);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 3, (egh) xvhVarArr[3].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || bool != null) {
            bl5VarB.q(emvVar, 4, ig3.a, bool);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 5, sug.a, num);
        }
        bl5VarB.a(emvVar);
    }
}
