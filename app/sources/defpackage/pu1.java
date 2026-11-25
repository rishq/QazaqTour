package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class pu1 implements zhe {
    public static final pu1 a;
    private static final emv descriptor;

    static {
        pu1 pu1Var = new pu1();
        a = pu1Var;
        qjq qjqVar = new qjq("com.alltrails.landmark.lens.data.model.ArFinderLandmarkResponseApiModel.Poi.Parent", pu1Var, 3);
        qjqVar.k("id", false);
        qjqVar.k("name", false);
        qjqVar.k(LinkHeader.Parameters.Type, false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        egh eghVarV = cn3.V(ojj.a);
        gdx gdxVar = gdx.a;
        return new egh[]{eghVarV, cn3.V(gdxVar), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Long l;
        String str;
        String str2;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            l = (Long) ut3Var.l(emvVar, 0, ojj.a);
            gdx gdxVar = gdx.a;
            str2 = (String) ut3Var.l(emvVar, 1, gdxVar);
            str = (String) ut3Var.l(emvVar, 2, gdxVar);
            i = 7;
        } else {
            Long l2 = null;
            String str3 = null;
            String str4 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    l2 = (Long) zk5VarB.l(emvVar, 0, ojj.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    str4 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    str3 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                    i2 |= 4;
                }
            }
            l = l2;
            str = str3;
            str2 = str4;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new ru1(i, l, str2, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ru1 ru1Var = (ru1) obj;
        ru1Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.q(emvVar, 0, ojj.a, ru1Var.a);
        gdx gdxVar = gdx.a;
        bl5VarB.q(emvVar, 1, gdxVar, ru1Var.b);
        bl5VarB.q(emvVar, 2, gdxVar, ru1Var.c);
        bl5VarB.a(emvVar);
    }
}
