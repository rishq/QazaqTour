package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ska implements zhe {
    public static final ska a;
    private static final emv descriptor;

    static {
        ska skaVar = new ska();
        a = skaVar;
        qjq qjqVar = new qjq("stampGrid", skaVar, 6);
        qjqVar.k("id", false);
        qjqVar.k("durationMs", true);
        qjqVar.k("theme", false);
        qjqVar.k("eyebrow", true);
        qjqVar.k("headline", true);
        qjqVar.k("stamps", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = xka.g;
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, cn3.V(ojj.a), ola.a, cn3.V(gdxVar), cn3.V(gdxVar), xvhVarArr[5].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        int i;
        String str;
        String str2;
        qla qlaVar;
        Long l;
        String str3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = xka.g;
        Object obj = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            Long l2 = (Long) ut3Var.l(emvVar, 1, ojj.a);
            qla qlaVar2 = (qla) ut3Var.A(emvVar, 2, ola.a, null);
            gdx gdxVar = gdx.a;
            String str4 = (String) ut3Var.l(emvVar, 3, gdxVar);
            String str5 = (String) ut3Var.l(emvVar, 4, gdxVar);
            list = (List) ut3Var.A(emvVar, 5, (egh) xvhVarArr[5].getValue(), null);
            i = 63;
            str = str4;
            str2 = str5;
            qlaVar = qlaVar2;
            l = l2;
            str3 = strB;
        } else {
            int i2 = 0;
            boolean z = true;
            List list2 = null;
            String str6 = null;
            String str7 = null;
            qla qlaVar3 = null;
            Long l3 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        strJ = zk5VarB.j(emvVar, 0);
                        i2 |= 1;
                        break;
                    case 1:
                        l3 = (Long) zk5VarB.l(emvVar, 1, ojj.a);
                        i2 |= 2;
                        break;
                    case 2:
                        qlaVar3 = (qla) zk5VarB.A(emvVar, 2, ola.a, qlaVar3);
                        i2 |= 4;
                        break;
                    case 3:
                        str6 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i2 |= 8;
                        break;
                    case 4:
                        str7 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i2 |= 16;
                        break;
                    case 5:
                        list2 = (List) zk5VarB.A(emvVar, 5, (egh) xvhVarArr[5].getValue(), list2);
                        i2 |= 32;
                        break;
                    default:
                        lr6.g(iY);
                        return obj;
                }
                obj = null;
            }
            list = list2;
            i = i2;
            str = str6;
            str2 = str7;
            qlaVar = qlaVar3;
            l = l3;
            str3 = strJ;
        }
        zk5VarB.a(emvVar);
        return new xka(i, str3, l, qlaVar, str, str2, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        xka xkaVar = (xka) obj;
        xkaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = xka.g;
        String str = xkaVar.a;
        String str2 = xkaVar.e;
        String str3 = xkaVar.d;
        Long l = xkaVar.b;
        bl5VarB.p(emvVar, 0, str);
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 1, ojj.a, l);
        }
        bl5VarB.k(emvVar, 2, ola.a, xkaVar.c);
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 4, gdx.a, str2);
        }
        bl5VarB.k(emvVar, 5, (egh) xvhVarArr[5].getValue(), xkaVar.f);
        bl5VarB.a(emvVar);
    }
}
