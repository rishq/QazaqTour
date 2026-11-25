package defpackage;

import io.ktor.http.LinkHeader;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class sa7 implements zhe {
    public static final sa7 a;
    private static final emv descriptor;

    static {
        sa7 sa7Var = new sa7();
        a = sa7Var;
        qjq qjqVar = new qjq("com.qazaqtour.byot.domain.draft.CustomRouteDraft", sa7Var, 9);
        qjqVar.k("sessionId", false);
        qjqVar.k("editingMapLocalId", false);
        qjqVar.k(LinkHeader.Parameters.Title, false);
        qjqVar.k("description", false);
        qjqVar.k("activityTypeUid", false);
        qjqVar.k("segments", false);
        qjqVar.k("waypoints", false);
        qjqVar.k("handles", false);
        qjqVar.k("ringAnimationAtHandleIndex", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = ua7.j;
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, cn3.V(ojj.a), gdxVar, cn3.V(gdxVar), gdxVar, xvhVarArr[5].getValue(), xvhVarArr[6].getValue(), xvhVarArr[7].getValue(), sug.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        int iK;
        String str;
        int i;
        List list2;
        List list3;
        Long l;
        String str2;
        String str3;
        String str4;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = ua7.j;
        Object obj = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            Long l2 = (Long) ut3Var.l(emvVar, 1, ojj.a);
            String strB2 = ut3Var.B();
            String str5 = (String) ut3Var.l(emvVar, 3, gdx.a);
            String strB3 = ut3Var.B();
            List list4 = (List) ut3Var.A(emvVar, 5, (egh) xvhVarArr[5].getValue(), null);
            List list5 = (List) ut3Var.A(emvVar, 6, (egh) xvhVarArr[6].getValue(), null);
            list = (List) ut3Var.A(emvVar, 7, (egh) xvhVarArr[7].getValue(), null);
            iK = ut3Var.k();
            str = str5;
            i = 511;
            list2 = list5;
            list3 = list4;
            l = l2;
            str2 = strB;
            str3 = strB2;
            str4 = strB3;
        } else {
            int iN = 0;
            int i2 = 0;
            boolean z = true;
            List list6 = null;
            String str6 = null;
            List list7 = null;
            List list8 = null;
            Long l3 = null;
            String strJ = null;
            String strJ2 = null;
            String strJ3 = null;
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
                        strJ2 = zk5VarB.j(emvVar, 2);
                        i2 |= 4;
                        break;
                    case 3:
                        str6 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i2 |= 8;
                        break;
                    case 4:
                        strJ3 = zk5VarB.j(emvVar, 4);
                        i2 |= 16;
                        break;
                    case 5:
                        list8 = (List) zk5VarB.A(emvVar, 5, (egh) xvhVarArr[5].getValue(), list8);
                        i2 |= 32;
                        break;
                    case 6:
                        list7 = (List) zk5VarB.A(emvVar, 6, (egh) xvhVarArr[6].getValue(), list7);
                        i2 |= 64;
                        break;
                    case 7:
                        list6 = (List) zk5VarB.A(emvVar, 7, (egh) xvhVarArr[7].getValue(), list6);
                        i2 |= 128;
                        break;
                    case 8:
                        iN = zk5VarB.n(emvVar, 8);
                        i2 |= 256;
                        continue;
                    default:
                        lr6.g(iY);
                        return obj;
                }
                obj = null;
            }
            list = list6;
            iK = iN;
            str = str6;
            i = i2;
            list2 = list7;
            list3 = list8;
            l = l3;
            str2 = strJ;
            str3 = strJ2;
            str4 = strJ3;
        }
        zk5VarB.a(emvVar);
        return new ua7(i, str2, l, str3, str, str4, list3, list2, list, iK);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ua7 ua7Var = (ua7) obj;
        ua7Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = ua7.j;
        bl5VarB.p(emvVar, 0, ua7Var.a);
        bl5VarB.q(emvVar, 1, ojj.a, ua7Var.b);
        bl5VarB.p(emvVar, 2, ua7Var.c);
        bl5VarB.q(emvVar, 3, gdx.a, ua7Var.d);
        bl5VarB.p(emvVar, 4, ua7Var.e);
        bl5VarB.k(emvVar, 5, (egh) xvhVarArr[5].getValue(), ua7Var.f);
        bl5VarB.k(emvVar, 6, (egh) xvhVarArr[6].getValue(), ua7Var.g);
        bl5VarB.k(emvVar, 7, (egh) xvhVarArr[7].getValue(), ua7Var.h);
        bl5VarB.B(8, ua7Var.i, emvVar);
        bl5VarB.a(emvVar);
    }
}
