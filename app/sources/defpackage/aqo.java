package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class aqo implements zhe {
    public static final aqo a;
    private static final emv descriptor;

    static {
        aqo aqoVar = new aqo();
        a = aqoVar;
        qjq qjqVar = new qjq("com.alltrails.overlays.data.model.OverlaysMetadataResponse.Measurement", aqoVar, 2);
        qjqVar.k("ticks", false);
        qjqVar.k("unit", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cqo.c[0].getValue(), gdx.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        String strB;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = cqo.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            list = (List) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            strB = ut3Var.B();
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            List list2 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    list2 = (List) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), list2);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    strJ = zk5VarB.j(emvVar, 1);
                    i2 |= 2;
                }
            }
            list = list2;
            strB = strJ;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new cqo(i, strB, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        cqo cqoVar = (cqo) obj;
        cqoVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, (egh) cqo.c[0].getValue(), cqoVar.a);
        bl5VarB.p(emvVar, 1, cqoVar.b);
        bl5VarB.a(emvVar);
    }
}
