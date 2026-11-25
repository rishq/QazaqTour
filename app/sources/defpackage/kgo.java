package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class kgo implements zhe {
    public static final kgo a;
    private static final emv descriptor;

    static {
        kgo kgoVar = new kgo();
        a = kgoVar;
        qjq qjqVar = new qjq("com.qazaqtour.overlays.data.model.OverlayApiModel.TimeStepData", kgoVar, 9);
        qjqVar.k("dataInterval", false);
        qjqVar.k("step", false);
        qjqVar.k("rgbValue", false);
        qjqVar.k("chartValue", false);
        qjqVar.k("iconCode", true);
        qjqVar.k("weatherDescription", true);
        qjqVar.k("temperature", true);
        qjqVar.k("aqi", true);
        qjqVar.k("params", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = pgo.j;
        sug sugVar = sug.a;
        gdx gdxVar = gdx.a;
        return new egh[]{sugVar, sugVar, gdxVar, fcd.a, cn3.V(sugVar), cn3.V(gdxVar), cn3.V(ql9.a), cn3.V(sugVar), xvhVarArr[8].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        int i;
        Integer num;
        Double d;
        String str;
        Integer num2;
        int i2;
        int i3;
        String str2;
        float f;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = pgo.j;
        Object obj = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            int iK = ut3Var.k();
            int iK2 = ut3Var.k();
            String strB = ut3Var.B();
            float fQ = ut3Var.q();
            sug sugVar = sug.a;
            Integer num3 = (Integer) ut3Var.l(emvVar, 4, sugVar);
            String str3 = (String) ut3Var.l(emvVar, 5, gdx.a);
            Double d2 = (Double) ut3Var.l(emvVar, 6, ql9.a);
            Integer num4 = (Integer) ut3Var.l(emvVar, 7, sugVar);
            list = (List) ut3Var.A(emvVar, 8, (egh) xvhVarArr[8].getValue(), null);
            i = 511;
            num = num4;
            d = d2;
            str = str3;
            num2 = num3;
            i2 = iK;
            i3 = iK2;
            str2 = strB;
            f = fQ;
        } else {
            boolean z = true;
            Integer num5 = null;
            Double d3 = null;
            String str4 = null;
            Integer num6 = null;
            String strJ = null;
            int i4 = 0;
            int iN = 0;
            int iN2 = 0;
            float fX = 0.0f;
            List list2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        iN = zk5VarB.n(emvVar, 0);
                        i4 |= 1;
                        break;
                    case 1:
                        iN2 = zk5VarB.n(emvVar, 1);
                        i4 |= 2;
                        break;
                    case 2:
                        strJ = zk5VarB.j(emvVar, 2);
                        i4 |= 4;
                        break;
                    case 3:
                        fX = zk5VarB.x(emvVar, 3);
                        i4 |= 8;
                        break;
                    case 4:
                        num6 = (Integer) zk5VarB.l(emvVar, 4, sug.a);
                        i4 |= 16;
                        break;
                    case 5:
                        str4 = (String) zk5VarB.l(emvVar, 5, gdx.a);
                        i4 |= 32;
                        break;
                    case 6:
                        d3 = (Double) zk5VarB.l(emvVar, 6, ql9.a);
                        i4 |= 64;
                        break;
                    case 7:
                        num5 = (Integer) zk5VarB.l(emvVar, 7, sug.a);
                        i4 |= 128;
                        break;
                    case 8:
                        list2 = (List) zk5VarB.A(emvVar, 8, (egh) xvhVarArr[8].getValue(), list2);
                        i4 |= 256;
                        break;
                    default:
                        lr6.g(iY);
                        return obj;
                }
                obj = null;
            }
            list = list2;
            i = i4;
            num = num5;
            d = d3;
            str = str4;
            num2 = num6;
            i2 = iN;
            i3 = iN2;
            str2 = strJ;
            f = fX;
        }
        zk5VarB.a(emvVar);
        return new pgo(i, i2, i3, str2, f, num2, str, d, num, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        pgo pgoVar = (pgo) obj;
        pgoVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = pgo.j;
        int i = pgoVar.a;
        Integer num = pgoVar.h;
        Double d = pgoVar.g;
        String str = pgoVar.f;
        Integer num2 = pgoVar.e;
        bl5VarB.B(0, i, emvVar);
        bl5VarB.B(1, pgoVar.b, emvVar);
        bl5VarB.p(emvVar, 2, pgoVar.c);
        bl5VarB.H(emvVar, 3, pgoVar.d);
        if (bl5VarB.e(emvVar) || num2 != null) {
            bl5VarB.q(emvVar, 4, sug.a, num2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 5, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || d != null) {
            bl5VarB.q(emvVar, 6, ql9.a, d);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 7, sug.a, num);
        }
        bl5VarB.k(emvVar, 8, (egh) xvhVarArr[8].getValue(), pgoVar.i);
        bl5VarB.a(emvVar);
    }
}
