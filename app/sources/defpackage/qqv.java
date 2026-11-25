package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qqv implements zhe {
    public static final qqv a;
    private static final emv descriptor;

    static {
        qqv qqvVar = new qqv();
        a = qqvVar;
        qjq qjqVar = new qjq("com.qazaqtour.qazaqtour.util.telemetry.export.sessionData.SessionDataExport.SessionDataSession", qqvVar, 14);
        qjqVar.k("sessionID", false);
        qjqVar.k("processID", false);
        qjqVar.k("startTime", false);
        qjqVar.k("endTime", false);
        qjqVar.k("duration", false);
        qjqVar.k("isActiveSession", false);
        qjqVar.k("logModelVersion", false);
        qjqVar.k("appState", false);
        qjqVar.k("coldStart", false);
        qjqVar.k("spans", true);
        qjqVar.k("events", true);
        qjqVar.k("sessionProperties", true);
        qjqVar.k("locations", true);
        qjqVar.k("recordingIDs", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = drv.o;
        ojj ojjVar = ojj.a;
        gdx gdxVar = gdx.a;
        ig3 ig3Var = ig3.a;
        return new egh[]{ojjVar, gdxVar, ojjVar, ojjVar, ql9.a, ig3Var, gdxVar, xvhVarArr[7].getValue(), ig3Var, xvhVarArr[9].getValue(), xvhVarArr[10].getValue(), xvhVarArr[11].getValue(), xvhVarArr[12].getValue(), xvhVarArr[13].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        List list2;
        int i;
        tqv tqvVar;
        List list3;
        List list4;
        List list5;
        boolean z;
        long j;
        String str;
        long j2;
        long j3;
        double d;
        boolean z2;
        String str2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = drv.o;
        Object obj = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            String strB = ut3Var.B();
            long jO2 = ut3Var.o();
            long jO3 = ut3Var.o();
            double dS = ut3Var.s();
            boolean zV = ut3Var.v();
            String strB2 = ut3Var.B();
            tqv tqvVar2 = (tqv) ut3Var.A(emvVar, 7, (egh) xvhVarArr[7].getValue(), null);
            boolean zV2 = ut3Var.v();
            List list6 = (List) ut3Var.A(emvVar, 9, (egh) xvhVarArr[9].getValue(), null);
            List list7 = (List) ut3Var.A(emvVar, 10, (egh) xvhVarArr[10].getValue(), null);
            List list8 = (List) ut3Var.A(emvVar, 11, (egh) xvhVarArr[11].getValue(), null);
            list = (List) ut3Var.A(emvVar, 12, (egh) xvhVarArr[12].getValue(), null);
            list2 = (List) ut3Var.A(emvVar, 13, (egh) xvhVarArr[13].getValue(), null);
            i = 16383;
            tqvVar = tqvVar2;
            list3 = list6;
            list4 = list8;
            list5 = list7;
            z = zV2;
            j = jO;
            str = strB;
            j2 = jO2;
            j3 = jO3;
            d = dS;
            z2 = zV;
            str2 = strB2;
        } else {
            boolean z3 = true;
            long jR = 0;
            long jR2 = 0;
            long jR3 = 0;
            List list9 = null;
            List list10 = null;
            List list11 = null;
            List list12 = null;
            List list13 = null;
            String strJ = null;
            String strJ2 = null;
            double dG = 0.0d;
            int i2 = 0;
            boolean zE = false;
            boolean zE2 = false;
            tqv tqvVar3 = null;
            while (z3) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z3 = false;
                        break;
                    case 0:
                        jR = zk5VarB.r(emvVar, 0);
                        i2 |= 1;
                        break;
                    case 1:
                        strJ = zk5VarB.j(emvVar, 1);
                        i2 |= 2;
                        break;
                    case 2:
                        jR2 = zk5VarB.r(emvVar, 2);
                        i2 |= 4;
                        break;
                    case 3:
                        jR3 = zk5VarB.r(emvVar, 3);
                        i2 |= 8;
                        break;
                    case 4:
                        dG = zk5VarB.G(emvVar, 4);
                        i2 |= 16;
                        break;
                    case 5:
                        zE2 = zk5VarB.E(emvVar, 5);
                        i2 |= 32;
                        break;
                    case 6:
                        strJ2 = zk5VarB.j(emvVar, 6);
                        i2 |= 64;
                        break;
                    case 7:
                        tqvVar3 = (tqv) zk5VarB.A(emvVar, 7, (egh) xvhVarArr[7].getValue(), tqvVar3);
                        i2 |= 128;
                        break;
                    case 8:
                        zE = zk5VarB.E(emvVar, 8);
                        i2 |= 256;
                        break;
                    case 9:
                        list11 = (List) zk5VarB.A(emvVar, 9, (egh) xvhVarArr[9].getValue(), list11);
                        i2 |= 512;
                        break;
                    case 10:
                        list13 = (List) zk5VarB.A(emvVar, 10, (egh) xvhVarArr[10].getValue(), list13);
                        i2 |= 1024;
                        break;
                    case 11:
                        list12 = (List) zk5VarB.A(emvVar, 11, (egh) xvhVarArr[11].getValue(), list12);
                        i2 |= 2048;
                        break;
                    case 12:
                        list9 = (List) zk5VarB.A(emvVar, 12, (egh) xvhVarArr[12].getValue(), list9);
                        i2 |= 4096;
                        break;
                    case 13:
                        list10 = (List) zk5VarB.A(emvVar, 13, (egh) xvhVarArr[13].getValue(), list10);
                        i2 |= 8192;
                        break;
                    default:
                        lr6.g(iY);
                        return obj;
                }
                obj = null;
            }
            list = list9;
            list2 = list10;
            i = i2;
            tqvVar = tqvVar3;
            list3 = list11;
            list4 = list12;
            list5 = list13;
            z = zE;
            j = jR;
            str = strJ;
            j2 = jR2;
            j3 = jR3;
            d = dG;
            z2 = zE2;
            str2 = strJ2;
        }
        zk5VarB.a(emvVar);
        return new drv(i, j, str, j2, j3, d, z2, str2, tqvVar, z, list3, list5, list4, list, list2);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        drv drvVar = (drv) obj;
        drvVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = drv.o;
        long j = drvVar.a;
        List list = drvVar.n;
        List list2 = drvVar.m;
        List list3 = drvVar.l;
        List list4 = drvVar.k;
        List list5 = drvVar.j;
        bl5VarB.g(emvVar, 0, j);
        bl5VarB.p(emvVar, 1, drvVar.b);
        bl5VarB.g(emvVar, 2, drvVar.c);
        bl5VarB.g(emvVar, 3, drvVar.d);
        bl5VarB.l(emvVar, 4, drvVar.e);
        bl5VarB.j(emvVar, 5, drvVar.f);
        bl5VarB.p(emvVar, 6, drvVar.g);
        bl5VarB.k(emvVar, 7, (egh) xvhVarArr[7].getValue(), drvVar.h);
        bl5VarB.j(emvVar, 8, drvVar.i);
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list5, y9a.b)) {
            bl5VarB.k(emvVar, 9, (egh) xvhVarArr[9].getValue(), list5);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list4, y9a.b)) {
            bl5VarB.k(emvVar, 10, (egh) xvhVarArr[10].getValue(), list4);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list3, y9a.b)) {
            bl5VarB.k(emvVar, 11, (egh) xvhVarArr[11].getValue(), list3);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list2, y9a.b)) {
            bl5VarB.k(emvVar, 12, (egh) xvhVarArr[12].getValue(), list2);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list, y9a.b)) {
            bl5VarB.k(emvVar, 13, (egh) xvhVarArr[13].getValue(), list);
        }
        bl5VarB.a(emvVar);
    }
}
