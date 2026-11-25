package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gz2 implements zhe {
    public static final gz2 a;
    private static final emv descriptor;

    static {
        gz2 gz2Var = new gz2();
        a = gz2Var;
        qjq qjqVar = new qjq("com.alltrails.feature.auth.data.BackupUserAuth", gz2Var, 6);
        qjqVar.k("authToken", false);
        qjqVar.k("authType", false);
        qjqVar.k("identityServiceAuthToken", false);
        qjqVar.k("identityServiceAuthTokenExpiry", false);
        qjqVar.k("identityServiceRefreshToken", false);
        qjqVar.k("userRemoteId", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(gdx.a), cn3.V(om2.a), zq10.a, jvy.a, bpv.a, cr10.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        er10 er10Var;
        ovy ovyVar;
        String str2;
        String str3;
        nm2 nm2Var;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i2 = 5;
        Object obj = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            str = (String) ut3Var.l(emvVar, 0, gdx.a);
            nm2 nm2Var2 = (nm2) ut3Var.l(emvVar, 1, om2.a);
            br10 br10Var = (br10) ut3Var.A(emvVar, 2, zq10.a, null);
            String str4 = br10Var != null ? br10Var.a : null;
            ovy ovyVar2 = (ovy) ut3Var.A(emvVar, 3, jvy.a, null);
            dpv dpvVar = (dpv) ut3Var.A(emvVar, 4, bpv.a, null);
            String str5 = dpvVar != null ? dpvVar.a : null;
            er10Var = (er10) ut3Var.A(emvVar, 5, cr10.a, null);
            ovyVar = ovyVar2;
            str2 = str5;
            str3 = str4;
            nm2Var = nm2Var2;
            i = 63;
        } else {
            boolean z = true;
            int i3 = 0;
            str = null;
            er10 er10Var2 = null;
            ovy ovyVar3 = null;
            String str6 = null;
            String str7 = null;
            nm2 nm2Var3 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        str = (String) zk5VarB.l(emvVar, 0, gdx.a);
                        i3 |= 1;
                        break;
                    case 1:
                        nm2Var3 = (nm2) zk5VarB.l(emvVar, 1, om2.a);
                        i3 |= 2;
                        break;
                    case 2:
                        br10 br10Var2 = (br10) zk5VarB.A(emvVar, 2, zq10.a, str7 != null ? new br10(str7) : null);
                        str7 = br10Var2 != null ? br10Var2.a : null;
                        i3 |= 4;
                        break;
                    case 3:
                        ovyVar3 = (ovy) zk5VarB.A(emvVar, 3, jvy.a, ovyVar3);
                        i3 |= 8;
                        break;
                    case 4:
                        dpv dpvVar2 = (dpv) zk5VarB.A(emvVar, 4, bpv.a, str6 != null ? new dpv(str6) : null);
                        str6 = dpvVar2 != null ? dpvVar2.a : null;
                        i3 |= 16;
                        break;
                    case 5:
                        er10Var2 = (er10) zk5VarB.A(emvVar, i2, cr10.a, er10Var2);
                        i3 |= 32;
                        obj = null;
                        break;
                    default:
                        lr6.g(iY);
                        return obj;
                }
                i2 = 5;
                obj = null;
            }
            er10Var = er10Var2;
            ovyVar = ovyVar3;
            str2 = str6;
            str3 = str7;
            nm2Var = nm2Var3;
            i = i3;
        }
        String str8 = str;
        zk5VarB.a(emvVar);
        return new iz2(i, str8, nm2Var, str3, ovyVar, str2, er10Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        iz2 iz2Var = (iz2) obj;
        iz2Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.q(emvVar, 0, gdx.a, iz2Var.a);
        bl5VarB.q(emvVar, 1, om2.a, iz2Var.b);
        bl5VarB.k(emvVar, 2, zq10.a, new br10(iz2Var.c));
        bl5VarB.k(emvVar, 3, jvy.a, new ovy(iz2Var.d));
        bl5VarB.k(emvVar, 4, bpv.a, new dpv(iz2Var.e));
        bl5VarB.k(emvVar, 5, cr10.a, new er10(iz2Var.f));
        bl5VarB.a(emvVar);
    }
}
