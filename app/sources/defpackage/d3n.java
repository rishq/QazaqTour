package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d3n implements zhe {
    public static final d3n a;
    private static final emv descriptor;

    static {
        d3n d3nVar = new d3n();
        a = d3nVar;
        qjq qjqVar = new qjq("com.qazaqtour.byot.data.nigel.model.NigelTaskProgressApiModel", d3nVar, 3);
        qjqVar.k("schema_ver", true);
        qjqVar.k("progress_seq", true);
        qjqVar.k("messages", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = f3n.d;
        sug sugVar = sug.a;
        return new egh[]{cn3.V(sugVar), cn3.V(sugVar), cn3.V((egh) xvhVarArr[2].getValue())};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        Integer num;
        int i;
        Integer num2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = f3n.d;
        if (zk5VarB instanceof q78) {
            sug sugVar = sug.a;
            ut3 ut3Var = (ut3) zk5VarB;
            num2 = (Integer) ut3Var.l(emvVar, 0, sugVar);
            num = (Integer) ut3Var.l(emvVar, 1, sugVar);
            list = (List) ut3Var.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
            i = 7;
        } else {
            List list2 = null;
            Integer num3 = null;
            Integer num4 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    num4 = (Integer) zk5VarB.l(emvVar, 0, sug.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    num3 = (Integer) zk5VarB.l(emvVar, 1, sug.a);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    list2 = (List) zk5VarB.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
                    i2 |= 4;
                }
            }
            list = list2;
            num = num3;
            i = i2;
            num2 = num4;
        }
        zk5VarB.a(emvVar);
        return new f3n(i, num2, num, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        f3n f3nVar = (f3n) obj;
        f3nVar.getClass();
        List list = f3nVar.c;
        Integer num = f3nVar.b;
        Integer num2 = f3nVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = f3n.d;
        if (bl5VarB.e(emvVar) || num2 != null) {
            bl5VarB.q(emvVar, 0, sug.a, num2);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 1, sug.a, num);
        }
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 2, (egh) xvhVarArr[2].getValue(), list);
        }
        bl5VarB.a(emvVar);
    }
}
