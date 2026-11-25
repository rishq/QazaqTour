package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class tsv implements zhe {
    public static final tsv a;
    private static final emv descriptor;

    static {
        tsv tsvVar = new tsv();
        a = tsvVar;
        qjq qjqVar = new qjq("io.embrace.android.embracesdk.internal.payload.SessionPartPayload", tsvVar, 3);
        qjqVar.k("spans", true);
        qjqVar.k("span_snapshots", true);
        qjqVar.k("shared_lib_symbol_mapping", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = vsv.d;
        return new egh[]{cn3.V((egh) xvhVarArr[0].getValue()), cn3.V((egh) xvhVarArr[1].getValue()), cn3.V((egh) xvhVarArr[2].getValue())};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Map map;
        List list;
        int i;
        List list2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = vsv.d;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            list = (List) ut3Var.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
            list2 = (List) ut3Var.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
            map = (Map) ut3Var.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
            i = 7;
        } else {
            Map map2 = null;
            List list3 = null;
            List list4 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    list3 = (List) zk5VarB.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
                    i2 |= 1;
                } else if (iY == 1) {
                    list4 = (List) zk5VarB.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    map2 = (Map) zk5VarB.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
                    i2 |= 4;
                }
            }
            map = map2;
            list = list3;
            i = i2;
            list2 = list4;
        }
        zk5VarB.a(emvVar);
        return new vsv(i, list, list2, map);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        vsv vsvVar = (vsv) obj;
        vsvVar.getClass();
        Map map = vsvVar.c;
        List list = vsvVar.b;
        List list2 = vsvVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = vsv.d;
        if (bl5VarB.e(emvVar) || list2 != null) {
            bl5VarB.q(emvVar, 0, (egh) xvhVarArr[0].getValue(), list2);
        }
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 1, (egh) xvhVarArr[1].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || map != null) {
            bl5VarB.q(emvVar, 2, (egh) xvhVarArr[2].getValue(), map);
        }
        bl5VarB.a(emvVar);
    }
}
