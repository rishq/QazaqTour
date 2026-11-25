package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ku1 implements zhe {
    public static final ku1 a;
    private static final emv descriptor;

    static {
        ku1 ku1Var = new ku1();
        a = ku1Var;
        qjq qjqVar = new qjq("com.qazaqtour.landmark.lens.data.model.ArFinderLandmarkResponseApiModel.Pagination", ku1Var, 3);
        qjqVar.k("page", false);
        qjqVar.k("perPage", false);
        qjqVar.k("total", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        sug sugVar = sug.a;
        return new egh[]{cn3.V(sugVar), cn3.V(sugVar), cn3.V(sugVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Integer num;
        int i;
        Integer num2;
        Integer num3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            sug sugVar = sug.a;
            ut3 ut3Var = (ut3) zk5VarB;
            num3 = (Integer) ut3Var.l(emvVar, 0, sugVar);
            num2 = (Integer) ut3Var.l(emvVar, 1, sugVar);
            num = (Integer) ut3Var.l(emvVar, 2, sugVar);
            i = 7;
        } else {
            Integer num4 = null;
            Integer num5 = null;
            Integer num6 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    num6 = (Integer) zk5VarB.l(emvVar, 0, sug.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    num5 = (Integer) zk5VarB.l(emvVar, 1, sug.a);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    num4 = (Integer) zk5VarB.l(emvVar, 2, sug.a);
                    i2 |= 4;
                }
            }
            num = num4;
            i = i2;
            num2 = num5;
            num3 = num6;
        }
        zk5VarB.a(emvVar);
        return new mu1(i, num3, num2, num);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        mu1 mu1Var = (mu1) obj;
        mu1Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        sug sugVar = sug.a;
        bl5VarB.q(emvVar, 0, sugVar, mu1Var.a);
        bl5VarB.q(emvVar, 1, sugVar, mu1Var.b);
        bl5VarB.q(emvVar, 2, sugVar, mu1Var.c);
        bl5VarB.a(emvVar);
    }
}
