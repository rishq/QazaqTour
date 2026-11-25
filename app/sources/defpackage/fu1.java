package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class fu1 implements zhe {
    public static final fu1 a;
    private static final emv descriptor;

    static {
        fu1 fu1Var = new fu1();
        a = fu1Var;
        qjq qjqVar = new qjq("com.alltrails.landmark.lens.data.model.ArFinderLandmarkResponseApiModel.BoundingBox.Location", fu1Var, 2);
        qjqVar.k("lat", false);
        qjqVar.k("lng", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ql9 ql9Var = ql9.a;
        return new egh[]{cn3.V(ql9Var), cn3.V(ql9Var)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Double d;
        int i;
        Double d2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ql9 ql9Var = ql9.a;
            ut3 ut3Var = (ut3) zk5VarB;
            d2 = (Double) ut3Var.l(emvVar, 0, ql9Var);
            d = (Double) ut3Var.l(emvVar, 1, ql9Var);
            i = 3;
        } else {
            Double d3 = null;
            Double d4 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    d4 = (Double) zk5VarB.l(emvVar, 0, ql9.a);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    d3 = (Double) zk5VarB.l(emvVar, 1, ql9.a);
                    i2 |= 2;
                }
            }
            d = d3;
            i = i2;
            d2 = d4;
        }
        zk5VarB.a(emvVar);
        return new hu1(i, d2, d);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        hu1 hu1Var = (hu1) obj;
        hu1Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        ql9 ql9Var = ql9.a;
        bl5VarB.q(emvVar, 0, ql9Var, hu1Var.a);
        bl5VarB.q(emvVar, 1, ql9Var, hu1Var.b);
        bl5VarB.a(emvVar);
    }
}
