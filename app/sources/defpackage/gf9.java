package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gf9 implements zhe {
    public static final gf9 a;
    private static final emv descriptor;

    static {
        gf9 gf9Var = new gf9();
        a = gf9Var;
        qjq qjqVar = new qjq("com.alltrails.reviews.domain.DifficultyChips", gf9Var, 4);
        qjqVar.k("easy", false);
        qjqVar.k("moderate", false);
        qjqVar.k("hard", false);
        qjqVar.k("strenuous", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = if9.e;
        return new egh[]{cn3.V((egh) xvhVarArr[0].getValue()), cn3.V((egh) xvhVarArr[1].getValue()), cn3.V((egh) xvhVarArr[2].getValue()), cn3.V((egh) xvhVarArr[3].getValue())};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        List list2;
        int i;
        List list3;
        List list4;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = if9.e;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            List list5 = (List) ut3Var.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
            List list6 = (List) ut3Var.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
            List list7 = (List) ut3Var.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
            list = (List) ut3Var.l(emvVar, 3, (egh) xvhVarArr[3].getValue());
            list2 = list5;
            i = 15;
            list3 = list7;
            list4 = list6;
        } else {
            List list8 = null;
            List list9 = null;
            List list10 = null;
            List list11 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    list9 = (List) zk5VarB.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
                    i2 |= 1;
                } else if (iY == 1) {
                    list11 = (List) zk5VarB.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
                    i2 |= 2;
                } else if (iY == 2) {
                    list10 = (List) zk5VarB.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    list8 = (List) zk5VarB.l(emvVar, 3, (egh) xvhVarArr[3].getValue());
                    i2 |= 8;
                }
            }
            list = list8;
            list2 = list9;
            i = i2;
            list3 = list10;
            list4 = list11;
        }
        zk5VarB.a(emvVar);
        return new if9(i, list2, list4, list3, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        if9 if9Var = (if9) obj;
        if9Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = if9.e;
        bl5VarB.q(emvVar, 0, (egh) xvhVarArr[0].getValue(), if9Var.a);
        bl5VarB.q(emvVar, 1, (egh) xvhVarArr[1].getValue(), if9Var.b);
        bl5VarB.q(emvVar, 2, (egh) xvhVarArr[2].getValue(), if9Var.c);
        bl5VarB.q(emvVar, 3, (egh) xvhVarArr[3].getValue(), if9Var.d);
        bl5VarB.a(emvVar);
    }
}
