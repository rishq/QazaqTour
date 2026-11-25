package defpackage;

import io.ktor.http.LinkHeader;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mka implements zhe {
    public static final mka a;
    private static final emv descriptor;

    static {
        mka mkaVar = new mka();
        a = mkaVar;
        qjq qjqVar = new qjq("photoHero", mkaVar, 9);
        qjqVar.k("id", false);
        qjqVar.k("durationMs", true);
        qjqVar.k("theme", false);
        qjqVar.k("eyebrow", true);
        qjqVar.k("headline", true);
        qjqVar.k(a8k.MAP_MARKER_TYPE, false);
        qjqVar.k(LinkHeader.Parameters.Title, true);
        qjqVar.k("subtitle", true);
        qjqVar.k("stats", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = rka.j;
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, cn3.V(ojj.a), ola.a, cn3.V(gdxVar), cn3.V(gdxVar), aka.a, cn3.V(gdxVar), cn3.V(gdxVar), xvhVarArr[8].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        qla qlaVar;
        cka ckaVar;
        List list;
        int i;
        String str;
        String str2;
        String str3;
        String str4;
        Long l;
        String str5;
        boolean z;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = rka.j;
        int i2 = 7;
        boolean z2 = true;
        cka ckaVar2 = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            Long l2 = (Long) ut3Var.l(emvVar, 1, ojj.a);
            qla qlaVar2 = (qla) ut3Var.A(emvVar, 2, ola.a, null);
            gdx gdxVar = gdx.a;
            String str6 = (String) ut3Var.l(emvVar, 3, gdxVar);
            String str7 = (String) ut3Var.l(emvVar, 4, gdxVar);
            cka ckaVar3 = (cka) ut3Var.A(emvVar, 5, aka.a, null);
            String str8 = (String) ut3Var.l(emvVar, 6, gdxVar);
            String str9 = (String) ut3Var.l(emvVar, 7, gdxVar);
            list = (List) ut3Var.A(emvVar, 8, (egh) xvhVarArr[8].getValue(), null);
            i = 511;
            str = str9;
            str2 = str8;
            ckaVar = ckaVar3;
            str3 = str6;
            str4 = str7;
            qlaVar = qlaVar2;
            l = l2;
            str5 = strB;
        } else {
            boolean z3 = true;
            qla qlaVar3 = null;
            List list2 = null;
            String str10 = null;
            String str11 = null;
            String str12 = null;
            String str13 = null;
            Long l3 = null;
            String strJ = null;
            int i3 = 0;
            while (z3) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = z2;
                        z3 = false;
                        z2 = z;
                        i2 = 7;
                        break;
                    case 0:
                        z = z2;
                        strJ = zk5VarB.j(emvVar, 0);
                        i3 |= 1;
                        z2 = z;
                        i2 = 7;
                        break;
                    case 1:
                        z = true;
                        l3 = (Long) zk5VarB.l(emvVar, 1, ojj.a);
                        i3 |= 2;
                        z2 = z;
                        i2 = 7;
                        break;
                    case 2:
                        qlaVar3 = (qla) zk5VarB.A(emvVar, 2, ola.a, qlaVar3);
                        i3 |= 4;
                        z2 = true;
                        break;
                    case 3:
                        str12 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i3 |= 8;
                        z2 = true;
                        break;
                    case 4:
                        str13 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i3 |= 16;
                        z2 = true;
                        break;
                    case 5:
                        ckaVar2 = (cka) zk5VarB.A(emvVar, 5, aka.a, ckaVar2);
                        i3 |= 32;
                        z2 = true;
                        break;
                    case 6:
                        str11 = (String) zk5VarB.l(emvVar, 6, gdx.a);
                        i3 |= 64;
                        z2 = true;
                        break;
                    case 7:
                        str10 = (String) zk5VarB.l(emvVar, i2, gdx.a);
                        i3 |= 128;
                        z2 = true;
                        break;
                    case 8:
                        list2 = (List) zk5VarB.A(emvVar, 8, (egh) xvhVarArr[8].getValue(), list2);
                        i3 |= 256;
                        z2 = true;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            qlaVar = qlaVar3;
            ckaVar = ckaVar2;
            list = list2;
            i = i3;
            str = str10;
            str2 = str11;
            str3 = str12;
            str4 = str13;
            l = l3;
            str5 = strJ;
        }
        zk5VarB.a(emvVar);
        return new rka(i, str5, l, qlaVar, str3, str4, ckaVar, str2, str, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        rka rkaVar = (rka) obj;
        rkaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = rka.j;
        String str = rkaVar.a;
        String str2 = rkaVar.h;
        String str3 = rkaVar.g;
        String str4 = rkaVar.e;
        String str5 = rkaVar.d;
        Long l = rkaVar.b;
        bl5VarB.p(emvVar, 0, str);
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 1, ojj.a, l);
        }
        bl5VarB.k(emvVar, 2, ola.a, rkaVar.c);
        if (bl5VarB.e(emvVar) || str5 != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str5);
        }
        if (bl5VarB.e(emvVar) || str4 != null) {
            bl5VarB.q(emvVar, 4, gdx.a, str4);
        }
        bl5VarB.k(emvVar, 5, aka.a, rkaVar.f);
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 6, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 7, gdx.a, str2);
        }
        bl5VarB.k(emvVar, 8, (egh) xvhVarArr[8].getValue(), rkaVar.i);
        bl5VarB.a(emvVar);
    }
}
