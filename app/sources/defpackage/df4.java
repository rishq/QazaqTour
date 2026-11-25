package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class df4 implements zhe {
    public static final df4 a;
    private static final emv descriptor;

    static {
        df4 df4Var = new df4();
        a = df4Var;
        qjq qjqVar = new qjq("com.qazaqtour.shared.page.ui.data.envelope.ChallengePageMetaDto", df4Var, 3);
        qjqVar.k(LinkHeader.Parameters.Title, true);
        qjqVar.k("challengeInfo", true);
        qjqVar.k("challenge", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(ge4.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        ze4 ze4Var;
        int i;
        String str2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            str2 = (String) ut3Var.l(emvVar, 0, gdxVar);
            str = (String) ut3Var.l(emvVar, 1, gdxVar);
            ze4Var = (ze4) ut3Var.l(emvVar, 2, ge4.a);
            i = 7;
        } else {
            String str3 = null;
            ze4 ze4Var2 = null;
            String str4 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    str4 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    str3 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    ze4Var2 = (ze4) zk5VarB.l(emvVar, 2, ge4.a);
                    i2 |= 4;
                }
            }
            str = str3;
            ze4Var = ze4Var2;
            i = i2;
            str2 = str4;
        }
        zk5VarB.a(emvVar);
        return new ff4(i, str2, str, ze4Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ff4 ff4Var = (ff4) obj;
        ff4Var.getClass();
        ze4 ze4Var = ff4Var.c;
        String str = ff4Var.b;
        String str2 = ff4Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || ze4Var != null) {
            bl5VarB.q(emvVar, 2, ge4.a, ze4Var);
        }
        bl5VarB.a(emvVar);
    }
}
