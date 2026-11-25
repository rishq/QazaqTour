package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class hgy implements zhe {
    public static final hgy a;
    private static final emv descriptor;

    static {
        hgy hgyVar = new hgy();
        a = hgyVar;
        qjq qjqVar = new qjq("com.alltrails.overlays.data.model.TerrainApiModel", hgyVar, 5);
        qjqVar.k("trailId", false);
        qjqVar.k("secondsFromUtc", false);
        qjqVar.k("terrainCondition", false);
        qjqVar.k("relatedReviews", false);
        qjqVar.k("widgets", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = mgy.f;
        ojj ojjVar = ojj.a;
        return new egh[]{ojjVar, ojjVar, jgy.a, xvhVarArr[3].getValue(), u230.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        g330 g330Var;
        int i;
        lgy lgyVar;
        long j;
        long j2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = mgy.f;
        Object obj = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            long jO2 = ut3Var.o();
            lgy lgyVar2 = (lgy) ut3Var.A(emvVar, 2, jgy.a, null);
            list = (List) ut3Var.A(emvVar, 3, (egh) xvhVarArr[3].getValue(), null);
            g330Var = (g330) ut3Var.A(emvVar, 4, u230.a, null);
            i = 31;
            lgyVar = lgyVar2;
            j = jO;
            j2 = jO2;
        } else {
            boolean z = true;
            lgy lgyVar3 = null;
            long jR = 0;
            long jR2 = 0;
            int i2 = 0;
            List list2 = null;
            g330 g330Var2 = null;
            while (z) {
                Object obj2 = obj;
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    jR = zk5VarB.r(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    jR2 = zk5VarB.r(emvVar, 1);
                    i2 |= 2;
                } else if (iY == 2) {
                    lgyVar3 = (lgy) zk5VarB.A(emvVar, 2, jgy.a, lgyVar3);
                    i2 |= 4;
                } else if (iY == 3) {
                    list2 = (List) zk5VarB.A(emvVar, 3, (egh) xvhVarArr[3].getValue(), list2);
                    i2 |= 8;
                } else {
                    if (iY != 4) {
                        lr6.g(iY);
                        return obj2;
                    }
                    g330Var2 = (g330) zk5VarB.A(emvVar, 4, u230.a, g330Var2);
                    i2 |= 16;
                }
                obj = obj2;
            }
            list = list2;
            g330Var = g330Var2;
            i = i2;
            lgyVar = lgyVar3;
            j = jR;
            j2 = jR2;
        }
        zk5VarB.a(emvVar);
        return new mgy(i, j, j2, lgyVar, list, g330Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        mgy mgyVar = (mgy) obj;
        mgyVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = mgy.f;
        bl5VarB.g(emvVar, 0, mgyVar.a);
        bl5VarB.g(emvVar, 1, mgyVar.b);
        bl5VarB.k(emvVar, 2, jgy.a, mgyVar.c);
        bl5VarB.k(emvVar, 3, (egh) xvhVarArr[3].getValue(), mgyVar.d);
        bl5VarB.k(emvVar, 4, u230.a, mgyVar.e);
        bl5VarB.a(emvVar);
    }
}
