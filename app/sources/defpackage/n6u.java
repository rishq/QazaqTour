package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n6u implements zhe {
    public static final n6u a;
    private static final emv descriptor;

    static {
        n6u n6uVar = new n6u();
        a = n6uVar;
        qjq qjqVar = new qjq("com.qazaqtour.byot.data.nigel.model.RouteSummaryResultApiModel.ItemApiModel", n6uVar, 8);
        qjqVar.k("summary", true);
        qjqVar.k("concerns", true);
        qjqVar.k("stopping_point", true);
        qjqVar.k("day_number", true);
        qjqVar.k("node_index", true);
        qjqVar.k("distance_miles", true);
        qjqVar.k("elevation_gain_ft", true);
        qjqVar.k("alerts", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = p6u.i;
        gdx gdxVar = gdx.a;
        sug sugVar = sug.a;
        ql9 ql9Var = ql9.a;
        return new egh[]{cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(sugVar), cn3.V(sugVar), cn3.V(ql9Var), cn3.V(ql9Var), xvhVarArr[7].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        int i;
        String str;
        Double d;
        Double d2;
        Integer num;
        Integer num2;
        String str2;
        String str3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = p6u.i;
        int i2 = 6;
        boolean z = false;
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            String str4 = (String) ut3Var.l(emvVar, 0, gdxVar);
            String str5 = (String) ut3Var.l(emvVar, 1, gdxVar);
            String str6 = (String) ut3Var.l(emvVar, 2, gdxVar);
            sug sugVar = sug.a;
            Integer num3 = (Integer) ut3Var.l(emvVar, 3, sugVar);
            Integer num4 = (Integer) ut3Var.l(emvVar, 4, sugVar);
            ql9 ql9Var = ql9.a;
            Double d3 = (Double) ut3Var.l(emvVar, 5, ql9Var);
            Double d4 = (Double) ut3Var.l(emvVar, 6, ql9Var);
            list = (List) ut3Var.A(emvVar, 7, (egh) xvhVarArr[7].getValue(), null);
            str = str6;
            d = d4;
            d2 = d3;
            num = num3;
            num2 = num4;
            i = 255;
            str2 = str5;
            str3 = str4;
        } else {
            boolean z2 = true;
            List list2 = null;
            String str7 = null;
            Double d5 = null;
            Double d6 = null;
            Integer num5 = null;
            Integer num6 = null;
            String str8 = null;
            String str9 = null;
            int i3 = 0;
            while (z2) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z2 = z;
                        i2 = 6;
                        break;
                    case 0:
                        str9 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                        i3 |= 1;
                        z = false;
                        i2 = 6;
                        break;
                    case 1:
                        str8 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i3 |= 2;
                        z = false;
                        break;
                    case 2:
                        str7 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i3 |= 4;
                        z = false;
                        break;
                    case 3:
                        num5 = (Integer) zk5VarB.l(emvVar, 3, sug.a);
                        i3 |= 8;
                        z = false;
                        break;
                    case 4:
                        num6 = (Integer) zk5VarB.l(emvVar, 4, sug.a);
                        i3 |= 16;
                        z = false;
                        break;
                    case 5:
                        d6 = (Double) zk5VarB.l(emvVar, 5, ql9.a);
                        i3 |= 32;
                        z = false;
                        break;
                    case 6:
                        d5 = (Double) zk5VarB.l(emvVar, i2, ql9.a);
                        i3 |= 64;
                        z = false;
                        break;
                    case 7:
                        list2 = (List) zk5VarB.A(emvVar, 7, (egh) xvhVarArr[7].getValue(), list2);
                        i3 |= 128;
                        z = false;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            list = list2;
            i = i3;
            str = str7;
            d = d5;
            d2 = d6;
            num = num5;
            num2 = num6;
            str2 = str8;
            str3 = str9;
        }
        zk5VarB.a(emvVar);
        return new p6u(i, str3, str2, str, num, num2, d2, d, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        p6u p6uVar = (p6u) obj;
        p6uVar.getClass();
        List list = p6uVar.h;
        Double d = p6uVar.g;
        Double d2 = p6uVar.f;
        Integer num = p6uVar.e;
        Integer num2 = p6uVar.d;
        String str = p6uVar.c;
        String str2 = p6uVar.b;
        String str3 = p6uVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = p6u.i;
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || num2 != null) {
            bl5VarB.q(emvVar, 3, sug.a, num2);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 4, sug.a, num);
        }
        if (bl5VarB.e(emvVar) || d2 != null) {
            bl5VarB.q(emvVar, 5, ql9.a, d2);
        }
        if (bl5VarB.e(emvVar) || d != null) {
            bl5VarB.q(emvVar, 6, ql9.a, d);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list, y9a.b)) {
            bl5VarB.k(emvVar, 7, (egh) xvhVarArr[7].getValue(), list);
        }
        bl5VarB.a(emvVar);
    }
}
