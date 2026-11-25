package defpackage;

import com.mapbox.maps.MapboxMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zwb implements zhe {
    public static final zwb a;
    private static final emv descriptor;

    static {
        zwb zwbVar = new zwb();
        a = zwbVar;
        qjq qjqVar = new qjq("com.alltrails.explore.search.data.model.request.ExploreSuggestionsRequestApiModel", zwbVar, 7);
        qjqVar.k("query", true);
        qjqVar.k("location", true);
        qjqVar.k("recordTypesToReturn", false);
        qjqVar.k("recordAttributesToRetrieve", false);
        qjqVar.k("resultsToInclude", false);
        qjqVar.k("analyticsTags", false);
        qjqVar.k(MapboxMap.QFE_LIMIT, false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = hxb.h;
        return new egh[]{cn3.V(gdx.a), cn3.V(bxb.a), xvhVarArr[2].getValue(), xvhVarArr[3].getValue(), xvhVarArr[4].getValue(), xvhVarArr[5].getValue(), sug.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        String str;
        int iK;
        List list2;
        List list3;
        List list4;
        gxb gxbVar;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = hxb.h;
        Object obj = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String str2 = (String) ut3Var.l(emvVar, 0, gdx.a);
            gxb gxbVar2 = (gxb) ut3Var.l(emvVar, 1, bxb.a);
            List list5 = (List) ut3Var.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), null);
            List list6 = (List) ut3Var.A(emvVar, 3, (egh) xvhVarArr[3].getValue(), null);
            List list7 = (List) ut3Var.A(emvVar, 4, (egh) xvhVarArr[4].getValue(), null);
            list = (List) ut3Var.A(emvVar, 5, (egh) xvhVarArr[5].getValue(), null);
            str = str2;
            iK = ut3Var.k();
            list2 = list6;
            list3 = list7;
            list4 = list5;
            gxbVar = gxbVar2;
            i = 127;
        } else {
            boolean z = true;
            int iN = 0;
            int i2 = 0;
            List list8 = null;
            String str3 = null;
            List list9 = null;
            List list10 = null;
            List list11 = null;
            gxb gxbVar3 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        str3 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                        i2 |= 1;
                        break;
                    case 1:
                        gxbVar3 = (gxb) zk5VarB.l(emvVar, 1, bxb.a);
                        i2 |= 2;
                        break;
                    case 2:
                        list11 = (List) zk5VarB.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), list11);
                        i2 |= 4;
                        break;
                    case 3:
                        list9 = (List) zk5VarB.A(emvVar, 3, (egh) xvhVarArr[3].getValue(), list9);
                        i2 |= 8;
                        break;
                    case 4:
                        list10 = (List) zk5VarB.A(emvVar, 4, (egh) xvhVarArr[4].getValue(), list10);
                        i2 |= 16;
                        break;
                    case 5:
                        list8 = (List) zk5VarB.A(emvVar, 5, (egh) xvhVarArr[5].getValue(), list8);
                        i2 |= 32;
                        break;
                    case 6:
                        iN = zk5VarB.n(emvVar, 6);
                        i2 |= 64;
                        continue;
                    default:
                        lr6.g(iY);
                        return obj;
                }
                obj = null;
            }
            list = list8;
            str = str3;
            iK = iN;
            list2 = list9;
            list3 = list10;
            list4 = list11;
            gxbVar = gxbVar3;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new hxb(i, str, gxbVar, list4, list2, list3, list, iK);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        hxb hxbVar = (hxb) obj;
        hxbVar.getClass();
        gxb gxbVar = hxbVar.b;
        String str = hxbVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = hxb.h;
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || gxbVar != null) {
            bl5VarB.q(emvVar, 1, bxb.a, gxbVar);
        }
        bl5VarB.k(emvVar, 2, (egh) xvhVarArr[2].getValue(), hxbVar.c);
        bl5VarB.k(emvVar, 3, (egh) xvhVarArr[3].getValue(), hxbVar.d);
        bl5VarB.k(emvVar, 4, (egh) xvhVarArr[4].getValue(), hxbVar.e);
        bl5VarB.k(emvVar, 5, (egh) xvhVarArr[5].getValue(), hxbVar.f);
        bl5VarB.B(6, hxbVar.g, emvVar);
        bl5VarB.a(emvVar);
    }
}
