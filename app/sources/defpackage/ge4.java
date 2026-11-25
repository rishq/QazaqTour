package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ge4 implements zhe {
    public static final ge4 a;
    private static final emv descriptor;

    static {
        ge4 ge4Var = new ge4();
        a = ge4Var;
        qjq qjqVar = new qjq("com.alltrails.shared.challenges.data.responses.ChallengeMetadataApiResponse", ge4Var, 12);
        qjqVar.k("id", false);
        qjqVar.k("uid", false);
        qjqVar.k(LinkHeader.Parameters.Title, false);
        qjqVar.k("subtitle", false);
        qjqVar.k("logoUrl", false);
        qjqVar.k("status", false);
        qjqVar.k("startsOn", false);
        qjqVar.k("endsOn", false);
        qjqVar.k("userProgress", false);
        qjqVar.k("socialProof", true);
        qjqVar.k("shareUrl", true);
        qjqVar.k("sponsor", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = ze4.m;
        gdx gdxVar = gdx.a;
        return new egh[]{ojj.a, gdxVar, gdxVar, gdxVar, gdxVar, xvhVarArr[5].getValue(), gdxVar, gdxVar, ue4.a, cn3.V(ie4.a), cn3.V(gdxVar), cn3.V(le4.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        se4 se4Var;
        ne4 ne4Var;
        ye4 ye4Var;
        String str;
        ke4 ke4Var;
        int i;
        String str2;
        long j;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = ze4.m;
        int i2 = 10;
        Object obj = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            String strB = ut3Var.B();
            String strB2 = ut3Var.B();
            String strB3 = ut3Var.B();
            String strB4 = ut3Var.B();
            se4 se4Var2 = (se4) ut3Var.A(emvVar, 5, (egh) xvhVarArr[5].getValue(), null);
            String strB5 = ut3Var.B();
            String strB6 = ut3Var.B();
            ye4 ye4Var2 = (ye4) ut3Var.A(emvVar, 8, ue4.a, null);
            ke4 ke4Var2 = (ke4) ut3Var.l(emvVar, 9, ie4.a);
            String str8 = (String) ut3Var.l(emvVar, 10, gdx.a);
            se4Var = se4Var2;
            ne4Var = (ne4) ut3Var.l(emvVar, 11, le4.a);
            ye4Var = ye4Var2;
            str = str8;
            ke4Var = ke4Var2;
            i = 4095;
            str2 = strB5;
            j = jO;
            str3 = strB;
            str4 = strB2;
            str5 = strB3;
            str6 = strB4;
            str7 = strB6;
        } else {
            boolean z = true;
            int i3 = 0;
            ye4 ye4Var3 = null;
            String str9 = null;
            ke4 ke4Var3 = null;
            String strJ = null;
            String strJ2 = null;
            String strJ3 = null;
            String strJ4 = null;
            String strJ5 = null;
            String strJ6 = null;
            long jR = 0;
            se4 se4Var3 = null;
            ne4 ne4Var2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        jR = zk5VarB.r(emvVar, 0);
                        i3 |= 1;
                        i2 = 10;
                        obj = null;
                        break;
                    case 1:
                        strJ2 = zk5VarB.j(emvVar, 1);
                        i3 |= 2;
                        i2 = 10;
                        obj = null;
                        break;
                    case 2:
                        strJ3 = zk5VarB.j(emvVar, 2);
                        i3 |= 4;
                        i2 = 10;
                        obj = null;
                        break;
                    case 3:
                        strJ4 = zk5VarB.j(emvVar, 3);
                        i3 |= 8;
                        i2 = 10;
                        obj = null;
                        break;
                    case 4:
                        strJ5 = zk5VarB.j(emvVar, 4);
                        i3 |= 16;
                        i2 = 10;
                        obj = null;
                        break;
                    case 5:
                        se4Var3 = (se4) zk5VarB.A(emvVar, 5, (egh) xvhVarArr[5].getValue(), se4Var3);
                        i3 |= 32;
                        i2 = 10;
                        obj = null;
                        break;
                    case 6:
                        strJ = zk5VarB.j(emvVar, 6);
                        i3 |= 64;
                        i2 = 10;
                        obj = null;
                        break;
                    case 7:
                        strJ6 = zk5VarB.j(emvVar, 7);
                        i3 |= 128;
                        i2 = 10;
                        obj = null;
                        break;
                    case 8:
                        ye4Var3 = (ye4) zk5VarB.A(emvVar, 8, ue4.a, ye4Var3);
                        i3 |= 256;
                        i2 = 10;
                        obj = null;
                        break;
                    case 9:
                        ke4Var3 = (ke4) zk5VarB.l(emvVar, 9, ie4.a);
                        i3 |= 512;
                        obj = null;
                        break;
                    case 10:
                        str9 = (String) zk5VarB.l(emvVar, i2, gdx.a);
                        i3 |= 1024;
                        obj = null;
                        break;
                    case 11:
                        ne4Var2 = (ne4) zk5VarB.l(emvVar, 11, le4.a);
                        i3 |= 2048;
                        obj = null;
                        break;
                    default:
                        lr6.g(iY);
                        return obj;
                }
            }
            se4Var = se4Var3;
            ne4Var = ne4Var2;
            ye4Var = ye4Var3;
            str = str9;
            ke4Var = ke4Var3;
            i = i3;
            str2 = strJ;
            j = jR;
            str3 = strJ2;
            str4 = strJ3;
            str5 = strJ4;
            str6 = strJ5;
            str7 = strJ6;
        }
        zk5VarB.a(emvVar);
        return new ze4(i, j, str3, str4, str5, str6, se4Var, str2, str7, ye4Var, ke4Var, str, ne4Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ze4 ze4Var = (ze4) obj;
        ze4Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = ze4.m;
        long j = ze4Var.a;
        ne4 ne4Var = ze4Var.l;
        String str = ze4Var.k;
        ke4 ke4Var = ze4Var.j;
        bl5VarB.g(emvVar, 0, j);
        bl5VarB.p(emvVar, 1, ze4Var.b);
        bl5VarB.p(emvVar, 2, ze4Var.c);
        bl5VarB.p(emvVar, 3, ze4Var.d);
        bl5VarB.p(emvVar, 4, ze4Var.e);
        bl5VarB.k(emvVar, 5, (egh) xvhVarArr[5].getValue(), ze4Var.f);
        bl5VarB.p(emvVar, 6, ze4Var.g);
        bl5VarB.p(emvVar, 7, ze4Var.h);
        bl5VarB.k(emvVar, 8, ue4.a, ze4Var.i);
        if (bl5VarB.e(emvVar) || ke4Var != null) {
            bl5VarB.q(emvVar, 9, ie4.a, ke4Var);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 10, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || ne4Var != null) {
            bl5VarB.q(emvVar, 11, le4.a, ne4Var);
        }
        bl5VarB.a(emvVar);
    }
}
