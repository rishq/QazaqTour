package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gix implements zhe {
    public static final gix a;
    private static final emv descriptor;

    static {
        gix gixVar = new gix();
        a = gixVar;
        qjq qjqVar = new qjq("subscription-benefits-card", gixVar, 8);
        qjqVar.k("subscriptionTier", true);
        qjqVar.k("fullPrice", true);
        qjqVar.k("trialEligible", true);
        qjqVar.k("promo", true);
        qjqVar.k("subscriptionFeatures", true);
        qjqVar.k("clickAction", true);
        qjqVar.k("sectionId", true);
        qjqVar.k("eventProperties", true);
        qjqVar.l(new kb0((byte) 6));
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = iix.i;
        gdx gdxVar = gdx.a;
        egh eghVarV = cn3.V(gdxVar);
        rix rixVar = rix.a;
        return new egh[]{eghVarV, cn3.V(rixVar), cn3.V(rixVar), cn3.V(rixVar), cn3.V((egh) xvhVarArr[4].getValue()), cn3.V(o9h.a), cn3.V(gdxVar), cn3.V(v8v.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        String str;
        x8v x8vVar;
        int i;
        k9h k9hVar;
        tix tixVar;
        tix tixVar2;
        tix tixVar3;
        String str2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = iix.i;
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            String str3 = (String) ut3Var.l(emvVar, 0, gdxVar);
            rix rixVar = rix.a;
            tix tixVar4 = (tix) ut3Var.l(emvVar, 1, rixVar);
            tix tixVar5 = (tix) ut3Var.l(emvVar, 2, rixVar);
            tix tixVar6 = (tix) ut3Var.l(emvVar, 3, rixVar);
            List list2 = (List) ut3Var.l(emvVar, 4, (egh) xvhVarArr[4].getValue());
            k9h k9hVar2 = (k9h) ut3Var.l(emvVar, 5, o9h.a);
            list = list2;
            str = (String) ut3Var.l(emvVar, 6, gdxVar);
            x8vVar = (x8v) ut3Var.l(emvVar, 7, v8v.a);
            i = 255;
            k9hVar = k9hVar2;
            tixVar = tixVar6;
            tixVar2 = tixVar5;
            tixVar3 = tixVar4;
            str2 = str3;
        } else {
            Object obj = null;
            List list3 = null;
            String str4 = null;
            x8v x8vVar2 = null;
            k9h k9hVar3 = null;
            tix tixVar7 = null;
            tix tixVar8 = null;
            tix tixVar9 = null;
            String str5 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        str5 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                        i2 |= 1;
                        break;
                    case 1:
                        tixVar9 = (tix) zk5VarB.l(emvVar, 1, rix.a);
                        i2 |= 2;
                        break;
                    case 2:
                        tixVar8 = (tix) zk5VarB.l(emvVar, 2, rix.a);
                        i2 |= 4;
                        break;
                    case 3:
                        tixVar7 = (tix) zk5VarB.l(emvVar, 3, rix.a);
                        i2 |= 8;
                        break;
                    case 4:
                        list3 = (List) zk5VarB.l(emvVar, 4, (egh) xvhVarArr[4].getValue());
                        i2 |= 16;
                        break;
                    case 5:
                        k9hVar3 = (k9h) zk5VarB.l(emvVar, 5, o9h.a);
                        i2 |= 32;
                        break;
                    case 6:
                        str4 = (String) zk5VarB.l(emvVar, 6, gdx.a);
                        i2 |= 64;
                        continue;
                    case 7:
                        x8vVar2 = (x8v) zk5VarB.l(emvVar, 7, v8v.a);
                        i2 |= 128;
                        continue;
                    default:
                        lr6.g(iY);
                        return obj;
                }
                obj = null;
            }
            list = list3;
            str = str4;
            x8vVar = x8vVar2;
            i = i2;
            k9hVar = k9hVar3;
            tixVar = tixVar7;
            tixVar2 = tixVar8;
            tixVar3 = tixVar9;
            str2 = str5;
        }
        zk5VarB.a(emvVar);
        return new iix(i, str2, tixVar3, tixVar2, tixVar, list, k9hVar, str, x8vVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        iix iixVar = (iix) obj;
        iixVar.getClass();
        x8v x8vVar = iixVar.h;
        String str = iixVar.g;
        k9h k9hVar = iixVar.f;
        List list = iixVar.e;
        tix tixVar = iixVar.d;
        tix tixVar2 = iixVar.c;
        tix tixVar3 = iixVar.b;
        String str2 = iixVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = iix.i;
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || tixVar3 != null) {
            bl5VarB.q(emvVar, 1, rix.a, tixVar3);
        }
        if (bl5VarB.e(emvVar) || tixVar2 != null) {
            bl5VarB.q(emvVar, 2, rix.a, tixVar2);
        }
        if (bl5VarB.e(emvVar) || tixVar != null) {
            bl5VarB.q(emvVar, 3, rix.a, tixVar);
        }
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 4, (egh) xvhVarArr[4].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || k9hVar != null) {
            bl5VarB.q(emvVar, 5, o9h.a, k9hVar);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 6, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || x8vVar != null) {
            bl5VarB.q(emvVar, 7, v8v.a, x8vVar);
        }
        bl5VarB.a(emvVar);
    }
}
