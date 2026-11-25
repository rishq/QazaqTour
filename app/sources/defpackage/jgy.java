package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class jgy implements zhe {
    public static final jgy a;
    private static final emv descriptor;

    static {
        jgy jgyVar = new jgy();
        a = jgyVar;
        qjq qjqVar = new qjq("com.qazaqtour.overlays.data.model.TerrainApiModel.TerrainCondition", jgyVar, 4);
        qjqVar.k(LinkHeader.Parameters.Title, false);
        qjqVar.k("description", false);
        qjqVar.k("currentTemperature", false);
        qjqVar.k("reviewDescription", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, gdxVar, sug.a, cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        int i;
        String str2;
        String str3;
        int i2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            String strB2 = ut3Var.B();
            int iK = ut3Var.k();
            str = (String) ut3Var.l(emvVar, 3, gdx.a);
            i = 15;
            str2 = strB;
            str3 = strB2;
            i2 = iK;
        } else {
            boolean z = true;
            int i3 = 0;
            int iN = 0;
            String str4 = null;
            String strJ = null;
            String strJ2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i3 |= 1;
                } else if (iY == 1) {
                    strJ2 = zk5VarB.j(emvVar, 1);
                    i3 |= 2;
                } else if (iY == 2) {
                    iN = zk5VarB.n(emvVar, 2);
                    i3 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    str4 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                    i3 |= 8;
                }
            }
            str = str4;
            i = i3;
            str2 = strJ;
            str3 = strJ2;
            i2 = iN;
        }
        zk5VarB.a(emvVar);
        return new lgy(i, i2, str2, str3, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        lgy lgyVar = (lgy) obj;
        lgyVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        String str = lgyVar.a;
        String str2 = lgyVar.d;
        bl5VarB.p(emvVar, 0, str);
        bl5VarB.p(emvVar, 1, lgyVar.b);
        bl5VarB.B(2, lgyVar.c, emvVar);
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str2);
        }
        bl5VarB.a(emvVar);
    }
}
