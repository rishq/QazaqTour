package defpackage;

import ch.qos.logback.core.joran.action.Action;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class erv implements zhe {
    public static final erv a;
    private static final emv descriptor;

    static {
        erv ervVar = new erv();
        a = ervVar;
        qjq qjqVar = new qjq("com.qazaqtour.qazaqtour.util.telemetry.export.sessionData.SessionDataExport.SessionDataSourceInformation", ervVar, 3);
        qjqVar.k(Action.FILE_ATTRIBUTE, false);
        qjqVar.k("function", false);
        qjqVar.k("line", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, gdxVar, sug.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int iK;
        String strB;
        String strB2;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            strB = ut3Var.B();
            strB2 = ut3Var.B();
            iK = ut3Var.k();
            i = 7;
        } else {
            boolean z = true;
            int iN = 0;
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
                    iN = zk5VarB.n(emvVar, 2);
                    i2 |= 4;
                }
            }
            iK = iN;
            strB = strJ;
            strB2 = strJ2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new grv(strB, i, iK, strB2);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        grv grvVar = (grv) obj;
        grvVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.p(emvVar, 0, grvVar.a);
        bl5VarB.p(emvVar, 1, grvVar.b);
        bl5VarB.B(2, grvVar.c, emvVar);
        bl5VarB.a(emvVar);
    }
}
