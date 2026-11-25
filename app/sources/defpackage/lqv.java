package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lqv implements zhe {
    public static final lqv a;
    private static final emv descriptor;

    static {
        lqv lqvVar = new lqv();
        a = lqvVar;
        qjq qjqVar = new qjq("com.alltrails.alltrails.util.telemetry.export.sessionData.SessionDataExport", lqvVar, 3);
        qjqVar.k("sessions", true);
        qjqVar.k("permanentProperties", true);
        qjqVar.k("processProperties", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = hrv.d;
        return new egh[]{xvhVarArr[0].getValue(), xvhVarArr[1].getValue(), xvhVarArr[2].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Map map;
        List list;
        int i;
        List list2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = hrv.d;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            list = (List) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            list2 = (List) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            map = (Map) ut3Var.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), null);
            i = 7;
        } else {
            boolean z = true;
            int i2 = 0;
            Map map2 = null;
            List list3 = null;
            List list4 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    list3 = (List) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), list3);
                    i2 |= 1;
                } else if (iY == 1) {
                    list4 = (List) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), list4);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    map2 = (Map) zk5VarB.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), map2);
                    i2 |= 4;
                }
            }
            map = map2;
            list = list3;
            i = i2;
            list2 = list4;
        }
        zk5VarB.a(emvVar);
        return new hrv(i, list, list2, map);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005b  */
    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        hrv hrvVar = (hrv) obj;
        hrvVar.getClass();
        Map map = hrvVar.c;
        List list = hrvVar.b;
        List list2 = hrvVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = hrv.d;
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list2, y9a.b)) {
            bl5VarB.k(emvVar, 0, (egh) xvhVarArr[0].getValue(), list2);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list, y9a.b)) {
            bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), list);
        }
        if (bl5VarB.e(emvVar)) {
            bl5VarB.k(emvVar, 2, (egh) xvhVarArr[2].getValue(), map);
        } else {
            aaa aaaVar = aaa.b;
            aaaVar.getClass();
            if (!Intrinsics.f(map, aaaVar)) {
                bl5VarB.k(emvVar, 2, (egh) xvhVarArr[2].getValue(), map);
            }
        }
        bl5VarB.a(emvVar);
    }
}
