package defpackage;

import io.ktor.http.LinkHeader;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class tna implements zhe {
    public static final tna a;
    private static final emv descriptor;

    static {
        tna tnaVar = new tna();
        a = tnaVar;
        qjq qjqVar = new qjq("com.qazaqtour.user.lists.data.service.EndpointUserListsByUuid.UserList", tnaVar, 10);
        qjqVar.k("id", false);
        qjqVar.k("name", true);
        qjqVar.k("description", true);
        qjqVar.k("order", true);
        qjqVar.k(LinkHeader.Parameters.Type, true);
        qjqVar.k("contentPrivacy", true);
        qjqVar.k("ownerId", true);
        qjqVar.k("user_id", true);
        qjqVar.k("isCollaborative", true);
        qjqVar.k("metadata", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        egh eghVarV = cn3.V(gdxVar);
        egh eghVarV2 = cn3.V(sug.a);
        egh eghVarV3 = cn3.V(gdxVar);
        egh eghVarV4 = cn3.V(gdxVar);
        egh eghVarV5 = cn3.V(nna.a);
        ojj ojjVar = ojj.a;
        return new egh[]{ojjVar, gdxVar, eghVarV, eghVarV2, eghVarV3, eghVarV4, ojjVar, ojjVar, ig3.a, eghVarV5};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        pna pnaVar;
        int i;
        String str;
        Integer num;
        String str2;
        String str3;
        long j;
        String str4;
        long j2;
        long j3;
        boolean z;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i2 = 9;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            String strB = ut3Var.B();
            gdx gdxVar = gdx.a;
            String str5 = (String) ut3Var.l(emvVar, 2, gdxVar);
            Integer num2 = (Integer) ut3Var.l(emvVar, 3, sug.a);
            String str6 = (String) ut3Var.l(emvVar, 4, gdxVar);
            String str7 = (String) ut3Var.l(emvVar, 5, gdxVar);
            long jO2 = ut3Var.o();
            long jO3 = ut3Var.o();
            boolean zV = ut3Var.v();
            str = str7;
            pnaVar = (pna) ut3Var.l(emvVar, 9, nna.a);
            i = 1023;
            num = num2;
            str2 = str6;
            str3 = str5;
            j = jO;
            str4 = strB;
            j2 = jO2;
            j3 = jO3;
            z = zV;
        } else {
            boolean z2 = true;
            boolean zE = false;
            long jR = 0;
            long jR2 = 0;
            long jR3 = 0;
            pna pnaVar2 = null;
            String str8 = null;
            Integer num3 = null;
            String str9 = null;
            String str10 = null;
            String strJ = null;
            int i3 = 0;
            while (z2) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z2 = false;
                        continue;
                    case 0:
                        jR = zk5VarB.r(emvVar, 0);
                        i3 |= 1;
                        break;
                    case 1:
                        strJ = zk5VarB.j(emvVar, 1);
                        i3 |= 2;
                        break;
                    case 2:
                        str10 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i3 |= 4;
                        break;
                    case 3:
                        num3 = (Integer) zk5VarB.l(emvVar, 3, sug.a);
                        i3 |= 8;
                        break;
                    case 4:
                        str9 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i3 |= 16;
                        break;
                    case 5:
                        str8 = (String) zk5VarB.l(emvVar, 5, gdx.a);
                        i3 |= 32;
                        break;
                    case 6:
                        jR2 = zk5VarB.r(emvVar, 6);
                        i3 |= 64;
                        break;
                    case 7:
                        jR3 = zk5VarB.r(emvVar, 7);
                        i3 |= 128;
                        break;
                    case 8:
                        zE = zk5VarB.E(emvVar, 8);
                        i3 |= 256;
                        break;
                    case 9:
                        pnaVar2 = (pna) zk5VarB.l(emvVar, i2, nna.a);
                        i3 |= 512;
                        continue;
                    default:
                        lr6.g(iY);
                        return null;
                }
                i2 = 9;
            }
            pnaVar = pnaVar2;
            i = i3;
            str = str8;
            num = num3;
            str2 = str9;
            str3 = str10;
            j = jR;
            str4 = strJ;
            j2 = jR2;
            j3 = jR3;
            z = zE;
        }
        zk5VarB.a(emvVar);
        return new vna(i, j, str4, str3, num, str2, str, j2, j3, z, pnaVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        vna vnaVar = (vna) obj;
        vnaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        long j = vnaVar.a;
        pna pnaVar = vnaVar.j;
        boolean z = vnaVar.i;
        long j2 = vnaVar.h;
        long j3 = vnaVar.g;
        String str = vnaVar.f;
        String str2 = vnaVar.e;
        Integer num = vnaVar.d;
        String str3 = vnaVar.c;
        String str4 = vnaVar.b;
        bl5VarB.g(emvVar, 0, j);
        if (bl5VarB.e(emvVar) || !Intrinsics.f(str4, "")) {
            bl5VarB.p(emvVar, 1, str4);
        }
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 3, sug.a, num);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 4, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 5, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || j3 != 0) {
            bl5VarB.g(emvVar, 6, j3);
        }
        if (bl5VarB.e(emvVar) || j2 != 0) {
            bl5VarB.g(emvVar, 7, j2);
        }
        if (bl5VarB.e(emvVar) || z) {
            bl5VarB.j(emvVar, 8, z);
        }
        if (bl5VarB.e(emvVar) || pnaVar != null) {
            bl5VarB.q(emvVar, 9, nna.a, pnaVar);
        }
        bl5VarB.a(emvVar);
    }
}
