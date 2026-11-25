package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ond implements zhe {
    public static final ond a;
    private static final emv descriptor;

    static {
        ond ondVar = new ond();
        a = ondVar;
        qjq qjqVar = new qjq("com.qazaqtour.navigator.multisegment.domain.FocusedSegment", ondVar, 2);
        qjqVar.k("localMapId", false);
        qjqVar.k("segmentIndex", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{ojj.a, sug.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int iK;
        long jO;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            jO = ut3Var.o();
            iK = ut3Var.k();
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            long jR = 0;
            int iN = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    jR = zk5VarB.r(emvVar, 0);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    iN = zk5VarB.n(emvVar, 1);
                    i2 |= 2;
                }
            }
            iK = iN;
            jO = jR;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new qnd(i, iK, jO);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        qnd qndVar = (qnd) obj;
        qndVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.g(emvVar, 0, qndVar.a);
        bl5VarB.B(1, qndVar.b, emvVar);
        bl5VarB.a(emvVar);
    }
}
