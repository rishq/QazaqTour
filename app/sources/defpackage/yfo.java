package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class yfo implements zhe {
    public static final yfo a;
    private static final emv descriptor;

    static {
        yfo yfoVar = new yfo();
        a = yfoVar;
        qjq qjqVar = new qjq("com.alltrails.overlays.data.model.OverlayApiModel.Point", yfoVar, 4);
        qjqVar.k("latLng", false);
        qjqVar.k("distanceTo", false);
        qjqVar.k("widgets", false);
        qjqVar.k("timeStepData", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{vfo.a, ql9.a, u230.a, ago.e[3].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        xfo xfoVar;
        g330 g330Var;
        int i;
        double d;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = ago.e;
        Object obj = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            xfo xfoVar2 = (xfo) ut3Var.A(emvVar, 0, vfo.a, null);
            double dS = ut3Var.s();
            g330 g330Var2 = (g330) ut3Var.A(emvVar, 2, u230.a, null);
            list = (List) ut3Var.A(emvVar, 3, (egh) xvhVarArr[3].getValue(), null);
            xfoVar = xfoVar2;
            g330Var = g330Var2;
            i = 15;
            d = dS;
        } else {
            boolean z = true;
            int i2 = 0;
            g330 g330Var3 = null;
            double dG = 0.0d;
            List list2 = null;
            xfo xfoVar3 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                obj = obj;
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    xfoVar3 = (xfo) zk5VarB.A(emvVar, 0, vfo.a, xfoVar3);
                    i2 |= 1;
                } else if (iY == 1) {
                    dG = zk5VarB.G(emvVar, 1);
                    i2 |= 2;
                } else if (iY == 2) {
                    g330Var3 = (g330) zk5VarB.A(emvVar, 2, u230.a, g330Var3);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return obj;
                    }
                    list2 = (List) zk5VarB.A(emvVar, 3, (egh) xvhVarArr[3].getValue(), list2);
                    i2 |= 8;
                }
            }
            list = list2;
            xfoVar = xfoVar3;
            g330Var = g330Var3;
            i = i2;
            d = dG;
        }
        zk5VarB.a(emvVar);
        return new ago(i, xfoVar, d, g330Var, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ago agoVar = (ago) obj;
        agoVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = ago.e;
        bl5VarB.k(emvVar, 0, vfo.a, agoVar.a);
        bl5VarB.l(emvVar, 1, agoVar.b);
        bl5VarB.k(emvVar, 2, u230.a, agoVar.c);
        bl5VarB.k(emvVar, 3, (egh) xvhVarArr[3].getValue(), agoVar.d);
        bl5VarB.a(emvVar);
    }
}
