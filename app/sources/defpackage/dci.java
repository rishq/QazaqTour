package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dci implements zhe {
    public static final dci a;
    private static final emv descriptor;

    static {
        dci dciVar = new dci();
        a = dciVar;
        qjq qjqVar = new qjq("com.qazaqtour.byot.domain.draft.LineSegmentDraft", dciVar, 3);
        qjqVar.k("isFreeDraw", false);
        qjqVar.k("formatId", false);
        qjqVar.k("encodedPolyline", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{ig3.a, fci.d[1].getValue(), gdx.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        kuq kuqVar;
        String strB;
        int i;
        boolean zV;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = fci.d;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            zV = ut3Var.v();
            kuqVar = (kuq) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            strB = ut3Var.B();
            i = 7;
        } else {
            int i2 = 0;
            boolean zE = false;
            boolean z = true;
            kuq kuqVar2 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    zE = zk5VarB.E(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    kuqVar2 = (kuq) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), kuqVar2);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    strJ = zk5VarB.j(emvVar, 2);
                    i2 |= 4;
                }
            }
            kuqVar = kuqVar2;
            strB = strJ;
            i = i2;
            zV = zE;
        }
        zk5VarB.a(emvVar);
        return new fci(i, zV, kuqVar, strB);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        fci fciVar = (fci) obj;
        fciVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = fci.d;
        bl5VarB.j(emvVar, 0, fciVar.a);
        bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), fciVar.b);
        bl5VarB.p(emvVar, 2, fciVar.c);
        bl5VarB.a(emvVar);
    }
}
