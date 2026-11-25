package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class u230 implements zhe {
    public static final u230 a;
    private static final emv descriptor;

    static {
        u230 u230Var = new u230();
        a = u230Var;
        qjq qjqVar = new qjq("com.alltrails.overlays.data.model.WidgetsApiModel", u230Var, 4);
        qjqVar.k("temperature", true);
        qjqVar.k("precipitation", true);
        qjqVar.k("aqi", true);
        qjqVar.k("sunAndMoon", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = g330.e;
        return new egh[]{xvhVarArr[0].getValue(), xvhVarArr[1].getValue(), cn3.V(sug.a), cn3.V(a330.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        List list2;
        c330 c330Var;
        Integer num;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = g330.e;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            List list3 = (List) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            List list4 = (List) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            Integer num2 = (Integer) ut3Var.l(emvVar, 2, sug.a);
            list = list4;
            list2 = list3;
            c330Var = (c330) ut3Var.l(emvVar, 3, a330.a);
            num = num2;
            i = 15;
        } else {
            boolean z = true;
            int i2 = 0;
            List list5 = null;
            List list6 = null;
            c330 c330Var2 = null;
            Integer num3 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    list6 = (List) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), list6);
                    i2 |= 1;
                } else if (iY == 1) {
                    list5 = (List) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), list5);
                    i2 |= 2;
                } else if (iY == 2) {
                    num3 = (Integer) zk5VarB.l(emvVar, 2, sug.a);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    c330Var2 = (c330) zk5VarB.l(emvVar, 3, a330.a);
                    i2 |= 8;
                }
            }
            list = list5;
            list2 = list6;
            c330Var = c330Var2;
            num = num3;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new g330(i, list2, list, num, c330Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        g330 g330Var = (g330) obj;
        g330Var.getClass();
        c330 c330Var = g330Var.d;
        Integer num = g330Var.c;
        List list = g330Var.b;
        List list2 = g330Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = g330.e;
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list2, y9a.b)) {
            bl5VarB.k(emvVar, 0, (egh) xvhVarArr[0].getValue(), list2);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list, y9a.b)) {
            bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 2, sug.a, num);
        }
        if (bl5VarB.e(emvVar) || c330Var != null) {
            bl5VarB.q(emvVar, 3, a330.a, c330Var);
        }
        bl5VarB.a(emvVar);
    }
}
