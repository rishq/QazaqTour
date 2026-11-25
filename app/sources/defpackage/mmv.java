package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mmv implements zhe {
    public static final mmv a;
    private static final emv descriptor;

    static {
        mmv mmvVar = new mmv();
        a = mmvVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.location.SerializableLocationLog", mmvVar, 13);
        qjqVar.k("la", false);
        qjqVar.k("ln", false);
        qjqVar.k("a", false);
        qjqVar.k("hA", false);
        qjqVar.k("vA", true);
        qjqVar.k("pvdr", true);
        qjqVar.k("s", false);
        qjqVar.k("sA", true);
        qjqVar.k("eRN", true);
        qjqVar.k("eRUN", true);
        qjqVar.k("t", false);
        qjqVar.k("b", true);
        qjqVar.k("bA", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        fcd fcdVar = fcd.a;
        egh eghVarV = cn3.V(fcdVar);
        egh eghVarV2 = cn3.V(gdxVar);
        egh eghVarV3 = cn3.V(fcdVar);
        ojj ojjVar = ojj.a;
        return new egh[]{gdxVar, gdxVar, gdxVar, fcdVar, eghVarV, eghVarV2, fcdVar, eghVarV3, cn3.V(ojjVar), cn3.V(ojjVar), ojjVar, cn3.V(fcdVar), cn3.V(fcdVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Float f;
        Long l;
        Float f2;
        int i;
        Float f3;
        String str;
        Long l2;
        Float f4;
        String str2;
        String str3;
        String str4;
        float f5;
        float f6;
        long j;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i2 = 11;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            String strB2 = ut3Var.B();
            String strB3 = ut3Var.B();
            float fQ = ut3Var.q();
            fcd fcdVar = fcd.a;
            Float f7 = (Float) ut3Var.l(emvVar, 4, fcdVar);
            String str5 = (String) ut3Var.l(emvVar, 5, gdx.a);
            float fQ2 = ut3Var.q();
            Float f8 = (Float) ut3Var.l(emvVar, 7, fcdVar);
            ojj ojjVar = ojj.a;
            Long l3 = (Long) ut3Var.l(emvVar, 8, ojjVar);
            Long l4 = (Long) ut3Var.l(emvVar, 9, ojjVar);
            long jO = ut3Var.o();
            Float f9 = (Float) ut3Var.l(emvVar, 11, fcdVar);
            f = (Float) ut3Var.l(emvVar, 12, fcdVar);
            l = l4;
            f2 = f9;
            i = 8191;
            f3 = f8;
            str = str5;
            l2 = l3;
            f4 = f7;
            str2 = strB;
            str3 = strB2;
            str4 = strB3;
            f5 = fQ;
            f6 = fQ2;
            j = jO;
        } else {
            Object obj = null;
            boolean z = true;
            int i3 = 0;
            Float f10 = null;
            String str6 = null;
            Long l5 = null;
            Float f11 = null;
            String strJ = null;
            String strJ2 = null;
            String strJ3 = null;
            float fX = 0.0f;
            float fX2 = 0.0f;
            long jR = 0;
            Float f12 = null;
            Long l6 = null;
            Float f13 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        strJ = zk5VarB.j(emvVar, 0);
                        i3 |= 1;
                        i2 = 11;
                        obj = null;
                        break;
                    case 1:
                        strJ2 = zk5VarB.j(emvVar, 1);
                        i3 |= 2;
                        i2 = 11;
                        obj = null;
                        break;
                    case 2:
                        strJ3 = zk5VarB.j(emvVar, 2);
                        i3 |= 4;
                        i2 = 11;
                        obj = null;
                        break;
                    case 3:
                        fX = zk5VarB.x(emvVar, 3);
                        i3 |= 8;
                        i2 = 11;
                        obj = null;
                        break;
                    case 4:
                        f11 = (Float) zk5VarB.l(emvVar, 4, fcd.a);
                        i3 |= 16;
                        i2 = 11;
                        obj = null;
                        break;
                    case 5:
                        str6 = (String) zk5VarB.l(emvVar, 5, gdx.a);
                        i3 |= 32;
                        i2 = 11;
                        obj = null;
                        break;
                    case 6:
                        fX2 = zk5VarB.x(emvVar, 6);
                        i3 |= 64;
                        i2 = 11;
                        obj = null;
                        break;
                    case 7:
                        f10 = (Float) zk5VarB.l(emvVar, 7, fcd.a);
                        i3 |= 128;
                        i2 = 11;
                        obj = null;
                        break;
                    case 8:
                        l5 = (Long) zk5VarB.l(emvVar, 8, ojj.a);
                        i3 |= 256;
                        i2 = 11;
                        obj = null;
                        break;
                    case 9:
                        l6 = (Long) zk5VarB.l(emvVar, 9, ojj.a);
                        i3 |= 512;
                        i2 = 11;
                        obj = null;
                        break;
                    case 10:
                        jR = zk5VarB.r(emvVar, 10);
                        i3 |= 1024;
                        i2 = 11;
                        obj = null;
                        break;
                    case 11:
                        f13 = (Float) zk5VarB.l(emvVar, i2, fcd.a);
                        i3 |= 2048;
                        obj = null;
                        break;
                    case 12:
                        f12 = (Float) zk5VarB.l(emvVar, 12, fcd.a);
                        i3 |= 4096;
                        obj = null;
                        break;
                    default:
                        lr6.g(iY);
                        return obj;
                }
            }
            f = f12;
            l = l6;
            f2 = f13;
            i = i3;
            f3 = f10;
            str = str6;
            l2 = l5;
            f4 = f11;
            str2 = strJ;
            str3 = strJ2;
            str4 = strJ3;
            f5 = fX;
            f6 = fX2;
            j = jR;
        }
        zk5VarB.a(emvVar);
        return new omv(i, str2, str3, str4, f5, f4, str, f6, f3, l2, l, j, f2, f);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        omv omvVar = (omv) obj;
        omvVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        String str = omvVar.a;
        Float f = omvVar.m;
        Float f2 = omvVar.l;
        Long l = omvVar.j;
        Long l2 = omvVar.i;
        Float f3 = omvVar.h;
        String str2 = omvVar.f;
        Float f4 = omvVar.e;
        bl5VarB.p(emvVar, 0, str);
        bl5VarB.p(emvVar, 1, omvVar.b);
        bl5VarB.p(emvVar, 2, omvVar.c);
        bl5VarB.H(emvVar, 3, omvVar.d);
        if (bl5VarB.e(emvVar) || f4 != null) {
            bl5VarB.q(emvVar, 4, fcd.a, f4);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 5, gdx.a, str2);
        }
        bl5VarB.H(emvVar, 6, omvVar.g);
        if (bl5VarB.e(emvVar) || f3 != null) {
            bl5VarB.q(emvVar, 7, fcd.a, f3);
        }
        if (bl5VarB.e(emvVar) || l2 != null) {
            bl5VarB.q(emvVar, 8, ojj.a, l2);
        }
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 9, ojj.a, l);
        }
        bl5VarB.g(emvVar, 10, omvVar.k);
        if (bl5VarB.e(emvVar) || f2 != null) {
            bl5VarB.q(emvVar, 11, fcd.a, f2);
        }
        if (bl5VarB.e(emvVar) || f != null) {
            bl5VarB.q(emvVar, 12, fcd.a, f);
        }
        bl5VarB.a(emvVar);
    }
}
