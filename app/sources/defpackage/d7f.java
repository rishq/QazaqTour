package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d7f implements zhe {
    public static final d7f a;
    private static final emv descriptor;

    static {
        d7f d7fVar = new d7f();
        a = d7fVar;
        qjq qjqVar = new qjq("com.alltrails.report.conditions.data.network.GroundReportResponse", d7fVar, 12);
        qjqVar.k("id", false);
        qjqVar.k("source", true);
        qjqVar.k("sourceId", true);
        qjqVar.k("userId", true);
        qjqVar.k("atAttributeUid", false);
        qjqVar.k("latitude", false);
        qjqVar.k("longitude", false);
        qjqVar.k("lastReportedAt", true);
        qjqVar.k("expiresAt", true);
        qjqVar.k("atMapId", true);
        qjqVar.k("trailId", true);
        qjqVar.k("reportedByType", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = f7f.m;
        ojj ojjVar = ojj.a;
        egh eghVarV = cn3.V((egh) xvhVarArr[1].getValue());
        egh eghVarV2 = cn3.V(ojjVar);
        egh eghVarV3 = cn3.V(ojjVar);
        gdx gdxVar = gdx.a;
        egh eghVarV4 = cn3.V(gdxVar);
        egh eghVarV5 = cn3.V(gdxVar);
        egh eghVarV6 = cn3.V(ojjVar);
        egh eghVarV7 = cn3.V(ojjVar);
        egh eghVarV8 = cn3.V((egh) xvhVarArr[11].getValue());
        ql9 ql9Var = ql9.a;
        return new egh[]{ojjVar, eghVarV, eghVarV2, eghVarV3, gdxVar, ql9Var, ql9Var, eghVarV4, eghVarV5, eghVarV6, eghVarV7, eghVarV8};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        c7f c7fVar;
        int i;
        Long l;
        Long l2;
        String str;
        Long l3;
        String str2;
        Long l4;
        j7f j7fVar;
        long j;
        String str3;
        double d;
        double d2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = f7f.m;
        int i2 = 10;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            j7f j7fVar2 = (j7f) ut3Var.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
            ojj ojjVar = ojj.a;
            Long l5 = (Long) ut3Var.l(emvVar, 2, ojjVar);
            Long l6 = (Long) ut3Var.l(emvVar, 3, ojjVar);
            String strB = ut3Var.B();
            double dS = ut3Var.s();
            double dS2 = ut3Var.s();
            gdx gdxVar = gdx.a;
            String str4 = (String) ut3Var.l(emvVar, 7, gdxVar);
            String str5 = (String) ut3Var.l(emvVar, 8, gdxVar);
            Long l7 = (Long) ut3Var.l(emvVar, 9, ojjVar);
            Long l8 = (Long) ut3Var.l(emvVar, 10, ojjVar);
            c7fVar = (c7f) ut3Var.l(emvVar, 11, (egh) xvhVarArr[11].getValue());
            i = 4095;
            l = l8;
            l2 = l7;
            str = str4;
            l3 = l6;
            str2 = str5;
            l4 = l5;
            j7fVar = j7fVar2;
            j = jO;
            str3 = strB;
            d = dS;
            d2 = dS2;
        } else {
            Object obj = null;
            String str6 = null;
            Long l9 = null;
            String str7 = null;
            Long l10 = null;
            j7f j7fVar3 = null;
            String strJ = null;
            boolean z = true;
            long jR = 0;
            double dG = 0.0d;
            double dG2 = 0.0d;
            int i3 = 0;
            c7f c7fVar2 = null;
            Long l11 = null;
            Long l12 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                        obj = null;
                        break;
                    case 0:
                        jR = zk5VarB.r(emvVar, 0);
                        i3 |= 1;
                        break;
                    case 1:
                        j7fVar3 = (j7f) zk5VarB.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
                        i3 |= 2;
                        break;
                    case 2:
                        l10 = (Long) zk5VarB.l(emvVar, 2, ojj.a);
                        i3 |= 4;
                        break;
                    case 3:
                        l9 = (Long) zk5VarB.l(emvVar, 3, ojj.a);
                        i3 |= 8;
                        break;
                    case 4:
                        strJ = zk5VarB.j(emvVar, 4);
                        i3 |= 16;
                        break;
                    case 5:
                        dG = zk5VarB.G(emvVar, 5);
                        i3 |= 32;
                        break;
                    case 6:
                        dG2 = zk5VarB.G(emvVar, 6);
                        i3 |= 64;
                        break;
                    case 7:
                        str6 = (String) zk5VarB.l(emvVar, 7, gdx.a);
                        i3 |= 128;
                        break;
                    case 8:
                        str7 = (String) zk5VarB.l(emvVar, 8, gdx.a);
                        i3 |= 256;
                        break;
                    case 9:
                        l12 = (Long) zk5VarB.l(emvVar, 9, ojj.a);
                        i3 |= 512;
                        continue;
                        obj = null;
                        break;
                    case 10:
                        l11 = (Long) zk5VarB.l(emvVar, i2, ojj.a);
                        i3 |= 1024;
                        continue;
                        obj = null;
                        break;
                    case 11:
                        i3 |= 2048;
                        c7fVar2 = (c7f) zk5VarB.l(emvVar, 11, (egh) xvhVarArr[11].getValue());
                        continue;
                        obj = null;
                        break;
                    default:
                        lr6.g(iY);
                        return obj;
                }
                i2 = 10;
                obj = null;
            }
            c7fVar = c7fVar2;
            i = i3;
            l = l11;
            l2 = l12;
            str = str6;
            l3 = l9;
            str2 = str7;
            l4 = l10;
            j7fVar = j7fVar3;
            j = jR;
            str3 = strJ;
            d = dG;
            d2 = dG2;
        }
        zk5VarB.a(emvVar);
        return new f7f(i, j, j7fVar, l4, l3, str3, d, d2, str, str2, l2, l, c7fVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        f7f f7fVar = (f7f) obj;
        f7fVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = f7f.m;
        long j = f7fVar.a;
        c7f c7fVar = f7fVar.l;
        Long l = f7fVar.k;
        Long l2 = f7fVar.j;
        String str = f7fVar.i;
        String str2 = f7fVar.h;
        Long l3 = f7fVar.d;
        Long l4 = f7fVar.c;
        j7f j7fVar = f7fVar.b;
        bl5VarB.g(emvVar, 0, j);
        if (bl5VarB.e(emvVar) || j7fVar != null) {
            bl5VarB.q(emvVar, 1, (egh) xvhVarArr[1].getValue(), j7fVar);
        }
        if (bl5VarB.e(emvVar) || l4 != null) {
            bl5VarB.q(emvVar, 2, ojj.a, l4);
        }
        if (bl5VarB.e(emvVar) || l3 != null) {
            bl5VarB.q(emvVar, 3, ojj.a, l3);
        }
        bl5VarB.p(emvVar, 4, f7fVar.e);
        bl5VarB.l(emvVar, 5, f7fVar.f);
        bl5VarB.l(emvVar, 6, f7fVar.g);
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 7, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 8, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || l2 != null) {
            bl5VarB.q(emvVar, 9, ojj.a, l2);
        }
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 10, ojj.a, l);
        }
        if (bl5VarB.e(emvVar) || c7fVar != null) {
            bl5VarB.q(emvVar, 11, (egh) xvhVarArr[11].getValue(), c7fVar);
        }
        bl5VarB.a(emvVar);
    }
}
