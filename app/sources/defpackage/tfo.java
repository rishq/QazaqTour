package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class tfo implements zhe {
    public static final tfo a;
    private static final emv descriptor;

    static {
        tfo tfoVar = new tfo();
        a = tfoVar;
        qjq qjqVar = new qjq("com.alltrails.overlays.data.model.OverlayApiModel", tfoVar, 6);
        qjqVar.k("points", false);
        qjqVar.k("relatedReviews", false);
        qjqVar.k("source", true);
        qjqVar.k("last_updated", true);
        qjqVar.k("current_temperature", true);
        qjqVar.k("alert_msg", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = qgo.g;
        gdx gdxVar = gdx.a;
        return new egh[]{xvhVarArr[0].getValue(), xvhVarArr[1].getValue(), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(ql9.a), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        List list2;
        String str;
        String str2;
        Double d;
        String str3;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = qgo.g;
        int i2 = 5;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            List list3 = (List) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            List list4 = (List) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            gdx gdxVar = gdx.a;
            String str4 = (String) ut3Var.l(emvVar, 2, gdxVar);
            String str5 = (String) ut3Var.l(emvVar, 3, gdxVar);
            Double d2 = (Double) ut3Var.l(emvVar, 4, ql9.a);
            list = list4;
            list2 = list3;
            str = (String) ut3Var.l(emvVar, 5, gdxVar);
            str2 = str5;
            d = d2;
            str3 = str4;
            i = 63;
        } else {
            boolean z = true;
            int i3 = 0;
            List list5 = null;
            List list6 = null;
            String str6 = null;
            String str7 = null;
            Double d3 = null;
            String str8 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        list6 = (List) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), list6);
                        i3 |= 1;
                        break;
                    case 1:
                        list5 = (List) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), list5);
                        i3 |= 2;
                        break;
                    case 2:
                        str8 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i3 |= 4;
                        continue;
                    case 3:
                        str7 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i3 |= 8;
                        continue;
                    case 4:
                        d3 = (Double) zk5VarB.l(emvVar, 4, ql9.a);
                        i3 |= 16;
                        continue;
                    case 5:
                        str6 = (String) zk5VarB.l(emvVar, i2, gdx.a);
                        i3 |= 32;
                        continue;
                    default:
                        lr6.g(iY);
                        return null;
                }
                i2 = 5;
            }
            list = list5;
            list2 = list6;
            str = str6;
            str2 = str7;
            d = d3;
            str3 = str8;
            i = i3;
        }
        zk5VarB.a(emvVar);
        return new qgo(i, list2, list, str3, str2, d, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        qgo qgoVar = (qgo) obj;
        qgoVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = qgo.g;
        egh eghVar = (egh) xvhVarArr[0].getValue();
        List list = qgoVar.a;
        String str = qgoVar.f;
        Double d = qgoVar.e;
        String str2 = qgoVar.d;
        String str3 = qgoVar.c;
        bl5VarB.k(emvVar, 0, eghVar, list);
        bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), qgoVar.b);
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || d != null) {
            bl5VarB.q(emvVar, 4, ql9.a, d);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 5, gdx.a, str);
        }
        bl5VarB.a(emvVar);
    }
}
