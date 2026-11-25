package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ykn implements zhe {
    public static final ykn a;
    private static final emv descriptor;

    static {
        ykn yknVar = new ykn();
        a = yknVar;
        qjq qjqVar = new qjq("com.qazaqtour.observations.data.models.ObservationApiResponse.Safety", yknVar, 3);
        qjqVar.k(LinkHeader.Parameters.Title, false);
        qjqVar.k("description", false);
        qjqVar.k("descriptionInRequestedLanguage", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, gdxVar, ig3.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        boolean zV;
        String strB;
        String strB2;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            strB = ut3Var.B();
            strB2 = ut3Var.B();
            zV = ut3Var.v();
            i = 7;
        } else {
            boolean z = true;
            boolean zE = false;
            int i2 = 0;
            String strJ = null;
            String strJ2 = null;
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
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    zE = zk5VarB.E(emvVar, 2);
                    i2 |= 4;
                }
            }
            zV = zE;
            strB = strJ;
            strB2 = strJ2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new aln(i, zV, strB, strB2);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        aln alnVar = (aln) obj;
        alnVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.p(emvVar, 0, alnVar.a);
        bl5VarB.p(emvVar, 1, alnVar.b);
        bl5VarB.j(emvVar, 2, alnVar.c);
        bl5VarB.a(emvVar);
    }
}
