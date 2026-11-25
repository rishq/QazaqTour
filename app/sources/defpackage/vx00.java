package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vx00 implements zhe {
    public static final vx00 a;
    private static final emv descriptor;

    static {
        vx00 vx00Var = new vx00();
        a = vx00Var;
        qjq qjqVar = new qjq("com.qazaqtour.feature.trip.assistant.data.model.TripPlannerPromptParams", vx00Var, 6);
        qjqVar.k("what", false);
        qjqVar.k("when", false);
        qjqVar.k("num_days", false);
        qjqVar.k("difficulty", false);
        qjqVar.k("trail_preferences", false);
        qjqVar.k("additional_notes", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = xx00.g;
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, cn3.V(gdxVar), cn3.V(sug.a), xvhVarArr[3].getValue(), xvhVarArr[4].getValue(), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        String str;
        int i;
        Integer num;
        List list2;
        String str2;
        String str3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = xx00.g;
        int i2 = 5;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            gdx gdxVar = gdx.a;
            String str4 = (String) ut3Var.l(emvVar, 1, gdxVar);
            Integer num2 = (Integer) ut3Var.l(emvVar, 2, sug.a);
            List list3 = (List) ut3Var.A(emvVar, 3, (egh) xvhVarArr[3].getValue(), null);
            list = (List) ut3Var.A(emvVar, 4, (egh) xvhVarArr[4].getValue(), null);
            str = (String) ut3Var.l(emvVar, 5, gdxVar);
            i = 63;
            num = num2;
            list2 = list3;
            str2 = str4;
            str3 = strB;
        } else {
            int i3 = 0;
            boolean z = true;
            List list4 = null;
            String str5 = null;
            Integer num3 = null;
            List list5 = null;
            String str6 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        strJ = zk5VarB.j(emvVar, 0);
                        i3 |= 1;
                        break;
                    case 1:
                        str6 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i3 |= 2;
                        break;
                    case 2:
                        num3 = (Integer) zk5VarB.l(emvVar, 2, sug.a);
                        i3 |= 4;
                        break;
                    case 3:
                        list5 = (List) zk5VarB.A(emvVar, 3, (egh) xvhVarArr[3].getValue(), list5);
                        i3 |= 8;
                        break;
                    case 4:
                        list4 = (List) zk5VarB.A(emvVar, 4, (egh) xvhVarArr[4].getValue(), list4);
                        i3 |= 16;
                        break;
                    case 5:
                        str5 = (String) zk5VarB.l(emvVar, i2, gdx.a);
                        i3 |= 32;
                        continue;
                    default:
                        lr6.g(iY);
                        return null;
                }
                i2 = 5;
            }
            list = list4;
            str = str5;
            i = i3;
            num = num3;
            list2 = list5;
            str2 = str6;
            str3 = strJ;
        }
        zk5VarB.a(emvVar);
        return new xx00(i, str3, str2, num, list2, list, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        xx00 xx00Var = (xx00) obj;
        xx00Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = xx00.g;
        bl5VarB.p(emvVar, 0, xx00Var.a);
        gdx gdxVar = gdx.a;
        bl5VarB.q(emvVar, 1, gdxVar, xx00Var.b);
        bl5VarB.q(emvVar, 2, sug.a, xx00Var.c);
        bl5VarB.k(emvVar, 3, (egh) xvhVarArr[3].getValue(), xx00Var.d);
        bl5VarB.k(emvVar, 4, (egh) xvhVarArr[4].getValue(), xx00Var.e);
        bl5VarB.q(emvVar, 5, gdxVar, xx00Var.f);
        bl5VarB.a(emvVar);
    }
}
