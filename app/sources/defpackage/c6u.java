package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c6u implements zhe {
    public static final c6u a;
    private static final emv descriptor;

    static {
        c6u c6uVar = new c6u();
        a = c6uVar;
        qjq qjqVar = new qjq("com.qazaqtour.byot.data.nigel.model.RouteSummaryRequestApiModel", c6uVar, 6);
        qjqVar.k("polylines", false);
        qjqVar.k("user_prompt", true);
        qjqVar.k("sentence_units", true);
        qjqVar.k("include_pois", true);
        qjqVar.k("validation", true);
        qjqVar.k("model", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = e6u.g;
        gdx gdxVar = gdx.a;
        return new egh[]{xvhVarArr[0].getValue(), cn3.V(gdxVar), cn3.V((egh) xvhVarArr[2].getValue()), cn3.V(ig3.a), cn3.V(o3n.a), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        glv glvVar;
        List list;
        String str;
        Boolean bool;
        q3n q3nVar;
        int i;
        String str2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = e6u.g;
        int i2 = 5;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            List list2 = (List) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            gdx gdxVar = gdx.a;
            String str3 = (String) ut3Var.l(emvVar, 1, gdxVar);
            glv glvVar2 = (glv) ut3Var.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
            Boolean bool2 = (Boolean) ut3Var.l(emvVar, 3, ig3.a);
            q3n q3nVar2 = (q3n) ut3Var.l(emvVar, 4, o3n.a);
            glvVar = glvVar2;
            list = list2;
            str = (String) ut3Var.l(emvVar, 5, gdxVar);
            bool = bool2;
            q3nVar = q3nVar2;
            i = 63;
            str2 = str3;
        } else {
            boolean z = true;
            int i3 = 0;
            glv glvVar3 = null;
            List list3 = null;
            String str4 = null;
            Boolean bool3 = null;
            q3n q3nVar3 = null;
            String str5 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        list3 = (List) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), list3);
                        i3 |= 1;
                        break;
                    case 1:
                        str5 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i3 |= 2;
                        break;
                    case 2:
                        glvVar3 = (glv) zk5VarB.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
                        i3 |= 4;
                        continue;
                    case 3:
                        bool3 = (Boolean) zk5VarB.l(emvVar, 3, ig3.a);
                        i3 |= 8;
                        continue;
                    case 4:
                        q3nVar3 = (q3n) zk5VarB.l(emvVar, 4, o3n.a);
                        i3 |= 16;
                        continue;
                    case 5:
                        str4 = (String) zk5VarB.l(emvVar, i2, gdx.a);
                        i3 |= 32;
                        continue;
                    default:
                        lr6.g(iY);
                        return null;
                }
                i2 = 5;
            }
            glvVar = glvVar3;
            list = list3;
            str = str4;
            bool = bool3;
            q3nVar = q3nVar3;
            i = i3;
            str2 = str5;
        }
        zk5VarB.a(emvVar);
        return new e6u(i, list, str2, glvVar, bool, q3nVar, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        e6u e6uVar = (e6u) obj;
        e6uVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = e6u.g;
        egh eghVar = (egh) xvhVarArr[0].getValue();
        List list = e6uVar.a;
        String str = e6uVar.f;
        q3n q3nVar = e6uVar.e;
        Boolean bool = e6uVar.d;
        glv glvVar = e6uVar.c;
        String str2 = e6uVar.b;
        bl5VarB.k(emvVar, 0, eghVar, list);
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || glvVar != null) {
            bl5VarB.q(emvVar, 2, (egh) xvhVarArr[2].getValue(), glvVar);
        }
        if (bl5VarB.e(emvVar) || bool != null) {
            bl5VarB.q(emvVar, 3, ig3.a, bool);
        }
        if (bl5VarB.e(emvVar) || q3nVar != null) {
            bl5VarB.q(emvVar, 4, o3n.a, q3nVar);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 5, gdx.a, str);
        }
        bl5VarB.a(emvVar);
    }
}
