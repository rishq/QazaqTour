package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class jsa implements zhe {
    public static final jsa a;
    private static final emv descriptor;

    static {
        jsa jsaVar = new jsa();
        a = jsaVar;
        qjq qjqVar = new qjq("io.embrace.android.embracesdk.internal.payload.EnvelopeMetadata", jsaVar, 6);
        qjqVar.k("user_id", true);
        qjqVar.k("email", true);
        qjqVar.k("username", true);
        qjqVar.k("personas", true);
        qjqVar.k("timezone_description", true);
        qjqVar.k("locale", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = lsa.g;
        gdx gdxVar = gdx.a;
        return new egh[]{cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V((egh) xvhVarArr[3].getValue()), cn3.V(gdxVar), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Set set;
        String str;
        int i;
        String str2;
        String str3;
        String str4;
        String str5;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = lsa.g;
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            String str6 = (String) ut3Var.l(emvVar, 0, gdxVar);
            String str7 = (String) ut3Var.l(emvVar, 1, gdxVar);
            String str8 = (String) ut3Var.l(emvVar, 2, gdxVar);
            Set set2 = (Set) ut3Var.l(emvVar, 3, (egh) xvhVarArr[3].getValue());
            String str9 = (String) ut3Var.l(emvVar, 4, gdxVar);
            set = set2;
            str = (String) ut3Var.l(emvVar, 5, gdxVar);
            i = 63;
            str2 = str9;
            str3 = str8;
            str4 = str7;
            str5 = str6;
        } else {
            Object obj = null;
            Set set3 = null;
            String str10 = null;
            String str11 = null;
            String str12 = null;
            String str13 = null;
            String str14 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        str14 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                        i2 |= 1;
                        obj = null;
                        break;
                    case 1:
                        str13 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i2 |= 2;
                        break;
                    case 2:
                        str12 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i2 |= 4;
                        break;
                    case 3:
                        set3 = (Set) zk5VarB.l(emvVar, 3, (egh) xvhVarArr[3].getValue());
                        i2 |= 8;
                        break;
                    case 4:
                        str11 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i2 |= 16;
                        break;
                    case 5:
                        str10 = (String) zk5VarB.l(emvVar, 5, gdx.a);
                        i2 |= 32;
                        break;
                    default:
                        lr6.g(iY);
                        return obj;
                }
            }
            set = set3;
            str = str10;
            i = i2;
            str2 = str11;
            str3 = str12;
            str4 = str13;
            str5 = str14;
        }
        zk5VarB.a(emvVar);
        return new lsa(i, str5, str4, str3, set, str2, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        lsa lsaVar = (lsa) obj;
        lsaVar.getClass();
        String str = lsaVar.f;
        String str2 = lsaVar.e;
        Set set = lsaVar.d;
        String str3 = lsaVar.c;
        String str4 = lsaVar.b;
        String str5 = lsaVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = lsa.g;
        if (bl5VarB.e(emvVar) || str5 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str5);
        }
        if (bl5VarB.e(emvVar) || str4 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str4);
        }
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || set != null) {
            bl5VarB.q(emvVar, 3, (egh) xvhVarArr[3].getValue(), set);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 4, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 5, gdx.a, str);
        }
        bl5VarB.a(emvVar);
    }
}
