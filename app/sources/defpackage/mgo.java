package defpackage;

import ch.qos.logback.core.joran.action.Action;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class mgo implements zhe {
    public static final mgo a;
    private static final emv descriptor;

    static {
        mgo mgoVar = new mgo();
        a = mgoVar;
        qjq qjqVar = new qjq("com.alltrails.overlays.data.model.OverlayApiModel.TimeStepData.Param", mgoVar, 4);
        qjqVar.k("name", false);
        qjqVar.k(Action.KEY_ATTRIBUTE, false);
        qjqVar.k("icon", false);
        qjqVar.k("value", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, gdxVar, gdxVar, gdxVar};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String strB;
        String str;
        String str2;
        String str3;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB2 = ut3Var.B();
            String strB3 = ut3Var.B();
            String strB4 = ut3Var.B();
            strB = ut3Var.B();
            str = strB2;
            str2 = strB3;
            str3 = strB4;
            i = 15;
        } else {
            boolean z = true;
            int i2 = 0;
            String strJ = null;
            String strJ2 = null;
            String strJ3 = null;
            String strJ4 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ2 = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    strJ3 = zk5VarB.j(emvVar, 1);
                    i2 |= 2;
                } else if (iY == 2) {
                    strJ4 = zk5VarB.j(emvVar, 2);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    strJ = zk5VarB.j(emvVar, 3);
                    i2 |= 8;
                }
            }
            strB = strJ;
            str = strJ2;
            str2 = strJ3;
            str3 = strJ4;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new ogo(i, str, str2, str3, strB);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ogo ogoVar = (ogo) obj;
        ogoVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.p(emvVar, 0, ogoVar.a);
        bl5VarB.p(emvVar, 1, ogoVar.b);
        bl5VarB.p(emvVar, 2, ogoVar.c);
        bl5VarB.p(emvVar, 3, ogoVar.d);
        bl5VarB.a(emvVar);
    }
}
