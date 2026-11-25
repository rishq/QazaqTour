package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ty00 implements zhe {
    public static final ty00 a;
    private static final emv descriptor;

    static {
        ty00 ty00Var = new ty00();
        a = ty00Var;
        qjq qjqVar = new qjq("com.qazaqtour.feature.trip.assistant.data.model.TripPlannerTaskResponse.Completed.Success.Result", ty00Var, 5);
        qjqVar.k("trip_name", true);
        qjqVar.k("location", true);
        qjqVar.k("summary", true);
        qjqVar.k("days", true);
        qjqVar.k("tips", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = vy00.f;
        gdx gdxVar = gdx.a;
        return new egh[]{cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), xvhVarArr[3].getValue(), xvhVarArr[4].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        String str;
        List list2;
        int i;
        String str2;
        String str3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = vy00.f;
        Object obj = null;
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            String str4 = (String) ut3Var.l(emvVar, 0, gdxVar);
            String str5 = (String) ut3Var.l(emvVar, 1, gdxVar);
            String str6 = (String) ut3Var.l(emvVar, 2, gdxVar);
            List list3 = (List) ut3Var.A(emvVar, 3, (egh) xvhVarArr[3].getValue(), null);
            list = (List) ut3Var.A(emvVar, 4, (egh) xvhVarArr[4].getValue(), null);
            str = str6;
            list2 = list3;
            i = 31;
            str2 = str5;
            str3 = str4;
        } else {
            boolean z = true;
            int i2 = 0;
            List list4 = null;
            String str7 = null;
            List list5 = null;
            String str8 = null;
            String str9 = null;
            while (z) {
                obj = obj;
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    str9 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    str8 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                } else if (iY == 2) {
                    str7 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                    i2 |= 4;
                } else if (iY == 3) {
                    list5 = (List) zk5VarB.A(emvVar, 3, (egh) xvhVarArr[3].getValue(), list5);
                    i2 |= 8;
                } else {
                    if (iY != 4) {
                        lr6.g(iY);
                        return obj;
                    }
                    list4 = (List) zk5VarB.A(emvVar, 4, (egh) xvhVarArr[4].getValue(), list4);
                    i2 |= 16;
                }
            }
            list = list4;
            str = str7;
            list2 = list5;
            i = i2;
            str2 = str8;
            str3 = str9;
        }
        zk5VarB.a(emvVar);
        return new vy00(i, str3, str2, str, list2, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        vy00 vy00Var = (vy00) obj;
        vy00Var.getClass();
        List list = vy00Var.e;
        List list2 = vy00Var.d;
        String str = vy00Var.c;
        String str2 = vy00Var.b;
        String str3 = vy00Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = vy00.f;
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list2, y9a.b)) {
            bl5VarB.k(emvVar, 3, (egh) xvhVarArr[3].getValue(), list2);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list, y9a.b)) {
            bl5VarB.k(emvVar, 4, (egh) xvhVarArr[4].getValue(), list);
        }
        bl5VarB.a(emvVar);
    }
}
