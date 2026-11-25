package defpackage;

import io.ktor.http.ContentType;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class le4 implements zhe {
    public static final le4 a;
    private static final emv descriptor;

    static {
        le4 le4Var = new le4();
        a = le4Var;
        qjq qjqVar = new qjq("com.qazaqtour.shared.challenges.data.responses.ChallengeMetadataApiResponse.SponsorDto", le4Var, 4);
        qjqVar.k(ContentType.Text.TYPE, true);
        qjqVar.k("sponsorName", true);
        qjqVar.k("publishDateText", true);
        qjqVar.k("sponsorLogoImage", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(oe4.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        qe4 qe4Var;
        int i;
        String str2;
        String str3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            String str4 = (String) ut3Var.l(emvVar, 0, gdxVar);
            String str5 = (String) ut3Var.l(emvVar, 1, gdxVar);
            str = (String) ut3Var.l(emvVar, 2, gdxVar);
            qe4Var = (qe4) ut3Var.l(emvVar, 3, oe4.a);
            i = 15;
            str2 = str5;
            str3 = str4;
        } else {
            String str6 = null;
            qe4 qe4Var2 = null;
            String str7 = null;
            String str8 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    str8 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    str7 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                } else if (iY == 2) {
                    str6 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    qe4Var2 = (qe4) zk5VarB.l(emvVar, 3, oe4.a);
                    i2 |= 8;
                }
            }
            str = str6;
            qe4Var = qe4Var2;
            i = i2;
            str2 = str7;
            str3 = str8;
        }
        zk5VarB.a(emvVar);
        return new ne4(i, str3, str2, str, qe4Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ne4 ne4Var = (ne4) obj;
        ne4Var.getClass();
        qe4 qe4Var = ne4Var.d;
        String str = ne4Var.c;
        String str2 = ne4Var.b;
        String str3 = ne4Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || qe4Var != null) {
            bl5VarB.q(emvVar, 3, oe4.a, qe4Var);
        }
        bl5VarB.a(emvVar);
    }
}
