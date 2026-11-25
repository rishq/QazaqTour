package defpackage;

import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qy00 implements zhe {
    public static final qy00 a;
    private static final emv descriptor;

    static {
        qy00 qy00Var = new qy00();
        a = qy00Var;
        qjq qjqVar = new qjq("com.alltrails.feature.trip.assistant.data.model.TripPlannerTaskResponse.Completed.Success.Day", qy00Var, 4);
        qjqVar.k("day", true);
        qjqVar.k(LinkHeader.Parameters.Title, true);
        qjqVar.k("description", true);
        qjqVar.k("trails", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = sy00.e;
        gdx gdxVar = gdx.a;
        return new egh[]{cn3.V(sug.a), cn3.V(gdxVar), cn3.V(gdxVar), xvhVarArr[3].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        Integer num;
        String str;
        int i;
        String str2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = sy00.e;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            Integer num2 = (Integer) ut3Var.l(emvVar, 0, sug.a);
            gdx gdxVar = gdx.a;
            String str3 = (String) ut3Var.l(emvVar, 1, gdxVar);
            String str4 = (String) ut3Var.l(emvVar, 2, gdxVar);
            list = (List) ut3Var.A(emvVar, 3, (egh) xvhVarArr[3].getValue(), null);
            num = num2;
            str = str4;
            i = 15;
            str2 = str3;
        } else {
            boolean z = true;
            int i2 = 0;
            List list2 = null;
            Integer num3 = null;
            String str5 = null;
            String str6 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    num3 = (Integer) zk5VarB.l(emvVar, 0, sug.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    str6 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                } else if (iY == 2) {
                    str5 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    list2 = (List) zk5VarB.A(emvVar, 3, (egh) xvhVarArr[3].getValue(), list2);
                    i2 |= 8;
                }
            }
            list = list2;
            num = num3;
            str = str5;
            i = i2;
            str2 = str6;
        }
        zk5VarB.a(emvVar);
        return new sy00(i, num, str2, str, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        sy00 sy00Var = (sy00) obj;
        sy00Var.getClass();
        List list = sy00Var.d;
        String str = sy00Var.c;
        String str2 = sy00Var.b;
        Integer num = sy00Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = sy00.e;
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 0, sug.a, num);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list, y9a.b)) {
            bl5VarB.k(emvVar, 3, (egh) xvhVarArr[3].getValue(), list);
        }
        bl5VarB.a(emvVar);
    }
}
