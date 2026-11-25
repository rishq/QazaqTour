package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class fak implements zhe {
    public static final fak a;
    private static final emv descriptor;

    static {
        fak fakVar = new fak();
        a = fakVar;
        qjq qjqVar = new qjq("com.qazaqtour.navigator.sections.data.model.MapSectionApiModel.Location", fakVar, 2);
        qjqVar.k("location", false);
        qjqVar.k("percentAlongPolyline", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cak.a, fcd.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        eak eakVar;
        float fQ;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            eakVar = (eak) ut3Var.A(emvVar, 0, cak.a, null);
            fQ = ut3Var.q();
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            float fX = 0.0f;
            eak eakVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    eakVar2 = (eak) zk5VarB.A(emvVar, 0, cak.a, eakVar2);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    fX = zk5VarB.x(emvVar, 1);
                    i2 |= 2;
                }
            }
            eakVar = eakVar2;
            fQ = fX;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new hak(i, eakVar, fQ);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        hak hakVar = (hak) obj;
        hakVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, cak.a, hakVar.a);
        bl5VarB.H(emvVar, 1, hakVar.b);
        bl5VarB.a(emvVar);
    }
}
