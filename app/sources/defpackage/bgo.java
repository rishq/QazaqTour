package defpackage;

import com.mapbox.common.HttpHeaders;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bgo implements zhe {
    public static final bgo a;
    private static final emv descriptor;

    static {
        bgo bgoVar = new bgo();
        a = bgoVar;
        qjq qjqVar = new qjq("com.qazaqtour.overlays.data.model.OverlayApiModel.RelatedReview", bgoVar, 6);
        qjqVar.k("comment", true);
        qjqVar.k("commentHtml", true);
        qjqVar.k("rating", false);
        qjqVar.k(HttpHeaders.DATE, false);
        qjqVar.k("chips", false);
        qjqVar.k("user", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = jgo.g;
        gdx gdxVar = gdx.a;
        return new egh[]{cn3.V(gdxVar), cn3.V(gdxVar), sug.a, gdxVar, xvhVarArr[4].getValue(), dgo.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        String str;
        igo igoVar;
        int i;
        int i2;
        String str2;
        String str3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = jgo.g;
        Object obj = null;
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            String str4 = (String) ut3Var.l(emvVar, 0, gdxVar);
            String str5 = (String) ut3Var.l(emvVar, 1, gdxVar);
            int iK = ut3Var.k();
            String strB = ut3Var.B();
            list = (List) ut3Var.A(emvVar, 4, (egh) xvhVarArr[4].getValue(), null);
            str = str5;
            igoVar = (igo) ut3Var.A(emvVar, 5, dgo.a, null);
            i = 63;
            i2 = iK;
            str2 = str4;
            str3 = strB;
        } else {
            boolean z = true;
            int i3 = 0;
            int iN = 0;
            List list2 = null;
            String str6 = null;
            igo igoVar2 = null;
            String str7 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        str7 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                        i3 |= 1;
                        break;
                    case 1:
                        str6 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i3 |= 2;
                        break;
                    case 2:
                        iN = zk5VarB.n(emvVar, 2);
                        i3 |= 4;
                        break;
                    case 3:
                        strJ = zk5VarB.j(emvVar, 3);
                        i3 |= 8;
                        break;
                    case 4:
                        list2 = (List) zk5VarB.A(emvVar, 4, (egh) xvhVarArr[4].getValue(), list2);
                        i3 |= 16;
                        break;
                    case 5:
                        igoVar2 = (igo) zk5VarB.A(emvVar, 5, dgo.a, igoVar2);
                        i3 |= 32;
                        break;
                    default:
                        lr6.g(iY);
                        return obj;
                }
                obj = null;
            }
            list = list2;
            str = str6;
            igoVar = igoVar2;
            i = i3;
            i2 = iN;
            str2 = str7;
            str3 = strJ;
        }
        zk5VarB.a(emvVar);
        return new jgo(i, str2, str, i2, str3, list, igoVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        jgo jgoVar = (jgo) obj;
        jgoVar.getClass();
        String str = jgoVar.b;
        String str2 = jgoVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = jgo.g;
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str);
        }
        bl5VarB.B(2, jgoVar.c, emvVar);
        bl5VarB.p(emvVar, 3, jgoVar.d);
        bl5VarB.k(emvVar, 4, (egh) xvhVarArr[4].getValue(), jgoVar.e);
        bl5VarB.k(emvVar, 5, dgo.a, jgoVar.f);
        bl5VarB.a(emvVar);
    }
}
