package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ze10 implements zhe {
    public static final ze10 a;
    private static final emv descriptor;

    static {
        ze10 ze10Var = new ze10();
        a = ze10Var;
        qjq qjqVar = new qjq("com.alltrails.byot.data.model.request.UpdateMapRouteRequestApiModel.Route", ze10Var, 6);
        qjqVar.k("lineSegments", false);
        qjqVar.k("lineDisplayProperty", true);
        qjqVar.k("name", false);
        qjqVar.k("description", false);
        qjqVar.k("sequence_num", false);
        qjqVar.k("isLinkedToNextSegment", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{bf10.g[0].getValue(), cn3.V(qe10.a), gdxVar, gdxVar, sug.a, ig3.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        boolean zV;
        se10 se10Var;
        String str;
        String str2;
        int i;
        int i2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = bf10.g;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            List list2 = (List) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            se10 se10Var2 = (se10) ut3Var.l(emvVar, 1, qe10.a);
            String strB = ut3Var.B();
            String strB2 = ut3Var.B();
            int iK = ut3Var.k();
            list = list2;
            zV = ut3Var.v();
            se10Var = se10Var2;
            str = strB;
            str2 = strB2;
            i = iK;
            i2 = 63;
        } else {
            boolean z = true;
            boolean zE = false;
            int iN = 0;
            int i3 = 0;
            List list3 = null;
            se10 se10Var3 = null;
            String strJ = null;
            String strJ2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        list3 = (List) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), list3);
                        i3 |= 1;
                        break;
                    case 1:
                        se10Var3 = (se10) zk5VarB.l(emvVar, 1, qe10.a);
                        i3 |= 2;
                        break;
                    case 2:
                        strJ = zk5VarB.j(emvVar, 2);
                        i3 |= 4;
                        break;
                    case 3:
                        strJ2 = zk5VarB.j(emvVar, 3);
                        i3 |= 8;
                        break;
                    case 4:
                        iN = zk5VarB.n(emvVar, 4);
                        i3 |= 16;
                        break;
                    case 5:
                        zE = zk5VarB.E(emvVar, 5);
                        i3 |= 32;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            list = list3;
            zV = zE;
            se10Var = se10Var3;
            str = strJ;
            str2 = strJ2;
            i = iN;
            i2 = i3;
        }
        zk5VarB.a(emvVar);
        return new bf10(i2, list, se10Var, str, str2, i, zV);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        bf10 bf10Var = (bf10) obj;
        bf10Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        egh eghVar = (egh) bf10.g[0].getValue();
        List list = bf10Var.a;
        boolean z = bf10Var.f;
        se10 se10Var = bf10Var.b;
        bl5VarB.k(emvVar, 0, eghVar, list);
        if (bl5VarB.e(emvVar) || se10Var != null) {
            bl5VarB.q(emvVar, 1, qe10.a, se10Var);
        }
        bl5VarB.p(emvVar, 2, bf10Var.c);
        bl5VarB.p(emvVar, 3, bf10Var.d);
        bl5VarB.B(4, bf10Var.e, emvVar);
        if (bl5VarB.e(emvVar) || z) {
            bl5VarB.j(emvVar, 5, z);
        }
        bl5VarB.a(emvVar);
    }
}
