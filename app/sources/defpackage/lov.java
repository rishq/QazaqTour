package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lov implements zhe {
    public static final lov a;
    private static final emv descriptor;

    static {
        lov lovVar = new lov();
        a = lovVar;
        qjq qjqVar = new qjq("com.qazaqtour.byot.data.model.ServiceCustomRoutesApiModelShared.Costings", lovVar, 7);
        qjqVar.k("leastGain", true);
        qjqVar.k("mostScenic", true);
        qjqVar.k("makeShorter", true);
        qjqVar.k("mostPopular", true);
        qjqVar.k("optimizeFor", true);
        qjqVar.k("elevationGain", true);
        qjqVar.k("surfaceType", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = nov.h;
        gdx gdxVar = gdx.a;
        egh eghVarV = cn3.V(gdxVar);
        egh eghVarV2 = cn3.V(gdxVar);
        egh eghVarV3 = cn3.V((egh) xvhVarArr[6].getValue());
        sug sugVar = sug.a;
        return new egh[]{sugVar, sugVar, sugVar, sugVar, eghVarV, eghVarV2, eghVarV3};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        int i;
        String str;
        String str2;
        int i2;
        int i3;
        int i4;
        int i5;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = nov.h;
        int i6 = 5;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            int iK = ut3Var.k();
            int iK2 = ut3Var.k();
            int iK3 = ut3Var.k();
            int iK4 = ut3Var.k();
            gdx gdxVar = gdx.a;
            String str3 = (String) ut3Var.l(emvVar, 4, gdxVar);
            String str4 = (String) ut3Var.l(emvVar, 5, gdxVar);
            list = (List) ut3Var.l(emvVar, 6, (egh) xvhVarArr[6].getValue());
            i = 127;
            str = str4;
            str2 = str3;
            i2 = iK;
            i3 = iK2;
            i4 = iK3;
            i5 = iK4;
        } else {
            boolean z = true;
            int i7 = 0;
            int iN = 0;
            int iN2 = 0;
            int iN3 = 0;
            int iN4 = 0;
            List list2 = null;
            String str5 = null;
            String str6 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        iN = zk5VarB.n(emvVar, 0);
                        i7 |= 1;
                        break;
                    case 1:
                        iN2 = zk5VarB.n(emvVar, 1);
                        i7 |= 2;
                        break;
                    case 2:
                        iN3 = zk5VarB.n(emvVar, 2);
                        i7 |= 4;
                        break;
                    case 3:
                        iN4 = zk5VarB.n(emvVar, 3);
                        i7 |= 8;
                        break;
                    case 4:
                        str6 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i7 |= 16;
                        continue;
                    case 5:
                        str5 = (String) zk5VarB.l(emvVar, i6, gdx.a);
                        i7 |= 32;
                        continue;
                    case 6:
                        list2 = (List) zk5VarB.l(emvVar, 6, (egh) xvhVarArr[6].getValue());
                        i7 |= 64;
                        continue;
                    default:
                        lr6.g(iY);
                        return null;
                }
                i6 = 5;
            }
            list = list2;
            i = i7;
            str = str5;
            str2 = str6;
            i2 = iN;
            i3 = iN2;
            i4 = iN3;
            i5 = iN4;
        }
        zk5VarB.a(emvVar);
        return new nov(i, i2, i3, i4, i5, str2, str, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        nov novVar = (nov) obj;
        novVar.getClass();
        List list = novVar.g;
        String str = novVar.f;
        String str2 = novVar.e;
        int i = novVar.d;
        int i2 = novVar.c;
        int i3 = novVar.b;
        int i4 = novVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = nov.h;
        if (bl5VarB.e(emvVar) || i4 != 1) {
            bl5VarB.B(0, i4, emvVar);
        }
        if (bl5VarB.e(emvVar) || i3 != 1) {
            bl5VarB.B(1, i3, emvVar);
        }
        if (bl5VarB.e(emvVar) || i2 != 1) {
            bl5VarB.B(2, i2, emvVar);
        }
        if (bl5VarB.e(emvVar) || i != 1) {
            bl5VarB.B(3, i, emvVar);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 4, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 5, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 6, (egh) xvhVarArr[6].getValue(), list);
        }
        bl5VarB.a(emvVar);
    }
}
