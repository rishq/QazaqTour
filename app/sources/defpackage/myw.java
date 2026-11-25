package defpackage;

import io.ktor.http.ContentType;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class myw implements zhe {
    public static final myw a;
    private static final emv descriptor;

    static {
        myw mywVar = new myw();
        a = mywVar;
        qjq qjqVar = new qjq("com.qazaqtour.shared.page.ui.data.dto.SponsorDto", mywVar, 4);
        qjqVar.k(ContentType.Text.TYPE, true);
        qjqVar.k("sponsorName", true);
        qjqVar.k("publishDateText", true);
        qjqVar.k("sponsorLogoImage", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(qyw.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        syw sywVar;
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
            sywVar = (syw) ut3Var.l(emvVar, 3, qyw.a);
            i = 15;
            str2 = str5;
            str3 = str4;
        } else {
            String str6 = null;
            syw sywVar2 = null;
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
                    sywVar2 = (syw) zk5VarB.l(emvVar, 3, qyw.a);
                    i2 |= 8;
                }
            }
            str = str6;
            sywVar = sywVar2;
            i = i2;
            str2 = str7;
            str3 = str8;
        }
        zk5VarB.a(emvVar);
        return new oyw(i, sywVar, str3, str2, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        oyw oywVar = (oyw) obj;
        oywVar.getClass();
        syw sywVar = oywVar.d;
        String str = oywVar.c;
        String str2 = oywVar.b;
        String str3 = oywVar.a;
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
        if (bl5VarB.e(emvVar) || sywVar != null) {
            bl5VarB.q(emvVar, 3, qyw.a, sywVar);
        }
        bl5VarB.a(emvVar);
    }
}
