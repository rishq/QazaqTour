package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ue4 implements zhe {
    public static final ue4 a;
    private static final emv descriptor;

    static {
        ue4 ue4Var = new ue4();
        a = ue4Var;
        qjq qjqVar = new qjq("com.qazaqtour.shared.challenges.data.responses.ChallengeMetadataApiResponse.UserProgress", ue4Var, 7);
        qjqVar.k("participantStatus", false);
        qjqVar.k("enrolledAt", true);
        qjqVar.k("current", false);
        qjqVar.k(onh.MAP_MARKER_TYPE, false);
        qjqVar.k("trailingLabel", true);
        qjqVar.k("progressFraction", false);
        qjqVar.k("target", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        sug sugVar = sug.a;
        return new egh[]{ye4.h[0].getValue(), cn3.V(gdxVar), sugVar, gdxVar, cn3.V(gdxVar), fcd.a, sugVar};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        xe4 xe4Var;
        int iK;
        String str;
        String str2;
        float f;
        int i;
        String str3;
        int i2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = ye4.h;
        int i3 = 4;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            xe4 xe4Var2 = (xe4) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            gdx gdxVar = gdx.a;
            String str4 = (String) ut3Var.l(emvVar, 1, gdxVar);
            int iK2 = ut3Var.k();
            String strB = ut3Var.B();
            String str5 = (String) ut3Var.l(emvVar, 4, gdxVar);
            float fQ = ut3Var.q();
            xe4Var = xe4Var2;
            iK = ut3Var.k();
            str = str5;
            str2 = str4;
            f = fQ;
            i = iK2;
            str3 = strB;
            i2 = 127;
        } else {
            float fX = 0.0f;
            boolean z = true;
            int iN = 0;
            int iN2 = 0;
            int i4 = 0;
            xe4 xe4Var3 = null;
            String str6 = null;
            String str7 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        xe4Var3 = (xe4) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), xe4Var3);
                        i4 |= 1;
                        i3 = 4;
                        break;
                    case 1:
                        str7 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i4 |= 2;
                        break;
                    case 2:
                        iN2 = zk5VarB.n(emvVar, 2);
                        i4 |= 4;
                        break;
                    case 3:
                        strJ = zk5VarB.j(emvVar, 3);
                        i4 |= 8;
                        break;
                    case 4:
                        str6 = (String) zk5VarB.l(emvVar, i3, gdx.a);
                        i4 |= 16;
                        break;
                    case 5:
                        fX = zk5VarB.x(emvVar, 5);
                        i4 |= 32;
                        break;
                    case 6:
                        iN = zk5VarB.n(emvVar, 6);
                        i4 |= 64;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            xe4Var = xe4Var3;
            iK = iN;
            str = str6;
            str2 = str7;
            f = fX;
            i = iN2;
            str3 = strJ;
            i2 = i4;
        }
        zk5VarB.a(emvVar);
        return new ye4(i2, xe4Var, str2, i, str3, str, f, iK);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ye4 ye4Var = (ye4) obj;
        ye4Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        egh eghVar = (egh) ye4.h[0].getValue();
        xe4 xe4Var = ye4Var.a;
        String str = ye4Var.e;
        String str2 = ye4Var.b;
        bl5VarB.k(emvVar, 0, eghVar, xe4Var);
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str2);
        }
        bl5VarB.B(2, ye4Var.c, emvVar);
        bl5VarB.p(emvVar, 3, ye4Var.d);
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 4, gdx.a, str);
        }
        bl5VarB.H(emvVar, 5, ye4Var.f);
        bl5VarB.B(6, ye4Var.g, emvVar);
        bl5VarB.a(emvVar);
    }
}
