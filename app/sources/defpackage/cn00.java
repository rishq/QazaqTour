package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class cn00 implements zhe {
    public static final cn00 a;
    private static final emv descriptor;

    static {
        cn00 cn00Var = new cn00();
        a = cn00Var;
        qjq qjqVar = new qjq("com.alltrails.trails.advanced.conditions.data.service.TrailsWeatherOverviewApiModel", cn00Var, 5);
        qjqVar.k("trailId", false);
        qjqVar.k("secondsFromUtc", false);
        qjqVar.k("dailySummaries", false);
        qjqVar.k("overview", false);
        qjqVar.k("alert", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = qn00.f;
        ojj ojjVar = ojj.a;
        return new egh[]{ojjVar, ojjVar, xvhVarArr[2].getValue(), mn00.a, cn3.V(dn00.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        gn00 gn00Var;
        pn00 pn00Var;
        int i;
        long j;
        long j2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = qn00.f;
        Object obj = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            long jO2 = ut3Var.o();
            List list2 = (List) ut3Var.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), null);
            pn00 pn00Var2 = (pn00) ut3Var.A(emvVar, 3, mn00.a, null);
            list = list2;
            gn00Var = (gn00) ut3Var.l(emvVar, 4, dn00.a);
            pn00Var = pn00Var2;
            i = 31;
            j = jO;
            j2 = jO2;
        } else {
            boolean z = true;
            pn00 pn00Var3 = null;
            long jR = 0;
            long jR2 = 0;
            int i2 = 0;
            List list3 = null;
            gn00 gn00Var2 = null;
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
                    list3 = (List) zk5VarB.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), list3);
                    i2 |= 4;
                } else if (iY == 3) {
                    pn00Var3 = (pn00) zk5VarB.A(emvVar, 3, mn00.a, pn00Var3);
                    i2 |= 8;
                } else {
                    if (iY != 4) {
                        lr6.g(iY);
                        return obj2;
                    }
                    gn00Var2 = (gn00) zk5VarB.l(emvVar, 4, dn00.a);
                    i2 |= 16;
                }
                obj = obj2;
            }
            list = list3;
            gn00Var = gn00Var2;
            pn00Var = pn00Var3;
            i = i2;
            j = jR;
            j2 = jR2;
        }
        zk5VarB.a(emvVar);
        return new qn00(i, j, j2, list, pn00Var, gn00Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        qn00 qn00Var = (qn00) obj;
        qn00Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = qn00.f;
        long j = qn00Var.a;
        gn00 gn00Var = qn00Var.e;
        bl5VarB.g(emvVar, 0, j);
        bl5VarB.g(emvVar, 1, qn00Var.b);
        bl5VarB.k(emvVar, 2, (egh) xvhVarArr[2].getValue(), qn00Var.c);
        bl5VarB.k(emvVar, 3, mn00.a, qn00Var.d);
        if (bl5VarB.e(emvVar) || gn00Var != null) {
            bl5VarB.q(emvVar, 4, dn00.a, gn00Var);
        }
        bl5VarB.a(emvVar);
    }
}
