package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lxw implements zhe {
    public static final lxw a;
    private static final emv descriptor;

    static {
        lxw lxwVar = new lxw();
        a = lxwVar;
        qjq qjqVar = new qjq("com.qazaqtour.byot.data.nigel.model.SplitRouteRequestApiModel", lxwVar, 7);
        qjqVar.k("polylines", false);
        qjqVar.k("num_segments", false);
        qjqVar.k("user_prompt", true);
        qjqVar.k("sentence_units", true);
        qjqVar.k("include_pois", true);
        qjqVar.k("segment_length", true);
        qjqVar.k("validation", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = nxw.h;
        return new egh[]{xvhVarArr[0].getValue(), sug.a, cn3.V(gdx.a), cn3.V((egh) xvhVarArr[3].getValue()), cn3.V(ig3.a), cn3.V(ql9.a), cn3.V(o3n.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        glv glvVar;
        List list;
        q3n q3nVar;
        Double d;
        Boolean bool;
        String str;
        int i;
        int i2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = nxw.h;
        int i3 = 6;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            List list2 = (List) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            int iK = ut3Var.k();
            String str2 = (String) ut3Var.l(emvVar, 2, gdx.a);
            glv glvVar2 = (glv) ut3Var.l(emvVar, 3, (egh) xvhVarArr[3].getValue());
            Boolean bool2 = (Boolean) ut3Var.l(emvVar, 4, ig3.a);
            Double d2 = (Double) ut3Var.l(emvVar, 5, ql9.a);
            glvVar = glvVar2;
            list = list2;
            q3nVar = (q3n) ut3Var.l(emvVar, 6, o3n.a);
            d = d2;
            bool = bool2;
            str = str2;
            i = 127;
            i2 = iK;
        } else {
            boolean z = true;
            int i4 = 0;
            int iN = 0;
            glv glvVar3 = null;
            List list3 = null;
            q3n q3nVar2 = null;
            Double d3 = null;
            Boolean bool3 = null;
            String str3 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        list3 = (List) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), list3);
                        i4 |= 1;
                        break;
                    case 1:
                        iN = zk5VarB.n(emvVar, 1);
                        i4 |= 2;
                        break;
                    case 2:
                        str3 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i4 |= 4;
                        break;
                    case 3:
                        glvVar3 = (glv) zk5VarB.l(emvVar, 3, (egh) xvhVarArr[3].getValue());
                        i4 |= 8;
                        continue;
                    case 4:
                        bool3 = (Boolean) zk5VarB.l(emvVar, 4, ig3.a);
                        i4 |= 16;
                        continue;
                    case 5:
                        d3 = (Double) zk5VarB.l(emvVar, 5, ql9.a);
                        i4 |= 32;
                        continue;
                    case 6:
                        q3nVar2 = (q3n) zk5VarB.l(emvVar, i3, o3n.a);
                        i4 |= 64;
                        continue;
                    default:
                        lr6.g(iY);
                        return null;
                }
                i3 = 6;
            }
            glvVar = glvVar3;
            list = list3;
            q3nVar = q3nVar2;
            d = d3;
            bool = bool3;
            str = str3;
            i = i4;
            i2 = iN;
        }
        zk5VarB.a(emvVar);
        return new nxw(i, list, i2, str, glvVar, bool, d, q3nVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        nxw nxwVar = (nxw) obj;
        nxwVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = nxw.h;
        egh eghVar = (egh) xvhVarArr[0].getValue();
        List list = nxwVar.a;
        q3n q3nVar = nxwVar.g;
        Double d = nxwVar.f;
        Boolean bool = nxwVar.e;
        glv glvVar = nxwVar.d;
        String str = nxwVar.c;
        bl5VarB.k(emvVar, 0, eghVar, list);
        bl5VarB.B(1, nxwVar.b, emvVar);
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || glvVar != null) {
            bl5VarB.q(emvVar, 3, (egh) xvhVarArr[3].getValue(), glvVar);
        }
        if (bl5VarB.e(emvVar) || bool != null) {
            bl5VarB.q(emvVar, 4, ig3.a, bool);
        }
        if (bl5VarB.e(emvVar) || d != null) {
            bl5VarB.q(emvVar, 5, ql9.a, d);
        }
        if (bl5VarB.e(emvVar) || q3nVar != null) {
            bl5VarB.q(emvVar, 6, o3n.a, q3nVar);
        }
        bl5VarB.a(emvVar);
    }
}
