package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ahi implements zhe {
    public static final ahi a;
    private static final emv descriptor;

    static {
        ahi ahiVar = new ahi();
        a = ahiVar;
        qjq qjqVar = new qjq("com.qazaqtour.feature.saved.data.retrofit.ListHighlightApiModel", ahiVar, 5);
        qjqVar.k(LinkHeader.Parameters.Type, false);
        qjqVar.k(LinkHeader.Parameters.Title, false);
        qjqVar.k("subtitle", false);
        qjqVar.k("href", true);
        qjqVar.k("meta", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, gdxVar, gdxVar, cn3.V(gdxVar), cn3.V(ghi.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        ihi ihiVar;
        String str;
        int i;
        String str2;
        String str3;
        String str4;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            String strB2 = ut3Var.B();
            String strB3 = ut3Var.B();
            String str5 = (String) ut3Var.l(emvVar, 3, gdx.a);
            ihiVar = (ihi) ut3Var.l(emvVar, 4, ghi.a);
            str = str5;
            i = 31;
            str2 = strB;
            str3 = strB2;
            str4 = strB3;
        } else {
            boolean z = true;
            int i2 = 0;
            ihi ihiVar2 = null;
            String str6 = null;
            String strJ = null;
            String strJ2 = null;
            String strJ3 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    strJ2 = zk5VarB.j(emvVar, 1);
                    i2 |= 2;
                } else if (iY == 2) {
                    strJ3 = zk5VarB.j(emvVar, 2);
                    i2 |= 4;
                } else if (iY == 3) {
                    str6 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                    i2 |= 8;
                } else {
                    if (iY != 4) {
                        lr6.g(iY);
                        return null;
                    }
                    ihiVar2 = (ihi) zk5VarB.l(emvVar, 4, ghi.a);
                    i2 |= 16;
                }
            }
            ihiVar = ihiVar2;
            str = str6;
            i = i2;
            str2 = strJ;
            str3 = strJ2;
            str4 = strJ3;
        }
        zk5VarB.a(emvVar);
        return new chi(i, str2, str3, str4, str, ihiVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        chi chiVar = (chi) obj;
        chiVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        String str = chiVar.a;
        ihi ihiVar = chiVar.e;
        String str2 = chiVar.d;
        bl5VarB.p(emvVar, 0, str);
        bl5VarB.p(emvVar, 1, chiVar.b);
        bl5VarB.p(emvVar, 2, chiVar.c);
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || ihiVar != null) {
            bl5VarB.q(emvVar, 4, ghi.a, ihiVar);
        }
        bl5VarB.a(emvVar);
    }
}
